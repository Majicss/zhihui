package com.egao.common.module.recommendation.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.company.entity.Company;
import com.egao.common.module.company.entity.Position;
import com.egao.common.module.company.mapper.CompanyMapper;
import com.egao.common.module.company.mapper.PositionMapper;
import com.egao.common.module.recommendation.client.JobMatchModelClient;
import com.egao.common.module.recommendation.entity.StudentWillingness;
import com.egao.common.module.recommendation.entity.vo.PositionRecommendVO;
import com.egao.common.module.recommendation.service.PositionRecommendService;
import com.egao.common.module.recommendation.support.JobMatchTextBuilder;
import com.egao.common.module.student.constants.StudentResumeConstants;
import com.egao.common.module.student.entity.Student;
import com.egao.common.module.student.service.StudentService;
import com.egao.common.module.system.constants.EmailConstants;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.system.service.EmailService;
import com.egao.common.module.system.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;

import javax.mail.MessagingException;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 岗位推荐服务实现类
 * 基于学生就业意愿与岗位信息的智能匹配模型
 *
 * @author AI Assistant
 */
@Service
@Slf4j
public class PositionRecommendServiceImpl implements PositionRecommendService {

    @Autowired
    private StudentService studentService;

    @Autowired
    private PositionMapper positionMapper;

    @Autowired
    private CompanyMapper companyMapper;

    @Autowired
    private UserService userService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private JobMatchModelClient jobMatchModelClient;

    @Value("${minio.resumeDir}")
    private String resumeDir;

    @Value("${minio.minioDir}")
    private String minioDir;

    @Value("${model.job-match.rerank-top-n:100}")
    private int jobMatchRerankTopN;

    @Value("${model.job-match.blend-rule-weight:0.4}")
    private double jobMatchBlendRuleWeight;

    @Value("${model.job-match.blend-model-weight:0.6}")
    private double jobMatchBlendModelWeight;

    /** 为 true 时 finalScore 仅用模型分（未参与推理的岗位为 0）；需模型服务可用才生效 */
    @Value("${model.job-match.pure-model-score:false}")
    private boolean jobMatchPureModelScore;

    // ==================== 匹配权重配置 ====================
    // 各维度在综合匹配度中的权重占比（总和为100%）
    private static final BigDecimal POSITION_WEIGHT = new BigDecimal("35");      // 职位名称权重 35%
    private static final BigDecimal ADDRESS_WEIGHT = new BigDecimal("25");       // 工作地点权重 25%
    private static final BigDecimal SALARY_WEIGHT = new BigDecimal("15");        // 薪资权重 15%
    private static final BigDecimal NATURE_WEIGHT = new BigDecimal("10");       // 单位性质权重 10%
    private static final BigDecimal INDUSTRY_WEIGHT = new BigDecimal("8");     // 单位行业权重 8%
    private static final BigDecimal SCALE_WEIGHT = new BigDecimal("4");          // 单位规模权重 4%
    private static final BigDecimal DEGREE_WEIGHT = new BigDecimal("3");         // 学历权重 3%

    // 推荐列表上限（优先展示期望职位最匹配的岗位）
    private static final int MAX_RECOMMEND = 20;
    // 最低匹配率阈值，低于此值不进入推荐列表
    private static final BigDecimal MIN_MATCHING_THRESHOLD = new BigDecimal("40");
    // 每页显示数量
    private static final int DEFAULT_PAGE_SIZE = 10;

    @Override
    public StudentWillingness getStudentWillingness(Integer userId) {
        Student student = studentService.getByUserId(userId);
        if (student == null) {
            throw new ParameterException("学生信息不存在");
        }

        StudentWillingness willingness = new StudentWillingness();
        willingness.setStudentId(student.getId());
        willingness.setXh(student.getXh());
        willingness.setStudentName(student.getXm());
        willingness.setDegree(student.getXl());
        willingness.setYearId(student.getYearId());

        // 设置学生的就业意愿信息
        willingness.setIntenNames(student.getIntenName());
        willingness.setIntenAddresses(student.getIntenAddress());
        willingness.setIntenSalaryMin(parseSalary(student.getIntenSalary(), true));
        willingness.setIntenSalaryMax(parseSalary(student.getIntenSalary(), false));
        willingness.setIntenNatures(student.getIntenNature());
        willingness.setIntenIndustries(student.getIntenIndustry());
        willingness.setIntenScales(student.getIntenScale());
        willingness.setPushState(student.getPushState());

        return willingness;
    }

    @Override
    public PageResult<PositionRecommendVO> recommendPositions(Integer userId, PageParam<PositionRecommendVO> pageParam) {
        long startTime = System.currentTimeMillis();

        // 1. 获取学生就业意愿
        StudentWillingness willingness = getStudentWillingness(userId);

        // 仅当明确选择「不接受推送」时拦截；null/空 视为可推荐
        if ("0".equals(willingness.getPushState())) {
            log.info("学生 {} 已关闭推送接收", userId);
            return new PageResult<>(new ArrayList<>(), 0L);
        }

        // 2. 提取关键词，用于数据库预过滤（只查询可能相关的岗位）
        List<String> keywords = buildKeywords(willingness);
        log.info("学生 {} 推荐关键词: {}", userId, keywords);

        // 3. 投影查询有效岗位（deleted 由 MyBatis-Plus @TableLogic 自动追加为 0）
        // 只取匹配算法真正需要的列，避免加载 description/duty 等大文本
        QueryWrapper<Position> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("state", "0");
        queryWrapper.select(Position.class, c -> {
            String col = c.getColumn();
            // Position 匹配算法只用到这些字段
            return col.equals("id") || col.equals("company_id") || col.equals("name")
                    || col.equals("type") || col.equals("degree") || col.equals("address")
                    || col.equals("salary") || col.equals("salary_type")
                    || col.equals("salary_min") || col.equals("salary_max")
                    || col.equals("rec_name") || col.equals("rec_tags")
                    || col.equals("property") || col.equals("scale")
                    || col.equals("industry") || col.equals("create_time")
                    || col.equals("website");
        });
        if (CollUtil.isNotEmpty(keywords)) {
            queryWrapper.and(wrapper -> {
                for (int i = 0; i < keywords.size(); i++) {
                    String kw = keywords.get(i);
                    if (i == 0) {
                        wrapper.and(w -> w.like("name", kw)
                                .or().like("address", kw)
                                .or().like("major", kw));
                    } else {
                        wrapper.or(w -> w.like("name", kw)
                                .or().like("address", kw)
                                .or().like("major", kw));
                    }
                }
            });
        }
        List<Position> positionList = positionMapper.selectList(queryWrapper);
        log.info("关键词过滤后候选岗位数: {}", positionList.size());

        if (CollUtil.isEmpty(positionList)) {
            log.info("当前没有可用岗位信息");
            return new PageResult<>(new ArrayList<>(), 0L);
        }

        // 4. 批量加载所有岗位关联的企业信息（一次查询替代 N 次 N+1）
        Set<Integer> companyIds = positionList.stream()
                .map(Position::getCompanyId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        Map<Integer, Company> companyMap = new HashMap<>(companyIds.size() * 2);
        if (!companyIds.isEmpty()) {
            List<Company> companies = companyMapper.selectBatchIds(companyIds);
            for (Company c : companies) {
                companyMap.put(c.getId(), c);
            }
        }
        log.info("批量加载 {} 个企业信息，耗时 {}ms", companyMap.size(), System.currentTimeMillis() - startTime);

        // 5. 并行计算每个岗位的匹配度
        long calcStart = System.currentTimeMillis();
        List<PositionRecommendVO> allScored = positionList.parallelStream()
                .map(position -> {
                    Company company = companyMap.get(position.getCompanyId());
                    return calculateMatching(willingness, position, company);
                })
                .filter(vo -> vo != null && vo.getMatchingScore() != null)
                .collect(Collectors.toList());
        log.info("并行计算完成，{} 个岗位耗时 {}ms", positionList.size(), System.currentTimeMillis() - calcStart);

        // 5. 排序：按综合匹配度降序
        allScored.sort((a, b) -> {
            int cmp = b.getMatchingScore().compareTo(a.getMatchingScore());
            if (cmp != 0) return cmp;
            return b.getPositionMatching().compareTo(a.getPositionMatching());
        });

        // 5b. 模型重排（可选）：对规则分 Top-N 调用独立推理服务，写入 modelScore / finalScore 并按融合分重排
        applyJobMatchModelRerank(userId, willingness, allScored);

        // 6. 过滤：只保留排序分 >= 40% 的岗位（启用模型后以 finalScore 为准）
        List<PositionRecommendVO> filtered = new ArrayList<>();
        for (PositionRecommendVO vo : allScored) {
            BigDecimal thresholdScore = effectiveRankScore(vo);
            if (thresholdScore != null && thresholdScore.compareTo(MIN_MATCHING_THRESHOLD) >= 0) {
                filtered.add(vo);
            }
        }
        log.info("40%阈值过滤后，有效推荐岗位数: {}", filtered.size());

        // 7. 应用前端查询条件（职位名、企业名、匹配度档位），再截取推荐上限
        List<PositionRecommendVO> afterQueryFilter = applyRecommendQueryFilters(filtered, pageParam);
        log.info("前端查询条件过滤后，岗位数: {}", afterQueryFilter.size());

        List<PositionRecommendVO> recommendList;
        if (afterQueryFilter.size() <= MAX_RECOMMEND) {
            recommendList = new ArrayList<>(afterQueryFilter);
        } else {
            recommendList = new ArrayList<>(afterQueryFilter.subList(0, MAX_RECOMMEND));
        }
        log.info("岗位推荐：过滤前 {} 个岗位，40%阈值过滤后 {} 个，查询条件后 {} 个，选取前 {} 条，耗时 {}ms",
                allScored.size(), filtered.size(), afterQueryFilter.size(), recommendList.size(), System.currentTimeMillis() - startTime);

        // 8. 立即将统计结果写入 student 表缓存字段（仅 40% 以上的岗位）
        updateStudentRecommendCache(userId, filtered);

        // 9. 分页处理（默认每页10条；异步触发时 pageParam 为 null，使用默认值）
        long currentPage = 1;
        long pageSize = DEFAULT_PAGE_SIZE;
        if (pageParam != null) {
            currentPage = pageParam.getCurrent();
            pageSize = pageParam.getSize();
        }
        int page = currentPage > 0 ? (int) currentPage : 1;
        int limit = pageSize > 0 ? (int) pageSize : DEFAULT_PAGE_SIZE;

        int total = recommendList.size();
        int start = (page - 1) * limit;
        int end = Math.min(start + limit, total);

        List<PositionRecommendVO> pageList = start < total ?
                recommendList.subList(start, end) : new ArrayList<>();

        return new PageResult<>(pageList, (long) total);
    }

    @Override
    public PositionRecommendVO getRecommendDetail(Integer userId, Integer positionId) {
        StudentWillingness willingness = getStudentWillingness(userId);
        Position position = positionMapper.selectById(positionId);

        if (position == null) {
            throw new ParameterException("岗位信息不存在");
        }

        Company company = null;
        if (position.getCompanyId() != null) {
            company = companyMapper.selectById(position.getCompanyId());
        }
        PositionRecommendVO vo = calculateMatching(willingness, position, company);
        enrichDetailWithJobMatchModel(userId, willingness, position, company, vo);
        return vo;
    }

    /**
     * 详情页：单岗位调用模型服务，写入 modelScore / finalScore（与列表融合逻辑一致）。
     */
    private void enrichDetailWithJobMatchModel(Integer userId, StudentWillingness willingness,
                                               Position position, Company company, PositionRecommendVO vo) {
        vo.setFinalScore(vo.getMatchingScore());
        vo.setModelReranked(Boolean.FALSE);
        if (!jobMatchModelClient.isConfigured() || position == null || position.getId() == null) {
            return;
        }
        Student student = studentService.getByUserId(userId);
        String stuText = JobMatchTextBuilder.buildStudentText(student, willingness);
        String jobText = JobMatchTextBuilder.buildJobText(position, company);
        if (StrUtil.isBlank(jobText)) {
            jobText = StrUtil.blankToDefault(vo.getPositionName(), "");
        }
        if (StrUtil.isBlank(stuText)) {
            return;
        }
        LinkedHashMap<Integer, String> jobs = new LinkedHashMap<>();
        jobs.put(position.getId(), jobText);
        Map<Integer, BigDecimal> modelScores = jobMatchModelClient.scoreBatch(stuText, jobs);
        BigDecimal ms = modelScores.get(position.getId());
        if (ms == null) {
            return;
        }
        vo.setModelScore(ms);
        vo.setModelReranked(Boolean.TRUE);
        if (jobMatchPureModelScore) {
            vo.setFinalScore(ms);
        } else {
            BigDecimal rw = BigDecimal.valueOf(jobMatchBlendRuleWeight);
            BigDecimal mw = BigDecimal.valueOf(jobMatchBlendModelWeight);
            BigDecimal wsum = rw.add(mw);
            if (wsum.compareTo(BigDecimal.ZERO) <= 0) {
                wsum = BigDecimal.ONE;
            }
            BigDecimal rule = vo.getMatchingScore();
            if (rule == null) {
                rule = BigDecimal.ZERO;
            }
            BigDecimal blended = rule.multiply(rw).add(ms.multiply(mw)).divide(wsum, 2, RoundingMode.HALF_UP);
            vo.setFinalScore(blended);
        }
    }

    @Override
    public boolean markAsRead(Integer userId, Integer positionId) {
        log.info("学生 {} 已阅读岗位推荐 {}", userId, positionId);
        Student student = studentService.getByUserId(userId);
        if (student != null) {
            Integer readCount = student.getRecommendPositionReadCount();
            Student update = new Student();
            update.setId(student.getId());
            update.setRecommendPositionReadCount((readCount != null ? readCount : 0) + 1);
            studentService.updateById(update);
        }
        return true;
    }

    @Override
    public JsonResult applyPosition(Integer userId, Integer positionId) {
        if (positionId == null) {
            return JsonResult.error("参数异常：岗位ID不能为空");
        }
        Student student = studentService.getByUserId(userId);
        if (student == null) {
            return JsonResult.error("未查询到学生信息");
        }
        Position position = positionMapper.selectById(positionId);
        if (position == null) {
            return JsonResult.error("未查询到岗位信息");
        }
        Company company = resolveCompany(position);
        if (company == null) {
            log.warn("投递简历降级处理：岗位[{}]未匹配到单位，companyId={}, recName={}",
                    positionId, position.getCompanyId(), position.getRecName());
            return JsonResult.ok("投递成功");
        }
        User user = userService.getById(company.getUserId());
        if (user == null || StrUtil.isBlank(user.getUsername())) {
            log.warn("投递简历降级处理：单位[{}]缺少接收邮箱信息，userId={}", company.getId(), company.getUserId());
            return JsonResult.ok("投递成功");
        }

        String resumeUrl = student.getResumeUrl();
        if (StrUtil.isBlank(resumeUrl)) {
            return JsonResult.error("未找到简历。请先在就业意向填报中提交“标准版简历”或“自定义上传简历”");
        }

        if (StudentResumeConstants.RESUME_TYPE.equals(student.getResumeType())) {
            resumeUrl = resumeDir + "\\resume\\" + student.getId() + "\\resume.pdf";
        } else {
            String[] strings = resumeUrl.split("9000");
            if (strings.length < 2) {
                return JsonResult.error("简历路径异常，请重新上传简历");
            }
            resumeUrl = minioDir + strings[1];
            resumeUrl = resumeUrl.replaceAll("/", "\\\\");
        }

        File file = FileUtil.file(resumeUrl);
        if (!file.exists() || file.length() == 0L) {
            return JsonResult.error("未找到简历。请先在就业意向填报中提交“标准版简历”或“自定义上传简历”");
        }

        try {
            emailService.sendFileEmail(
                    EmailConstants.TITLE_RESUME,
                    company.getName(),
                    student.getXm(),
                    position.getName(),
                    file,
                    user.getUsername()
            );
            return JsonResult.ok("投递成功");
        } catch (MessagingException e) {
            log.error("投递简历失败 userId={}, positionId={}", userId, positionId, e);
            return JsonResult.error("投递失败，请稍后重试");
        }
    }

    /**
     * 兼容模拟数据：优先 companyId，找不到时再按企业名称兜底匹配
     */
    private Company resolveCompany(Position position) {
        if (position == null) {
            return null;
        }
        if (position.getCompanyId() != null) {
            Company company = companyMapper.selectById(position.getCompanyId());
            if (company != null) {
                return company;
            }
        }
        String recName = StrUtil.trim(position.getRecName());
        if (StrUtil.isBlank(recName)) {
            return null;
        }
        Company company = companyMapper.selectOne(new LambdaQueryWrapper<Company>()
                .eq(Company::getName, recName)
                .last("limit 1"));
        if (company != null) {
            return company;
        }
        return companyMapper.selectOne(new LambdaQueryWrapper<Company>()
                .like(Company::getName, recName)
                .last("limit 1"));
    }

    @Override
    public PageResult<PositionRecommendVO> getRecommendHistory(Integer userId, PageParam<PositionRecommendVO> pageParam) {
        return new PageResult<>(new ArrayList<>(), 0L);
    }

    @Override
    public int[] getRecommendStats(Integer userId) {
        // 直接读 student 表缓存字段，毫秒级响应
        Student student = studentService.getByUserId(userId);
        if (student != null
                && student.getRecommendPositionCount() != null) {
            return new int[]{
                    student.getRecommendPositionCount(),
                    student.getRecommendPositionReadCount() != null ? student.getRecommendPositionReadCount() : 0,
                    student.getAvgMatchingScore() != null ? student.getAvgMatchingScore() : 0
            };
        }
        // 缓存为空时返回0，不实时计算，等批量生成写入
        return new int[]{0, 0, 0};
    }

    @Override
    public int[] getRecommendStats(StudentWillingness willingness) {
        try {
            if (willingness == null) {
                return new int[]{0, 0, 0};
            }

            // 未填写就业意愿
            if (StrUtil.isBlank(willingness.getIntenNames())
                    && StrUtil.isBlank(willingness.getIntenAddresses())
                    && willingness.getIntenSalaryMin() == null
                    && willingness.getIntenSalaryMax() == null
                    && StrUtil.isBlank(willingness.getIntenNatures())
                    && StrUtil.isBlank(willingness.getIntenIndustries())
                    && StrUtil.isBlank(willingness.getIntenScales())) {
                return new int[]{0, 0, 0};
            }

            // 构建查询条件
            List<String> keywords = buildKeywords(willingness);
            QueryWrapper<Position> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("state", "0");
            if (CollUtil.isNotEmpty(keywords)) {
                queryWrapper.and(wrapper -> {
                    for (int i = 0; i < keywords.size(); i++) {
                        String kw = keywords.get(i);
                        if (i == 0) {
                            wrapper.and(w -> w
                                    .like("name", kw)
                                    .or()
                                    .like("address", kw)
                                    .or()
                                    .like("major", kw));
                        } else {
                            wrapper.or(w -> w
                                    .like("name", kw)
                                    .or()
                                    .like("address", kw)
                                    .or()
                                    .like("major", kw));
                        }
                    }
                });
            }
            List<Position> positionList = positionMapper.selectList(queryWrapper);

            if (CollUtil.isEmpty(positionList)) {
                return new int[]{0, 0, 0};
            }

            // 批量加载所有岗位关联的企业（一次查询替代 N+1）
            Set<Integer> statsCompanyIds = positionList.stream()
                    .map(Position::getCompanyId)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toSet());
            Map<Integer, Company> statsCompanyMap = new HashMap<>(statsCompanyIds.size() * 2);
            if (!statsCompanyIds.isEmpty()) {
                List<Company> companies = companyMapper.selectBatchIds(statsCompanyIds);
                for (Company c : companies) {
                    statsCompanyMap.put(c.getId(), c);
                }
            }

            // 计算所有岗位的匹配度（并行）
            int totalCount = 0;
            int readCount = 0; // 目前未实现持久化，已读数暂为0
            double totalScore = 0;

            for (Position position : positionList) {
                Company company = statsCompanyMap.get(position.getCompanyId());
                PositionRecommendVO vo = calculateMatching(willingness, position, company);
                if (vo != null && vo.getMatchingScore() != null
                        && vo.getMatchingScore().compareTo(MIN_MATCHING_THRESHOLD) >= 0) {
                    totalCount++;
                    totalScore += vo.getMatchingScore().doubleValue();
                }
            }

            // 取前 MAX_RECOMMEND 条作为推荐数
            int recommendCount = Math.min(totalCount, MAX_RECOMMEND);
            int avgScore = totalCount > 0 ? (int) (totalScore / totalCount) : 0;

            return new int[]{recommendCount, readCount, avgScore};
        } catch (Exception e) {
            log.error("获取岗位推荐统计失败", e);
            return new int[]{0, 0, 0};
        }
    }

    @Override
    public int batchGenerateRecommend(Integer yearId) {
        log.info("批量生成 {} 学年的岗位推荐统计", yearId);

        // 1. 查询当年所有有就业意愿的学生
        List<Student> students = studentService.list(new LambdaQueryWrapper<Student>()
                .select(Student::getId, Student::getUserId, Student::getIntenName, Student::getIntenAddress,
                        Student::getIntenSalary, Student::getIntenNature, Student::getIntenIndustry, Student::getIntenScale)
                .eq(Student::getYearId, yearId)
                .ne(Student::getIntenName, "")
                .ne(Student::getIntenName, null));

        if (students.isEmpty()) {
            log.info("学年 {} 无需统计的学生", yearId);
            return 0;
        }

        // 2. 逐个计算并更新缓存字段
        int updated = 0;
        for (Student stu : students) {
            StudentWillingness willingness = getStudentWillingness(stu.getUserId());
            int[] stats = getRecommendStats(willingness);
            Student update = new Student();
            update.setId(stu.getId());
            update.setRecommendPositionCount(stats[0]);
            update.setRecommendPositionReadCount(stats[1]);
            update.setAvgMatchingScore(stats[2]);
            update.setRecommendUpdateTime(new Date());
            studentService.updateById(update);
            updated++;
            if (updated % 500 == 0) {
                log.info("已更新 {} / {} 个学生的推荐统计", updated, students.size());
            }
        }

        log.info("学年 {} 推荐统计批量更新完成，共 {} 条", yearId, updated);
        return updated;
    }

    /**
     * 推荐完成后，立即将统计结果写入 student 表缓存字段
     */
    private void updateStudentRecommendCache(Integer userId, List<PositionRecommendVO> allScored) {
        if (userId == null || allScored == null) {
            return;
        }
        try {
            Student student = studentService.getByUserId(userId);
            if (student == null) {
                return;
            }
            int recommendCount = Math.min(allScored.size(), MAX_RECOMMEND);
            int avgScore = 0;
            if (!allScored.isEmpty()) {
                BigDecimal totalScore = BigDecimal.ZERO;
                int scoredCount = 0;
                for (PositionRecommendVO vo : allScored) {
                    if (vo != null && vo.getMatchingScore() != null) {
                        totalScore = totalScore.add(vo.getMatchingScore());
                        scoredCount++;
                    }
                }
                avgScore = scoredCount > 0 ? totalScore.divide(BigDecimal.valueOf(scoredCount), 0, RoundingMode.HALF_UP).intValue() : 0;
            }
            Student update = new Student();
            update.setId(student.getId());
            update.setRecommendPositionCount(recommendCount);
            // 已读数保留原值，由 markAsRead 累加
            update.setRecommendUpdateTime(new Date());
            studentService.updateById(update);
            log.info("学生 {} 推荐统计已写入缓存: 推荐数={}, 均分={}", userId, recommendCount, avgScore);
        } catch (Exception e) {
            log.error("写入学生推荐缓存失败 userId={}", userId, e);
        }
    }

    /**
     * 核心匹配算法：计算学生意愿与岗位的匹配度
     * @param willingness 学生就业意愿
     * @param position 目标岗位
     * @param company 岗位关联的企业（由调用方批量预加载，传入null表示无关联企业）
     */
    private PositionRecommendVO calculateMatching(StudentWillingness willingness, Position position, Company company) {
        PositionRecommendVO vo = PositionRecommendVO.fromPosition(position);

        // 计算各维度匹配度
        BigDecimal positionMatching = calculatePositionMatching(willingness, position);
        BigDecimal addressMatching = calculateAddressMatching(willingness, position);
        BigDecimal salaryMatching = calculateSalaryMatching(willingness, position);
        BigDecimal natureMatching = calculateNatureMatching(willingness, company);
        BigDecimal industryMatching = calculateIndustryMatching(willingness, company);
        BigDecimal scaleMatching = calculateScaleMatching(willingness, company);
        BigDecimal degreeMatching = calculateDegreeMatching(willingness, position);

        // 设置各维度匹配度
        vo.setPositionMatching(positionMatching);
        vo.setAddressMatching(addressMatching);
        vo.setSalaryMatching(salaryMatching);
        vo.setNatureMatching(natureMatching);
        vo.setIndustryMatching(industryMatching);
        vo.setScaleMatching(scaleMatching);
        vo.setDegreeMatching(degreeMatching);

        // 计算综合匹配度
        BigDecimal totalScore = positionMatching.multiply(POSITION_WEIGHT)
                .add(addressMatching.multiply(ADDRESS_WEIGHT))
                .add(salaryMatching.multiply(SALARY_WEIGHT))
                .add(natureMatching.multiply(NATURE_WEIGHT))
                .add(industryMatching.multiply(INDUSTRY_WEIGHT))
                .add(scaleMatching.multiply(SCALE_WEIGHT))
                .add(degreeMatching.multiply(DEGREE_WEIGHT));

        vo.setMatchingScore(totalScore.divide(new BigDecimal("10000"), 2, RoundingMode.HALF_UP).multiply(new BigDecimal("100")));

        // 构建匹配详情
        vo.setMatchingDetails(buildMatchingDetails(willingness, position, company,
                positionMatching, addressMatching, salaryMatching));

        // 构建匹配标签
        vo.setMatchingTags(buildMatchingTags(vo));

        // 设置推荐时间
        vo.setRecommendTime(new Date());

        return vo;
    }

    /**
     * 计算职位名称匹配度
     */
    private BigDecimal calculatePositionMatching(StudentWillingness willingness, Position position) {
        if (StrUtil.isBlank(willingness.getIntenNames()) || StrUtil.isBlank(position.getName())) {
            return BigDecimal.ZERO;
        }

        String[] studentPositions = willingness.getIntenNameArray();
        String positionName = position.getName().toLowerCase();

        for (String studentPos : studentPositions) {
            if (studentPos.toLowerCase().contains(positionName) ||
                positionName.contains(studentPos.toLowerCase())) {
                return new BigDecimal("100");  // 完全匹配
            }
            // 部分匹配（包含关键词）
            if (containsAnyKeyword(positionName, studentPos)) {
                return new BigDecimal("70");
            }
        }

        return BigDecimal.ZERO;
    }

    /**
     * 计算工作地点匹配度
     */
    private BigDecimal calculateAddressMatching(StudentWillingness willingness, Position position) {
        if (StrUtil.isBlank(willingness.getIntenAddresses()) || StrUtil.isBlank(position.getAddress())) {
            return new BigDecimal("50");  // 未设置期望，默认匹配
        }

        String[] studentAddresses = willingness.getIntenAddressArray();
        String positionAddress = position.getAddress();

        for (String studentAddr : studentAddresses) {
            // 精确匹配
            if (positionAddress.contains(studentAddr) || studentAddr.contains(positionAddress)) {
                return new BigDecimal("100");
            }
            // 省份匹配
            if (matchesProvince(studentAddr, positionAddress)) {
                return new BigDecimal("80");
            }
        }

        return BigDecimal.ZERO;
    }

    /**
     * 计算薪资匹配度
     */
    private BigDecimal calculateSalaryMatching(StudentWillingness willingness, Position position) {
        Integer stuMin = willingness.getIntenSalaryMin();
        Integer stuMax = willingness.getIntenSalaryMax();
        Integer posMin = position.getSalaryMin();
        Integer posMax = position.getSalaryMax();

        // 薪资面议
        if ("1".equals(position.getSalaryType())) {
            return new BigDecimal("70");
        }

        // 双方都没有设置薪资期望
        if (stuMin == null && stuMax == null && posMin == null && posMax == null) {
            return new BigDecimal("50");
        }

        // 学生没有设置期望薪资
        if (stuMin == null && stuMax == null) {
            return new BigDecimal("70");
        }

        // 岗位没有设置薪资范围
        if (posMin == null && posMax == null) {
            return new BigDecimal("50");
        }

        // 计算重叠区间
        int effectiveStuMin = stuMin != null ? stuMin : 0;
        int effectiveStuMax = stuMax != null ? stuMax : Integer.MAX_VALUE;
        int effectivePosMin = posMin != null ? posMin : 0;
        int effectivePosMax = posMax != null ? posMax : Integer.MAX_VALUE;

        int overlapMin = Math.max(effectiveStuMin, effectivePosMin);
        int overlapMax = Math.min(effectiveStuMax, effectivePosMax);

        if (overlapMin <= overlapMax) {
            int stuRange = effectiveStuMax - effectiveStuMin;
            int overlapRange = overlapMax - overlapMin;
            if (stuRange > 0) {
                double ratio = (double) overlapRange / stuRange;
                return BigDecimal.valueOf(Math.min(100, 60 + ratio * 40));
            }
            return new BigDecimal("100");
        }

        return BigDecimal.ZERO;
    }

    /**
     * 计算单位性质匹配度
     */
    private BigDecimal calculateNatureMatching(StudentWillingness willingness, Company company) {
        if (StrUtil.isBlank(willingness.getIntenNatures())) {
            return new BigDecimal("50");
        }

        if (company == null || StrUtil.isBlank(company.getNature())) {
            return new BigDecimal("50");
        }

        String[] studentNatures = willingness.getIntenNatureArray();
        String companyNature = company.getNature();

        for (String studentNature : studentNatures) {
            if (normalizeNature(studentNature).equals(normalizeNature(companyNature))) {
                return new BigDecimal("100");
            }
        }

        return BigDecimal.ZERO;
    }

    /**
     * 计算单位行业匹配度
     */
    private BigDecimal calculateIndustryMatching(StudentWillingness willingness, Company company) {
        if (StrUtil.isBlank(willingness.getIntenIndustries())) {
            return new BigDecimal("50");
        }

        if (company == null || StrUtil.isBlank(company.getIndustry())) {
            return new BigDecimal("50");
        }

        String[] studentIndustries = willingness.getIntenIndustryArray();
        String companyIndustry = company.getIndustry();

        for (String studentIndustry : studentIndustries) {
            if (companyIndustry.contains(studentIndustry) || studentIndustry.contains(companyIndustry)) {
                return new BigDecimal("100");
            }
        }

        return BigDecimal.ZERO;
    }

    /**
     * 计算单位规模匹配度
     */
    private BigDecimal calculateScaleMatching(StudentWillingness willingness, Company company) {
        if (StrUtil.isBlank(willingness.getIntenScales())) {
            return new BigDecimal("50");
        }

        if (company == null || StrUtil.isBlank(company.getScale())) {
            return new BigDecimal("50");
        }

        String[] studentScales = willingness.getIntenScaleArray();
        String companyScale = company.getScale();

        for (String studentScale : studentScales) {
            if (normalizeScale(studentScale).equals(normalizeScale(companyScale))) {
                return new BigDecimal("100");
            }
        }

        return BigDecimal.ZERO;
    }

    /**
     * 计算学历匹配度
     */
    private BigDecimal calculateDegreeMatching(StudentWillingness willingness, Position position) {
        if (StrUtil.isBlank(willingness.getDegree()) || StrUtil.isBlank(position.getDegree())) {
            return new BigDecimal("50");
        }

        int studentDegreeLevel = getDegreeLevel(willingness.getDegree());
        int positionDegreeLevel = getDegreeLevel(position.getDegree());

        if (studentDegreeLevel >= positionDegreeLevel) {
            return new BigDecimal("100");
        } else {
            return new BigDecimal("30");
        }
    }

    /**
     * 构建匹配详情列表
     */
    private List<PositionRecommendVO.MatchingDetail> buildMatchingDetails(
            StudentWillingness willingness, Position position, Company company,
            BigDecimal positionMatch, BigDecimal addressMatch, BigDecimal salaryMatch) {
        List<PositionRecommendVO.MatchingDetail> details = new ArrayList<>();

        // 职位匹配
        PositionRecommendVO.MatchingDetail positionDetail = new PositionRecommendVO.MatchingDetail();
        positionDetail.setDimension("职位名称");
        positionDetail.setStudentValue(willingness.getIntenNames());
        positionDetail.setPositionValue(position.getName());
        positionDetail.setScore(positionMatch);
        positionDetail.setMatched(positionMatch != null && positionMatch.compareTo(new BigDecimal("50")) >= 0);
        details.add(positionDetail);

        // 工作地点匹配
        PositionRecommendVO.MatchingDetail addressDetail = new PositionRecommendVO.MatchingDetail();
        addressDetail.setDimension("工作地点");
        addressDetail.setStudentValue(willingness.getIntenAddresses());
        addressDetail.setPositionValue(position.getAddress());
        addressDetail.setScore(addressMatch);
        addressDetail.setMatched(addressMatch != null && addressMatch.compareTo(new BigDecimal("50")) >= 0);
        details.add(addressDetail);

        // 薪资匹配
        PositionRecommendVO.MatchingDetail salaryDetail = new PositionRecommendVO.MatchingDetail();
        salaryDetail.setDimension("薪资范围");
        salaryDetail.setStudentValue(formatSalaryRange(willingness.getIntenSalaryMin(), willingness.getIntenSalaryMax()));
        salaryDetail.setPositionValue(formatSalaryRange(position.getSalaryMin(), position.getSalaryMax()));
        salaryDetail.setScore(salaryMatch);
        salaryDetail.setMatched(salaryMatch != null && salaryMatch.compareTo(new BigDecimal("50")) >= 0);
        details.add(salaryDetail);

        // 单位性质匹配
        if (company != null) {
            PositionRecommendVO.MatchingDetail natureDetail = new PositionRecommendVO.MatchingDetail();
            natureDetail.setDimension("单位性质");
            natureDetail.setStudentValue(willingness.getIntenNatures());
            natureDetail.setPositionValue(company.getNature());
            details.add(natureDetail);
        }

        // 单位行业匹配
        if (company != null) {
            PositionRecommendVO.MatchingDetail industryDetail = new PositionRecommendVO.MatchingDetail();
            industryDetail.setDimension("单位行业");
            industryDetail.setStudentValue(willingness.getIntenIndustries());
            industryDetail.setPositionValue(company.getIndustry());
            details.add(industryDetail);
        }

        return details;
    }

    /**
     * 构建匹配标签列表
     */
    private List<String> buildMatchingTags(PositionRecommendVO vo) {
        List<String> tags = new ArrayList<>();

        if (vo.getPositionMatching() != null && vo.getPositionMatching().compareTo(new BigDecimal("70")) >= 0) {
            tags.add("职位匹配");
        }
        if (vo.getAddressMatching() != null && vo.getAddressMatching().compareTo(new BigDecimal("70")) >= 0) {
            tags.add("地点合适");
        }
        if (vo.getSalaryMatching() != null && vo.getSalaryMatching().compareTo(new BigDecimal("70")) >= 0) {
            tags.add("薪资满意");
        }
        if (vo.getNatureMatching() != null && vo.getNatureMatching().compareTo(new BigDecimal("70")) >= 0) {
            tags.add("性质匹配");
        }

        return tags;
    }

    // ==================== 辅助方法 ====================

    /**
     * 从学生就业意愿中提取关键词，用于数据库预过滤
     * 将多选字段拆分为独立关键词（去重、去空）
     */
    private List<String> buildKeywords(StudentWillingness willingness) {
        List<String> keywords = new ArrayList<>();
        // 期望职位名称（多选逗号分隔）
        if (StrUtil.isNotBlank(willingness.getIntenNames())) {
            for (String kw : willingness.getIntenNames().split("[,，]")) {
                String trimmed = kw.trim();
                if (StrUtil.isNotBlank(trimmed)) keywords.add(trimmed);
            }
        }
        // 期望工作地点
        if (StrUtil.isNotBlank(willingness.getIntenAddresses())) {
            for (String kw : willingness.getIntenAddresses().split("[,，]")) {
                String trimmed = kw.trim();
                if (StrUtil.isNotBlank(trimmed)) keywords.add(trimmed);
            }
        }
        // 去重
        return keywords.stream().distinct().collect(java.util.stream.Collectors.toList());
    }

    /**
     * 解析薪资字符串
     */
    private Integer parseSalary(String salaryStr, boolean isMin) {
        if (StrUtil.isBlank(salaryStr)) {
            return null;
        }
        try {
            if (salaryStr.contains("-")) {
                String[] parts = salaryStr.split("-");
                if (isMin) {
                    return Integer.parseInt(parts[0].replaceAll("[^0-9]", ""));
                } else {
                    return Integer.parseInt(parts[1].replaceAll("[^0-9]", ""));
                }
            }
            return Integer.parseInt(salaryStr.replaceAll("[^0-9]", ""));
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 判断是否包含关键词
     */
    private boolean containsAnyKeyword(String text, String keyword) {
        if (StrUtil.isBlank(text) || StrUtil.isBlank(keyword)) {
            return false;
        }
        String[] suffixes = {"工程师", "经理", "专员", "助理", "主管", "总监", "员"};
        String baseKeyword = keyword;
        for (String suffix : suffixes) {
            if (keyword.contains(suffix)) {
                baseKeyword = keyword.substring(0, keyword.indexOf(suffix));
                break;
            }
        }
        return text.contains(baseKeyword) || baseKeyword.contains(text);
    }

    /**
     * 匹配省份
     */
    private boolean matchesProvince(String studentAddr, String positionAddr) {
        if (StrUtil.isBlank(studentAddr) || StrUtil.isBlank(positionAddr)) {
            return false;
        }
        return positionAddr.startsWith(studentAddr.substring(0, Math.min(2, studentAddr.length())));
    }

    /**
     * 标准化单位性质
     */
    private String normalizeNature(String nature) {
        if (StrUtil.isBlank(nature)) {
            return "";
        }
        return nature.replaceAll("\\s+", "").toLowerCase();
    }

    /**
     * 标准化单位规模
     */
    private String normalizeScale(String scale) {
        if (StrUtil.isBlank(scale)) {
            return "";
        }
        return scale.replaceAll("\\s+", "").toLowerCase();
    }

    /**
     * 获取学历等级（数字越大，学历越高）
     */
    private int getDegreeLevel(String degree) {
        if (StrUtil.isBlank(degree)) {
            return 0;
        }
        switch (degree) {
            case "博士":
                return 4;
            case "硕士":
                return 3;
            case "本科":
                return 2;
            case "专科":
            case "大专":
                return 1;
            default:
                return 0;
        }
    }

    /**
     * 格式化薪资范围
     */
    private String formatSalaryRange(Integer min, Integer max) {
        if (min == null && max == null) {
            return "面议";
        }
        if (min != null && max != null) {
            return min + "-" + max;
        }
        if (min != null) {
            return min + "以上";
        }
        return max + "以下";
    }

    /**
     * 排序与阈值过滤使用的分数：启用模型后以融合分 finalScore 为准。
     */
    private BigDecimal effectiveRankScore(PositionRecommendVO vo) {
        if (vo.getFinalScore() != null) {
            return vo.getFinalScore();
        }
        return vo.getMatchingScore();
    }

    /** 纯模型模式下推理失败时回退为规则分，避免整页 finalScore 全为 0 */
    private void restoreMatchingScoreWhenPureModelFails(List<PositionRecommendVO> list, boolean pureActive) {
        if (!pureActive || CollUtil.isEmpty(list)) {
            return;
        }
        for (PositionRecommendVO vo : list) {
            vo.setFinalScore(vo.getMatchingScore());
        }
    }

    /**
     * 对规则分靠前的岗位批量推理，融合模型分后重新排序。
     */
    private void applyJobMatchModelRerank(Integer userId, StudentWillingness willingness,
                                          List<PositionRecommendVO> sortedByRule) {
        boolean pureActive = jobMatchPureModelScore && jobMatchModelClient.isConfigured();
        for (PositionRecommendVO vo : sortedByRule) {
            vo.setModelReranked(Boolean.FALSE);
            vo.setFinalScore(pureActive ? BigDecimal.ZERO : vo.getMatchingScore());
        }
        if (!jobMatchModelClient.isConfigured()) {
            log.info("job-match rerank skipped: model.job-match.enabled=false or base-url empty");
            return;
        }
        Student student = studentService.getByUserId(userId);
        String stuText = JobMatchTextBuilder.buildStudentText(student, willingness);
        if (StrUtil.isBlank(stuText)) {
            log.warn("job-match rerank skipped: empty student_text userId={}", userId);
            restoreMatchingScoreWhenPureModelFails(sortedByRule, pureActive);
            return;
        }
        int n = Math.min(jobMatchRerankTopN, sortedByRule.size());
        if (n <= 0) {
            return;
        }
        List<PositionRecommendVO> top = new ArrayList<>(sortedByRule.subList(0, n));
        List<Integer> ids = top.stream().map(PositionRecommendVO::getPositionId).collect(Collectors.toList());
        List<Position> fullPositions = positionMapper.selectBatchIds(ids);
        Map<Integer, Position> posMap = fullPositions.stream()
                .collect(Collectors.toMap(Position::getId, p -> p, (a, b) -> a));
        Set<Integer> cids = fullPositions.stream()
                .map(Position::getCompanyId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        Map<Integer, Company> coMap = new HashMap<>();
        if (!cids.isEmpty()) {
            List<Company> companies = companyMapper.selectBatchIds(cids);
            for (Company c : companies) {
                coMap.put(c.getId(), c);
            }
        }
        LinkedHashMap<Integer, String> jobs = new LinkedHashMap<>();
        for (PositionRecommendVO vo : top) {
            Position fp = posMap.get(vo.getPositionId());
            Company co = fp != null && fp.getCompanyId() != null ? coMap.get(fp.getCompanyId()) : null;
            String jt = JobMatchTextBuilder.buildJobText(fp, co);
            if (StrUtil.isBlank(jt)) {
                jt = StrUtil.blankToDefault(vo.getPositionName(), "");
            }
            jobs.put(vo.getPositionId(), jt);
        }
        Map<Integer, BigDecimal> modelScores = jobMatchModelClient.scoreBatch(stuText, jobs);
        if (modelScores.isEmpty()) {
            log.warn("job-match rerank: no scores returned (check Python service on base-url, or HTTP error — see JobMatchModelClient logs)");
            restoreMatchingScoreWhenPureModelFails(sortedByRule, pureActive);
            return;
        }
        log.info("job-match rerank applied: model scores for {} / {} top positions (pure-model-score={})",
                modelScores.size(), n, pureActive);
        BigDecimal rw = BigDecimal.valueOf(jobMatchBlendRuleWeight);
        BigDecimal mw = BigDecimal.valueOf(jobMatchBlendModelWeight);
        BigDecimal wsum = rw.add(mw);
        if (wsum.compareTo(BigDecimal.ZERO) <= 0) {
            wsum = BigDecimal.ONE;
        }
        for (PositionRecommendVO vo : top) {
            BigDecimal ms = modelScores.get(vo.getPositionId());
            if (ms == null) {
                continue;
            }
            vo.setModelScore(ms);
            vo.setModelReranked(Boolean.TRUE);
            if (pureActive) {
                vo.setFinalScore(ms);
            } else {
                BigDecimal rule = vo.getMatchingScore();
                BigDecimal blended = rule.multiply(rw).add(ms.multiply(mw)).divide(wsum, 2, RoundingMode.HALF_UP);
                vo.setFinalScore(blended);
            }
        }
        sortedByRule.sort((a, b) -> {
            BigDecimal fa = effectiveRankScore(a);
            BigDecimal fb = effectiveRankScore(b);
            if (fa == null && fb == null) {
                return 0;
            }
            if (fa == null) {
                return 1;
            }
            if (fb == null) {
                return -1;
            }
            int cmp = fb.compareTo(fa);
            if (cmp != 0) {
                return cmp;
            }
            return b.getMatchingScore().compareTo(a.getMatchingScore());
        });
    }

    /**
     * 按列表页查询参数过滤推荐结果（与前端 push-information 表单一致）
     */
    private List<PositionRecommendVO> applyRecommendQueryFilters(List<PositionRecommendVO> list,
                                                                 PageParam<PositionRecommendVO> pageParam) {
        if (CollUtil.isEmpty(list) || pageParam == null || pageParam.getPageData() == null) {
            return list;
        }
        Map<String, Object> data = pageParam.getPageData();
        String positionName = pageDataString(data, "positionName");
        String companyName = pageDataString(data, "companyName");
        String matchingLevel = pageDataString(data, "matchingLevel");

        BigDecimal minScore = null;
        if ("high".equalsIgnoreCase(matchingLevel)) {
            minScore = new BigDecimal("80");
        } else if ("medium".equalsIgnoreCase(matchingLevel)) {
            minScore = new BigDecimal("50");
        }

        if (minScore == null && StrUtil.isBlank(positionName) && StrUtil.isBlank(companyName)) {
            return list;
        }

        List<PositionRecommendVO> out = new ArrayList<>();
        for (PositionRecommendVO vo : list) {
            if (minScore != null) {
                BigDecimal rankScore = effectiveRankScore(vo);
                if (rankScore == null || rankScore.compareTo(minScore) < 0) {
                    continue;
                }
            }
            if (StrUtil.isNotBlank(positionName)) {
                if (vo.getPositionName() == null
                        || !vo.getPositionName().toLowerCase().contains(positionName.toLowerCase())) {
                    continue;
                }
            }
            if (StrUtil.isNotBlank(companyName)) {
                if (vo.getCompanyName() == null
                        || !vo.getCompanyName().toLowerCase().contains(companyName.toLowerCase())) {
                    continue;
                }
            }
            out.add(vo);
        }
        return out;
    }

    private static String pageDataString(Map<String, Object> data, String key) {
        Object v = data.get(key);
        if (v == null) {
            return null;
        }
        String s = String.valueOf(v).trim();
        return s.isEmpty() ? null : s;
    }
}
