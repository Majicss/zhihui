package com.egao.common.module.careerCounsel.service.impl;


import cn.hutool.core.lang.Console;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.component.wechat.WeChatUtils;
import com.egao.common.core.exception.BusinessException;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.manage.CommonRefService;
import com.egao.common.module.careerCounsel.constants.CareerCounselConstants;
import com.egao.common.module.careerCounsel.entity.CounselInfo;
import com.egao.common.module.careerCounsel.entity.CounselRecord;
import com.egao.common.module.careerCounsel.entity.CounselStudentInfo;
import com.egao.common.module.careerCounsel.entity.vo.CounselRecordVo;
import com.egao.common.module.careerCounsel.entity.vo.ReserveParam;
import com.egao.common.module.careerCounsel.entity.vo.UpdateParam;
import com.egao.common.module.careerCounsel.mapper.CounselInfoMapper;
import com.egao.common.module.careerCounsel.mapper.CounselRecordMapper;
import com.egao.common.module.careerCounsel.mapper.CounselStudentInfoMapper;
import com.egao.common.module.careerCounsel.service.ICounselInformRecordService;
import com.egao.common.module.careerCounsel.service.ICounselRecordService;
import com.egao.common.module.counsel.entity.CounselStudent;
import com.egao.common.module.counsel.mapper.CounselStudentMapper;
import com.egao.common.module.recommendation.entity.DirectionalApplicationForm;
import com.egao.common.module.recommendation.entity.vo.DirectionalApplicationFormVO;
import com.egao.common.module.recommendation.entity.vo.RecommendationAuditParam;
import com.egao.common.module.recommendation.entity.vo.RecommendationListVo;
import com.egao.common.module.student.entity.Student;
import com.egao.common.module.student.mapper.StudentMapper;
import com.egao.common.module.system.constants.DictConstants;
import com.egao.common.module.system.entity.College;
import com.egao.common.module.system.entity.Major;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.system.mapper.CollegeMapper;
import com.egao.common.module.system.mapper.MajorMapper;
import com.egao.common.module.system.service.DictService;
import com.egao.common.module.system.service.EmailService;
import com.egao.common.module.system.service.MajorService;
import com.egao.common.module.workLog.entity.WorkLog;
import com.egao.common.module.workLog.entity.vo.WorkLogVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.egao.common.module.careerCounsel.constants.CareerCounselConstants.COUNSEL_STATUS_CANCEL;
import static org.apache.tomcat.jni.Socket.send;


/**
 *  服务实现类
 *
 * @author ly
 */
@Service
public class CounselRecordServiceImpl extends ServiceImpl<CounselRecordMapper, CounselRecord> implements ICounselRecordService {

    private final CounselStudentMapper counselStudentMapper;
    private MajorService majorService;
    private CounselInfoMapper counselInfoMapper;
    private CounselStudentInfoMapper counselStudentInfoMapper;
    private StudentMapper studentMapper;
    private ICounselInformRecordService counselInformRecordService;
    private CollegeMapper collegeMapper;
    private DictService dictService;

    @Autowired
    public CounselRecordServiceImpl(MajorService majorService, CounselInfoMapper counselInfoMapper,
                                    CounselStudentInfoMapper counselStudentInfoMapper,
                                    StudentMapper studentMapper, ICounselInformRecordService counselInformRecordService,
                                    CollegeMapper collegeMapper, DictService dictService, CounselStudentMapper counselStudentMapper) {
        this.majorService = majorService;
        this.counselInfoMapper = counselInfoMapper;
        this.counselStudentInfoMapper = counselStudentInfoMapper;
        this.studentMapper = studentMapper;
        this.counselInformRecordService = counselInformRecordService;
        this.collegeMapper = collegeMapper;
        this.dictService = dictService;
        this.counselStudentMapper = counselStudentMapper;
    }


    @Transactional
    @Override
    public JsonResult add(ReserveParam params) {
        Integer userId = getCurrentUserId();

        // 获取咨询学生信息并判断是否被拉黑
        CounselStudentInfo counselStudentInfo = getCounselStudentInfo(userId);
        checkBlacklistStatus(counselStudentInfo);

        // 判断咨询信息是否可预约
        CounselInfo counselInfo = counselInfoMapper.selectOne(new QueryWrapper<CounselInfo>().eq("id", params.getCounselInfoId()));
        if (counselInfo.getStatus() == COUNSEL_STATUS_CANCEL) {
            return JsonResult.error("该咨询已取消，不可预约！");
        }
        if(counselInfo.getSurplusCount() == 0){
            return JsonResult.error("该咨询已约满，不可预约！");
        }
        // 获取当前日期（不包含时间）并计算日期差
        LocalDate now = LocalDate.now();
        LocalDate counselDate = counselInfo.getCounselDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        Long daysDiff = counselDate.toEpochDay() - now.toEpochDay();
        if (daysDiff <= 1) {
            return JsonResult.error("报名已截止，不可预约！");
        }
        String counselTime = counselInfo.getCounselTime();
        // 判断是否存在同一时间的预约，若有则不能预约
        List<CounselInfo> counselInfos = counselInfoMapper.selectList(new QueryWrapper<CounselInfo>().eq("counsel_date", counselDate).eq("counsel_time", counselTime));
        Set<Integer> counselInfoIds = counselInfos.stream().map(CounselInfo::getId).collect(Collectors.toSet());
        // 查询用户是否有预约这些咨询安排
        CounselRecord existingRecord = baseMapper.selectOne(new QueryWrapper<CounselRecord>().eq("user_id", userId).ne("status",COUNSEL_STATUS_CANCEL).in("counsel_info_id", counselInfoIds).last("LIMIT 1"));
        if (existingRecord != null) {
            // 用户已预约该时间段的咨询，执行相关逻辑
            return JsonResult.error("您已预约该时间段的咨询，不能重复预约");
        }

        //插入咨询记录
        CounselRecord model = baseMapper.selectOne(new QueryWrapper<CounselRecord>().eq("user_id", userId).eq("counsel_info_id", params.getCounselInfoId()));
        if (model == null) {
            model = new CounselRecord();
            //设置咨询记录部分信息
            model.setUserId(userId);
            model.setCounselInfoId(params.getCounselInfoId());
            model.setCounselContent(params.getCounselContent());
            model.setAttachmentUrl(params.getAttachmentUrl());
            BeanUtils.copyProperties(counselInfo, model,"id");

            model.setStatus(CareerCounselConstants.COUNSEL_STATUS_SUBMIT);
            model.setCreateTime(new Date());
            model.setUpdateTime(new Date());
            baseMapper.insert(model);

            //修改咨询信息的可预约数
            counselInfo.setSurplusCount(counselInfo.getSurplusCount() - 1);
            counselInfoMapper.updateById(counselInfo);

            //短信提醒预约时间地点
            sendInform(counselStudentInfo, counselInfo, model, false);

            return JsonResult.ok("预约成功");
        }

        if (model.getStatus()== COUNSEL_STATUS_CANCEL) {
            model.setCounselContent(params.getCounselContent());
            model.setAttachmentUrl(params.getAttachmentUrl());
            model.setStatus(CareerCounselConstants.COUNSEL_STATUS_SUBMIT);
            model.setUpdateTime(new Date());
            baseMapper.updateById(model);

            //修改咨询信息的可预约数
            counselInfo.setSurplusCount(counselInfo.getSurplusCount() - 1);
            counselInfoMapper.updateById(counselInfo);

            //短信提醒预约时间地点
            sendInform(counselStudentInfo, counselInfo, model, false);

            return JsonResult.ok("预约成功");
        }

        return JsonResult.error("不可重复预约");
    }


    @Override
    public PageResult<CounselRecord> list(PageParam<CounselRecord> page) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        Integer userId = curUser.getUserId();

        QueryWrapper<CounselRecord> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id",userId);
        wrapper.eq(page.getPageData().get("counselType") != null, "counsel_type", page.getPageData().get("counselType"));
        wrapper.eq(page.getPageData().get("teacherName") != null, "teacher_name", page.getPageData().get("teacherName"));
        wrapper.like(page.getPageData().get("counselContent") != null, "counsel_content", page.getPageData().get("counselContent"));
        wrapper.eq(page.getPageData().get("counselPlace") != null, "counsel_place", page.getPageData().get("counselPlace"));
        wrapper.ge(page.getPageData().get("beginDate") != null, "counsel_date", page.getPageData().get("beginDate"));
        wrapper.lt(page.getPageData().get("endDate") != null, "counsel_date", page.getPageData().get("endDate"));
        wrapper.eq(page.getPageData().get("counselTime") != null, "counsel_time", page.getPageData().get("counselTime"));
//        wrapper.eq(page.getPageData().get("status") != null, "status", page.getPageData().get("status"));
        Object statusValue = page.getPageData().get("status");
        if (statusValue != null) {
            if (statusValue instanceof Integer) {
                wrapper.eq("status", statusValue);
            } else if (statusValue instanceof String) {
                List<Integer> statusList = parseStatusList((String) statusValue);
                wrapper.in("status", statusList);
            } else {
                throw new IllegalArgumentException("status 必须是数字或逗号分隔的数字字符串");
            }
        }
        wrapper.orderByDesc("update_time");

        return new PageResult<>(this.page(page,wrapper).getRecords(), page.getTotal());
    }


    @Transactional
    @Override
    public JsonResult cancelCounsel(Integer id) {
        if (id == null) {
            throw new ParameterException("id为空");
        }

        CounselRecord model = baseMapper.selectById(id);

        // 获取当前日期（不包含时间）并计算日期差
        LocalDate now = LocalDate.now();
        LocalDate counselDate = model.getCounselDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        Long daysDiff = counselDate.toEpochDay() - now.toEpochDay();
        if (daysDiff <= 1) {
            return JsonResult.error("咨询前一天不可取消！");
        }

        //修改咨询记录
        model.setStatus(COUNSEL_STATUS_CANCEL);
        model.setUpdateTime(new Date());
        baseMapper.updateById(model);

        //修改咨询信息的可预约人数
        CounselInfo counselInfo = counselInfoMapper.selectOne(new QueryWrapper<CounselInfo>().eq("id", model.getCounselInfoId()));
        counselInfo.setSurplusCount(counselInfo.getSurplusCount() + 1);
        counselInfoMapper.updateById(counselInfo);

        //短信提醒取消成功
        Integer userId = getCurrentUserId();
        CounselStudentInfo counselStudentInfo = counselStudentInfoMapper.selectOne(new QueryWrapper<CounselStudentInfo>().eq("user_id", userId));
        sendInform(counselStudentInfo, counselInfo, model, true);

        return JsonResult.ok("取消成功");
    }

    @Override
    public JsonResult updateCounsel(UpdateParam params) {
        Integer id = params.getCounselRecordId();
        CounselRecord model = baseMapper.selectById(id);
        if (model.getStatus() != CareerCounselConstants.COUNSEL_STATUS_REJECT) {
            return JsonResult.error("暂不可修改！");
        }
        model.setCounselContent(params.getCounselContent());
        model.setAttachmentUrl(params.getAttachmentUrl());
        model.setUpdateTime(new Date());
        model.setStatus(CareerCounselConstants.COUNSEL_STATUS_SUBMIT);
        baseMapper.updateById(model);
        return JsonResult.ok();
    }

    /**
     *私有方法
     */

    //获取当前用户id
    private Integer getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        return curUser.getUserId();
    }

    //获取咨询学生信息
    private CounselStudentInfo getCounselStudentInfo(Integer userId) {
        CounselStudentInfo counselStudentInfo = counselStudentInfoMapper.selectOne(new QueryWrapper<CounselStudentInfo>().eq("user_id", userId));
        if (counselStudentInfo == null) {
            counselStudentInfo = new CounselStudentInfo();
            Student student = studentMapper.selectOne(new QueryWrapper<Student>().eq("user_id", userId));

            BeanUtils.copyProperties(student, counselStudentInfo,"id");
            counselStudentInfo.setBlacklist(CareerCounselConstants.COUNSEL_NOT_BLACKLIST);
            counselStudentInfo.setCreateTime(new Date());
            counselStudentInfo.setUpdateTime(new Date());
            counselStudentInfoMapper.insert(counselStudentInfo);
        }
        return counselStudentInfo;
    }

    //判断用户是否被拉黑
    private boolean checkBlacklistStatus(CounselStudentInfo counselStudentInfo) {
        if (counselStudentInfo.getBlacklist() == CareerCounselConstants.COUNSEL_BLACKLIST) {
            Date blackedTime = counselStudentInfo.getLatestNoSignTime();
            LocalDate blackedDate = blackedTime.toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();
            LocalDate unblockDate = blackedDate.plusMonths(1);

            if (unblockDate.isBefore(LocalDate.now())) {
                counselStudentInfo.setBlacklist(CareerCounselConstants.COUNSEL_NOT_BLACKLIST);
                counselStudentInfoMapper.updateById(counselStudentInfo);
                return true;
            } else {
                throw new BusinessException("由于你2次未履约，被拉黑至" + unblockDate);
            }
        }
        return true;
    }

    // 短信通知
    private void sendInform(CounselStudentInfo counselStudentInfo, CounselInfo counselInfo, CounselRecord model, boolean isCancel) {
        String[] xh = new String[]{counselStudentInfo.getXh()};
        String xm = counselStudentInfo.getXm();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String formattedDate = sdf.format(counselInfo.getCounselDate());
        String time = formattedDate + " " + model.getCounselTime();
        String place = model.getCounselPlace();
        String content;
        if (isCancel) {
            content = xm + "你好！你已成功取消预约" + time + "就业指导咨询！";
        } else {
            content = xm + "你好！你已成功预约就业指导咨询。咨询当天请至少提前5分钟到咨询地点报到。\n" +
                    "咨询时间为：" + time + "\n" +
                    "咨询地点为：" + place + "\n" +
                    "温馨提示：2次未履约将被拉黑一个月，请准时参加指导！";
        }
        counselInformRecordService.send(xh, content);
    }

    @Override
    public PageResult<CounselRecordVo> listPage(PageParam<CounselRecord> page) {
        //筛选本学院的预约记录
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        String collegeCode = curUser.getCollegeCode();

        // 1. 查询符合学院代码的 CounselInfo ID 列表
        List<Integer> counselInfoIds = counselInfoMapper.selectList(new QueryWrapper<CounselInfo>().select("id").eq("college_code", collegeCode)).stream().map(CounselInfo::getId).collect(Collectors.toList());
        // 2. 构建 CounselRecord 查询条件
        QueryWrapper<CounselRecord> wrapper = new QueryWrapper<>();
        // 3. 添加 ID 过滤条件（处理空列表情况）
        if (counselInfoIds != null && !counselInfoIds.isEmpty()) {
            wrapper.in("counsel_info_id", counselInfoIds);
        }

        wrapper.ge(page.getPageData().get("beginDate") != null, "counsel_date", page.getPageData().get("beginDate"));
        wrapper.lt(page.getPageData().get("endDate") != null, "counsel_date", page.getPageData().get("endDate"));
        wrapper.eq(page.getPageData().get("counselType") != null, "counsel_type", page.getPageData().get("counselType"));
        wrapper.eq(page.getPageData().get("teacherName") != null, "teacher_name", page.getPageData().get("teacherName"));
        wrapper.eq(page.getPageData().get("counselPlace") != null, "counsel_place", page.getPageData().get("counselPlace"));
        wrapper.eq(page.getPageData().get("counselDate") != null, "counsel_date", page.getPageData().get("counselDate"));
        wrapper.eq(page.getPageData().get("counselTime") != null, "counsel_time", page.getPageData().get("counselTime"));

        Object statusValue = page.getPageData().get("status");
        if (statusValue != null) {
            if (statusValue instanceof Integer) {
                wrapper.eq("status", statusValue);
            } else if (statusValue instanceof String) {
                List<Integer> statusList = parseStatusList((String) statusValue);
                wrapper.in("status", statusList);
            } else {
                throw new IllegalArgumentException("status 必须是数字或逗号分隔的数字字符串");
            }
        }
        wrapper.orderByAsc("update_time");

        return new PageResult<>(models2vos(this.page(page, wrapper).getRecords()), page.getTotal());
    }

    private List<Integer> parseStatusList(String statusStr) {
        try {
            return Arrays.stream(statusStr.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("status 字段包含无效的数字格式: " + statusStr, e);
        }
    }

    public List<CounselRecordVo> models2vos(List<CounselRecord> models) {
        List<CounselRecordVo> vos = new ArrayList<>();
        Set<Integer> userIds = new HashSet<>();
        for (CounselRecord model : models) {
            CounselRecordVo vo = new CounselRecordVo();
            BeanUtils.copyProperties(model, vo);
            vos.add(vo);
            if (model.getUserId() != null) {
                userIds.add(model.getUserId());
            }
        }

        if (!userIds.isEmpty()) {
            Map<Integer, Student> studentMap = studentMapper.selectList(
                            new QueryWrapper<Student>().in("user_id", userIds)
                    ).stream()
                    .collect(Collectors.toMap(Student::getUserId, Function.identity()));

            vos.forEach(vo -> {
                Student student = studentMap.get(vo.getUserId());
                if (student != null) {
                    vo.setXm(student.getXm());
                    vo.setXh(student.getXh());
                } else {
                    throw new ParameterException("学生信息异常");
                }
            });
        }
        return vos;
    }

    @Override
    public JsonResult read(Integer id) {
        if (id == null) {
          throw new ParameterException("参数对象为空");
     }
        CounselRecord model = baseMapper.selectById(id);
        if (model == null) {
            throw new BusinessException("记录不存在");
        }
        CounselRecordVo vo = new CounselRecordVo();
        BeanUtils.copyProperties(model, vo);
        Student student = studentMapper.selectOne(new QueryWrapper<Student>().eq("user_id", model.getUserId()));
        if (student == null) {
            throw new ParameterException("学生信息异常");
        }
        BeanUtils.copyProperties(student, vo, "id");

        vo.setXb(dictService.cacheLabel(DictConstants.TYPE_XB, student.getXb()));
        vo.setXl(dictService.cacheLabel(DictConstants.TYPE_XL, student.getXl()));

        College college = collegeMapper.selectOne(new QueryWrapper<College>().eq("code", student.getCollegeCode()));
        vo.setCollegeName(college.getName());
        Major major = majorService.getOne(new QueryWrapper<Major>().eq("code", student.getMajorCode()), false);
        vo.setMajorName(major.getName());

        return JsonResult.ok().setData(vo);
    }


    @Override
    public JsonResult delete(Integer[] ids) {
        if (ids == null) {
            throw new ParameterException("参数对象为空");
        }

        if (ids != null || ids.length > 0) {
            baseMapper.deleteBatchIds(Arrays.asList(ids));
        }
        return JsonResult.ok("删除成功");
    }

    //    审核
    @Override
    public JsonResult audit(RecommendationAuditParam param) {
        if (param == null) {
            throw new ParameterException("参数对象为空");
        }

        if (param.getId() == null) {
            throw new ParameterException("参数对象id为空");
        }

        CounselRecord model = baseMapper.selectById(param.getId());
        if (!model.getStatus().equals(CareerCounselConstants.COUNSEL_STATUS_SUBMIT)) {
            throw new ParameterException("当前数据状态不满足审核条件");
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        model.setReviewUser(curUser.getUserId());
        model.setStatus(param.getStatus());
        model.setReviewComment(param.getComment());
        model.setReviewTime(new Date());
        baseMapper.updateById(model);

        return read(model.getId());
    }

    //    签到
    @Override
    public JsonResult sign(CounselRecord counselRecord) {
        if (counselRecord == null || counselRecord.getId() == null) {
            throw new ParameterException("参数不合法");
        }

        if (counselRecord.getId() == null) {
            throw new ParameterException("参数对象id为空");
        }

        CounselRecord model = baseMapper.selectById(counselRecord.getId());
        if (model == null) {
            throw new ParameterException("未找到咨询记录");
        }

        if (!model.getStatus().equals(CareerCounselConstants.COUNSEL_STATUS_PASS)) {
            throw new ParameterException("当前数据状态不满足签到条件");
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();

        Date currentDate = new Date(); // 当前时间
        CounselInfo counselInfo = counselInfoMapper.selectById(model.getCounselInfoId());
        Date counselDate = counselInfo.getCounselDate(); // 假设返回的是 java.util.Date
        // 计算截止时间（counselDate + 1天）
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(counselDate);
        calendar.add(Calendar.DAY_OF_MONTH, 1); // 加1天
        Date deadline = calendar.getTime();
        if (currentDate.after(deadline)) {
            model.setStatus(CareerCounselConstants.COUNSEL_STATUS_NO_SIGN);
            baseMapper.updateById(model);
            return JsonResult.error("已超过签到截止时间，自动标记为未签到");
        }

        model.setStatus(CareerCounselConstants.COUNSEL_STATUS_SIGN);
        model.setSignTime(new Date());
        model.setSignUser(curUser.getUserId());
        baseMapper.updateById(model);

        return JsonResult.ok("签到成功");
    }

    //    完成咨询
    @Override
    public JsonResult finish(CounselRecord counselRecord) {
        if (counselRecord == null) {
            throw new ParameterException("参数对象为空");
        }

        if (counselRecord.getId() == null) {
            throw new ParameterException("参数对象id为空");
        }

        CounselRecord model = baseMapper.selectById(counselRecord.getId());
        if (model == null) {
            throw new ParameterException("未找到咨询记录");
        }

        if (!model.getStatus().equals(CareerCounselConstants.COUNSEL_STATUS_SIGN)) {
            throw new ParameterException("当前状态不允许完成操作，只有已签到的咨询才能标记为完成");
        }

        Student student = studentMapper.selectOne(new QueryWrapper<Student>().eq("user_id", model.getUserId()));
        if (student == null) {
            throw new ParameterException("未找到学生信息，无法发送推送通知");
        }
        String content = String.format(
                "【咨询通知】亲爱的同学，您的咨询已完成，请填写您的反馈意见：http://127.0.0.1/home/counsel?id=%d",
                counselRecord.getId()
        );
        String[] xh = new String[]{student.getXh()};
        counselInformRecordService.send(xh, content);

        model.setStatus(CareerCounselConstants.COUNSEL_STATUS_FINISH);
        model.setFinishTime(new Date());
        baseMapper.updateById(model);
        return JsonResult.ok("咨询状态已成功标记为完成，并已发送推送通知");
    }

}