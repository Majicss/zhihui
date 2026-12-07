package com.egao.common.module.recommendation.service.impl;


import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.component.minio.config.MinioBucket;
import com.egao.common.core.exception.BusinessException;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.manage.CommonRefService;
import com.egao.common.module.recommendation.constants.RecommendationConstants;
import com.egao.common.module.recommendation.entity.DirectionalApplicationForm;
import com.egao.common.module.recommendation.entity.FreelanceRegistrationForm;
import com.egao.common.module.recommendation.entity.GraduateEmploymentCertification;
import com.egao.common.module.recommendation.entity.vo.*;
import com.egao.common.module.recommendation.mapper.FreelanceRegistrationFormMapper;
import com.egao.common.module.recommendation.service.IFreelanceRegistrationFormService;
import com.egao.common.module.student.entity.Student;
import com.egao.common.module.student.mapper.StudentMapper;
import com.egao.common.module.system.constants.DictConstants;
import com.egao.common.module.system.constants.UserConstants;
import com.egao.common.module.system.entity.College;
import com.egao.common.module.system.entity.Major;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.system.mapper.CollegeMapper;
import com.egao.common.module.system.mapper.MajorMapper;
import com.egao.common.module.system.mapper.UserMapper;
import com.egao.common.module.system.service.DictService;
import com.itextpdf.io.font.PdfEncodings;
import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.element.*;
import com.itextpdf.layout.properties.*;
import com.itextpdf.text.Utilities;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.math.BigDecimal;
import java.net.URL;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static cn.hutool.core.date.DateUtil.formatDate;
import static com.egao.common.module.recommendation.constants.RecommendationConstants.RECOMMENDATION_STATUS_PASS;
import static com.microsoft.schemas.vml.STExt.Enum.table;
import static io.netty.util.internal.MacAddressUtil.formatAddress;
import static org.apache.poi.ss.util.CellUtil.createCell;


/**
 *  服务实现类
 *
 * @author cj
 */
@Service
public class FreelanceRegistrationFormServiceImpl extends ServiceImpl<FreelanceRegistrationFormMapper, FreelanceRegistrationForm> implements IFreelanceRegistrationFormService {

    private StudentMapper studentMapper;
    private UserMapper userMapper;
    private CommonRefService refService;
    private CollegeMapper collegeMapper;
    private MajorMapper majorMapper;
    private DictService dictService;

    @Value("${minio.recmdDir}")
    private String recmdDir;
    @Value("${minio.endpoint}")
    private String endpoint;
    @Value("${pdf.font}")
    private String pdfFont;
    @Value("${pdf.picture}")
    private String pdfPicture;

    @Autowired
    public FreelanceRegistrationFormServiceImpl(StudentMapper studentMapper, UserMapper userMapper, CommonRefService refService, CollegeMapper collegeMapper, MajorMapper majorMapper ,DictService dictService) {
        this.studentMapper = studentMapper;
        this.userMapper = userMapper;
        this.refService = refService;
        this.collegeMapper = collegeMapper;
        this.majorMapper = majorMapper;
        this.dictService = dictService;
    }

    @Override
    public PageResult<RecommendationListVo> list(PageParam<FreelanceRegistrationForm> page) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        QueryWrapper<FreelanceRegistrationForm> wrapper = new QueryWrapper<>();
        wrapper.ge(page.getPageData().get("beginDate") != null, "update_time", page.getPageData().get("beginDate"));
        wrapper.lt(page.getPageData().get("endDate") != null, "update_time", page.getPageData().get("endDate"));
        wrapper.eq(page.getPageData().get("status") != null, "status", page.getPageData().get("status"));

        if(curUser.getUserType().equals(UserConstants.USER_TYPE_STUDENT)) {
            wrapper.eq("user_id", curUser.getUserId());
            return new PageResult<>(models2vos(this.page(page, wrapper).getRecords()), page.getTotal());
        }
        //教师逻辑，仅查询本院学生
        User teacher = userMapper.selectById(curUser.getUserId());
        wrapper.eq(curUser.getDegreeScope() != null && !UserConstants.DEGREE_SCOPE_ALL.equals(curUser.getDegreeScope()),
                "degree", curUser.getDegreeScope());
        wrapper.eq("college_code", teacher.getCollegeCode());
        wrapper.ne("status", RecommendationConstants.RECOMMENDATION_STATUS_INIT);
        //处理筛选条件
        if (page.getPageData().get("con") != null && StrUtil.isNotBlank((String) page.getPageData().get("con"))) {
            wrapper.and(w -> w.like("xh", page.getPageData().get("con")).or().like("xm", page.getPageData().get("con")));
        }
        wrapper.orderByDesc("update_time");
        return new PageResult<>(models2vos(this.page(page, wrapper).getRecords()), page.getTotal());
    }

    public List<RecommendationListVo> models2vos(List<FreelanceRegistrationForm> models) {
        LinkedList<RecommendationListVo> vos = new LinkedList<>();
        List<String> codes = new LinkedList<>();
        models.forEach(model -> {
            RecommendationListVo vo = new RecommendationListVo();
            BeanUtils.copyProperties(model, vo);
            if (StrUtil.isNotBlank(model.getCollegeCode()) && !codes.contains(model.getCollegeCode())) {
                codes.add(model.getCollegeCode());
            }
            vos.add(vo);
        });
        Map<String, College> map = refService.refCollege(codes);
        vos.forEach(vo -> {
            if (map.get(vo.getCollegeCode()) != null) {
                vo.setCollegeName(map.get(vo.getCollegeCode()).getName());
            }
        });
        return vos;
    }

    @Override
    public JsonResult read(Integer id) {
        if (id == null) {
            throw new ParameterException("参数对象为空");
        }

        FreelanceRegistrationForm model = baseMapper.selectById(id);
        if (model == null) {
            throw new BusinessException("记录不存在");
        }
        FreelanceRegistrationFormVO vo = new FreelanceRegistrationFormVO();
        BeanUtils.copyProperties(model, vo);
        Student student = studentMapper.selectOne(new QueryWrapper<Student>().eq("user_id", model.getUserId()));
        if (student == null) {
            throw new ParameterException("学生信息异常");
        }
        vo.setXm(student.getXm());
        vo.setXb(dictService.cacheLabel(DictConstants.TYPE_XB, student.getXb()));
        vo.setMobile(student.getMobile());
        vo.setEmail(student.getEmail());
        College college = collegeMapper.selectOne(new QueryWrapper<College>().eq("code", student.getCollegeCode()));
        vo.setCollegeName(college.getName());
        List<String> codes = new LinkedList<>();
        if(!codes.contains(student.getMajorCode())){
            codes.add(student.getMajorCode());
        }
        Map<String, Major> map = refService.refMajor(codes);
        Major major = map.get(student.getMajorCode());
        vo.setMajorName(major.getName());
        vo.setXl(dictService.cacheLabel(DictConstants.TYPE_XL, student.getXl()));
        vo.setCsrq(student.getCsrq());
        vo.setMz(dictService.cacheLabel(DictConstants.TYPE_MZ, student.getMz()));
        vo.setZzmm(dictService.cacheLabel(DictConstants.TYPE_ZZMM, student.getZzmm()));
        vo.setSyszd(dictService.cacheLabel(DictConstants.TYPE_SYSZD, student.getSyszd()));
        if (model.getReviewUser() != null) {
            vo.setReviewName(getReviewName(model.getReviewUser()));
        }
        return JsonResult.ok().setData(vo);
    }

    @Override
    public JsonResult read() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        QueryWrapper<FreelanceRegistrationForm> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", curUser.getUserId());
        FreelanceRegistrationForm model = baseMapper.selectOne(wrapper);
        if (model == null) {
            FreelanceRegistrationFormVO vo = new  FreelanceRegistrationFormVO();
            Student student = studentMapper.selectOne(new QueryWrapper<Student>().eq("user_id", curUser.getUserId()));
            vo.setXm(student.getXm());
            vo.setXh(student.getXh());
            vo.setDegree(student.getDegree());
            vo.setXb(dictService.cacheLabel(DictConstants.TYPE_XB, student.getXb()));
            vo.setCsrq(student.getCsrq());
            vo.setMz(dictService.cacheLabel(DictConstants.TYPE_MZ, student.getMz()));
            vo.setZzmm(dictService.cacheLabel(DictConstants.TYPE_ZZMM, student.getZzmm()));
            vo.setSyszd(dictService.cacheLabel(DictConstants.TYPE_SYSZD, student.getSyszd()));
            vo.setMobile(student.getMobile());
            vo.setEmail(student.getEmail());
            College college = collegeMapper.selectOne(new QueryWrapper<College>().eq("code", student.getCollegeCode()));
            vo.setCollegeName(college.getName());
            List<String> codes = new LinkedList<>();
            if(!codes.contains(student.getMajorCode())){
                codes.add(student.getMajorCode());
            }
            Map<String, Major> map = refService.refMajor(codes);
            Major major = map.get(student.getMajorCode());
            vo.setMajorName(major.getName());
            vo.setXl(dictService.cacheLabel(DictConstants.TYPE_XL, student.getXl()));
            return JsonResult.ok().setData(vo);
        }
        return read(model.getId());
    }

    @Override
    @Transactional
    public JsonResult add(FreelanceRegistrationForm model) {
        if (model == null) {
            throw new ParameterException("参数对象为空");
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        QueryWrapper<FreelanceRegistrationForm> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", curUser.getUserId());
        FreelanceRegistrationForm tmp = baseMapper.selectOne(wrapper);
        model.setUserId(curUser.getUserId());
        Student student = studentMapper.selectOne(new QueryWrapper<Student>().eq("user_id", curUser.getUserId()));
        model.setXh(student.getXh());
        model.setCollegeCode(student.getCollegeCode());
        model.setXm(student.getXm());
        model.setDegree(student.getDegree());
        model.setUpdateTime(new Date());
        if(tmp == null){
            model.setStatus(RecommendationConstants.RECOMMENDATION_STATUS_INIT);
            model.setCreateTime(model.getUpdateTime());
            baseMapper.insert(model);
        }else {
            if(tmp.getStatus().equals(RecommendationConstants.RECOMMENDATION_STATUS_INIT)
                    || tmp.getStatus().equals(RecommendationConstants.RECOMMENDATION_STATUS_REJECT)){
                model.setId(tmp.getId());
                model.setCreateTime(tmp.getCreateTime());
                baseMapper.updateById(model);
            }else {
                return JsonResult.error("已有数据进入审核流程，请勿重复添加");
            }
        }
        return read(model.getId());
    }

    //    暂存
    @Override
    public JsonResult update(FreelanceRegistrationForm model) {
        if (model == null) {
            throw new ParameterException("参数对象为空");
        }

        if (model.getId() == null) {
            throw new ParameterException("参数对象id为空");
        }
        FreelanceRegistrationForm tmp = baseMapper.selectById(model.getId());
        if (tmp.getStatus().equals(RecommendationConstants.RECOMMENDATION_STATUS_INIT)
                || tmp.getStatus().equals(RecommendationConstants.RECOMMENDATION_STATUS_REJECT)) {
            model.setUpdateTime(new Date());
            baseMapper.updateById(model);
            return read(model.getId());
        }
        return JsonResult.error("当前审核状态不能修改");
    }

    //    提交
    @Override
    public JsonResult submit(Integer id) {
        if (id == null) {
            throw new ParameterException("参数对象id为空");
        }

        FreelanceRegistrationForm model = baseMapper.selectById(id);
        if (model.getStatus().equals(RecommendationConstants.RECOMMENDATION_STATUS_INIT)
                || model.getStatus().equals(RecommendationConstants.RECOMMENDATION_STATUS_REJECT)) {
            model.setStatus(RecommendationConstants.RECOMMENDATION_STATUS_SUBMIT);
            model.setUpdateTime(new Date());
            baseMapper.updateById(model);
            return read(model.getId());
        }
        return JsonResult.error("已提交,请勿重复提交");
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

        FreelanceRegistrationForm model = baseMapper.selectById(param.getId());
        if (RecommendationConstants.RECOMMENDATION_STATUS_INIT.equals(model.getStatus())) {
            throw new ParameterException("尚未提交，不满足审核条件");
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

    //    导出
    @Override
    public JsonResult export(Integer id, HttpServletResponse response) throws IOException {
        FreelanceRegistrationFormVO vo = (FreelanceRegistrationFormVO) read(id).getData();
        String url = endpoint + "/" + MinioBucket.MINIO_RECMD + "/" + RecommendationConstants.FREE_Regis_Form + "/" + vo.getUserId() + ".pdf";
        String path = recmdDir + File.separator + RecommendationConstants.FREE_Regis_Form + File.separator + vo.getUserId() + ".pdf";
        if (!vo.getStatus().equals(RecommendationConstants.RECOMMENDATION_STATUS_PASS)) {
            return JsonResult.error("未通过审核，无法导出");
        }
        if (vo.getGenFlag().equals(RecommendationConstants.GEN_FLAG_NO)) {
            try {

                PdfWriter writer = new PdfWriter(new FileOutputStream(path));
                PdfDocument pdf = new PdfDocument(writer);
                Document document = new Document(pdf);
                addTableDocument(document, vo);
                document.close();
                writer.close();
                UpdateWrapper<FreelanceRegistrationForm> wrapper = new UpdateWrapper<>();
                wrapper.eq("id", vo.getId()).set("gen_flag", RecommendationConstants.GEN_FLAG_YES)
                        .set("rpt_url", url);
                baseMapper.update(null, wrapper);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition",
                "attachment; filename=" + RecommendationConstants.FREE_Regis_Form + ".pdf");
        File file = new File(path);
        byte[] fileBytes = Files.readAllBytes(file.toPath());
        try (OutputStream os = response.getOutputStream()) {
            os.write(fileBytes);
        }
        return JsonResult.ok(url);
    }

    private String getReviewName(Integer userId) {
        if (userId == null) {
            return null;
        }
        User user = userMapper.selectOne(new QueryWrapper<User>()
                        .select("name")
                        .eq("user_id", userId)
        );
        return user != null ? user.getName() : null;
    }

    private void addTableDocument(Document document, FreelanceRegistrationFormVO vo) {
        try {
            String fontUrl = pdfFont + "simsun.ttc,1";
            PdfFont font = PdfFontFactory.createFont(
                    fontUrl,
                    PdfEncodings.IDENTITY_H,                 // 编码
                    PdfFontFactory.EmbeddingStrategy.FORCE_EMBEDDED  // 嵌入策略
            );

            Paragraph title = new Paragraph("普通高校毕业生自由职业登记表")
                    .setFont(font).setFontSize(25).setBold().setTextAlignment(TextAlignment.CENTER);
            document.add(title);

            // 学校名称 + 学号
            Paragraph schoolParagraph = new Paragraph()
                    .setFont(font)
                    .setFontSize(15)
                    .setTextAlignment(TextAlignment.CENTER)
                    .add(new Text("学校名称：职慧").setBold())
                    .add(new Text("            ")) // 添加制表符间隔
                    .add(new Text("学号：" + vo.getXh()).setBold());
            // 添加到文档（在表格之前）
            document.add(schoolParagraph);

            Table mainTable = new Table(new float[]{2, 2, 3, 3, 2})
                    .setFont(font)
                    .setFontSize(13)
                    .setWidth(UnitValue.createPercentValue(100));

           // 第一部分：毕业生填写
            addGraduateSection(mainTable, vo, font);

           // 第二部分：学校审核
            addSchoolReviewSection(mainTable, vo, font);

            document.add(mainTable);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

//     辅助方法：添加姓名和性别行（带复选框）
    private Paragraph addGenderRow(String genderCode, PdfFont font) {
        return new Paragraph()
                .add("男".equals(genderCode) ? "√男" : "□男")
                .add("  ")
                .add("女".equals(genderCode) ? "√女" : "□女")
                .setFont(font);
    }

    private Paragraph addDegreeRow(String degreeCode, PdfFont font) {
        return new Paragraph()
                .add("专科（高职）".equals(degreeCode) ? "√专科（高职）" : "□专科（高职）")
                .add("  ")
                .add("本科".equals(degreeCode) ? "√本科" : "□本科")
                .add("  ")
                .add("硕士".equals(degreeCode) ? "√硕士" : "□硕士")
                .add("  ")
                .add("博士".equals(degreeCode) ? "√博士" : "□博士")
                .add("  ")
                .setFont(font);
    }

    // 辅助方法：创建工作地点行（省市区三级）
    private void addWorkLocationRow(Table table, FreelanceRegistrationFormVO vo, PdfFont font) {
        String province = vo.getWorkProvince() != null ? vo.getWorkProvince() : "　";
        String city = vo.getWorkCity() != null ? vo.getWorkCity() : "　";
        String county = vo.getWorkCounty() != null ? vo.getWorkCounty() : "　";

        Paragraph location = new Paragraph()
                .add(new Text(" " + province + " 省").setFont(font))
                .add(new Text(" " + city + " 市（州）").setFont(font))
                .add(new Text(" " + county + " 区（县）").setFont(font))
                .setTextAlignment(TextAlignment.CENTER);

        table.addCell(new Cell(1, 3).add(location));
    }

    // 日期格式化方法（必须）
    private String formatDate(Date date) {
        if (date == null) return "   年   月   日";
        return new SimpleDateFormat("yyyy年MM月dd日").format(date);
    }

    // 辅助方法：创建标准单元格
    private Cell createCell(String text, PdfFont font, boolean isLabel) {
        return new Cell()
                .add(new Paragraph(text != null ? text : ""))
                .setFont(font)
                .setPadding(5)
                .setVerticalAlignment(VerticalAlignment.MIDDLE);
    }

    private void addGraduateSection(Table table, FreelanceRegistrationFormVO vo, PdfFont font) {
        // 左侧标签（跨多行）
        table.addCell(new Cell(8, 1) // 跨7行
                .add(new Paragraph("毕\n业\n生\n填\n写").setFontSize(20).setBold())
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setTextAlignment(TextAlignment.CENTER));

        // 姓名+性别行
        table.addCell(createCell("姓名", font, true)).setTextAlignment(TextAlignment.CENTER);
        table.addCell(createCell(vo.getXm(), font, false));
        table.addCell(createCell("性别", font, true));
        table.addCell(addGenderRow(vo.getXb(), font));

        // 学院+专业行
        table.addCell(createCell("学院", font, true));
        table.addCell(createCell(vo.getCollegeName(), font, false));
        table.addCell(createCell("专业", font, true));
        table.addCell(createCell(vo.getMajorName(), font, false));

        // 学历行（带复选框）
        table.addCell(createCell("学历", font, true));
        table.addCell(new Cell(1, 3).add(addDegreeRow(vo.getXl(), font)));

        //  联系方式+E-mail
        table.addCell(createCell("联系方式", font, true));
        table.addCell(createCell(vo.getMobile(), font, false));
        table.addCell(createCell("E-mail", font, true));
        table.addCell(createCell(vo.getEmail(), font, false));

        // 工作内容行
        table.addCell(createCell("工作内容（或行业）", font, true));
        table.addCell(new Cell(1, 3).add(createCell(vo.getIndustry(), font, false)));

        // 工作收入行
        table.addCell(createCell("工作收入", font, true));
        table.addCell(new Cell(1, 3)
                .add(new Paragraph(vo.getSalary() + "元/月    （需达到当地最低工资标准）")));

        // 工作地点行
        table.addCell(createCell("工作地点", font, true));
        addWorkLocationRow(table, vo, font);

        // 本人声明行
        table.addCell(createCell("本人声明", font, true));
        table.addCell(new Cell(1, 3)
                .add(new Paragraph()
                        .add("                                       \n")
                        .add("本人承诺，以上填写信息真实有效。\n").setTextAlignment(TextAlignment.CENTER) // 换行
                        .add("                                       \n")
                        .add("本人签名：") // 左对齐
                        .add("                          ") // 用空格填充
                        .add("    年    月    日")) // 右对齐
                .setPadding(5));

    }

    private void addSchoolReviewSection(Table table, FreelanceRegistrationFormVO vo, PdfFont font) {
        // 左侧标签（跨3行）
        table.addCell(new Cell(8, 1)
                .add(new Paragraph("学\n校\n审\n核").setFontSize(20).setBold())
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setTextAlignment(TextAlignment.CENTER));

        // 院系审核行
        table.addCell(new Cell(1, 4)
                .add(new Paragraph()
                        .add("                                       \n")
                        .add("                                       \n")
                        .add("院（系）审核：" + vo.getReviewComment()).setTextAlignment(TextAlignment.LEFT)
                        .add("                                       \n")
                        .add("                                       \n")
                        .add("                                       \n")
                        .add("院（系）就业部门负责人：" + vo.getReviewName()) // 左对齐
                        .add("                          ") // 用空格填充
                        .add("签  章 \n") // 右对齐
                        .add(new Tab())
                        .addTabStops(new TabStop(425, TabAlignment.RIGHT))
                        .add(formatDate(vo.getReviewTime()))
                        .setPadding(5)));


        // 学校审核行
        // 创建单元格（先不直接添加到table）
        Cell reviewCell = new Cell(1, 4)
                .add(new Paragraph()
                        .add("                                       \n")
                        .add("                                       \n")
                        .add("学校毕业生就业部门审核：" + vo.getReviewComment()).setTextAlignment(TextAlignment.LEFT)
                        .add("                                       \n")
                        .add("                                       \n")
                        .add("                                       \n")
                        .add(new Paragraph()
                                .add("校级就业部门负责人：温习")
                                .add("                               ")
                                .add("签  章  \n")
                                .add(new Tab())
                                .addTabStops(new TabStop(425, TabAlignment.RIGHT))
                                .add(formatDate(vo.getReviewTime()))
                        )
                )
                .setPadding(5);

        // 只有审核通过时添加签章
        if (vo.getStatus() == RECOMMENDATION_STATUS_PASS) {
            addSeal(reviewCell); // 调用签章方法
        }

        // 最后将单元格添加到表格
        table.addCell(reviewCell);
    }


    private void addSeal(Cell cell) {
        try{
            ImageData sealData = ImageDataFactory.create(pdfPicture + "careerGuidanceSeal.jpg");
            Image sealImage = new Image(sealData);

            BackgroundPosition backgroundPosition = new BackgroundPosition()
                    .setPositionX(BackgroundPosition.PositionX.RIGHT)
                    .setXShift(UnitValue.createPointValue(40))
                    .setPositionY(BackgroundPosition.PositionY.BOTTOM);
            BackgroundRepeat.BackgroundRepeatValue backgroundRepeatValue = BackgroundRepeat.BackgroundRepeatValue.NO_REPEAT;
            BackgroundRepeat backgroundRepeat = new BackgroundRepeat(backgroundRepeatValue, backgroundRepeatValue);
            BackgroundSize backgroundSize = new BackgroundSize();
            backgroundSize.setBackgroundSizeToValues(
                    UnitValue.createPointValue(Utilities.millimetersToPoints(35)),
                    UnitValue.createPointValue(Utilities.millimetersToPoints(35))
            );
            // 创建 BackgroundImage（关键修正）
            BackgroundImage backgroundImage = new BackgroundImage.Builder()
                    .setImage(sealImage.getXObject())  // 传递 Image 对象
                    .setBackgroundPosition(backgroundPosition)  // 图片居中
                    .setBackgroundRepeat(backgroundRepeat)  // 不重复平铺
                    .setBackgroundSize(backgroundSize)
                    .build();
            cell.setBackgroundImage(backgroundImage);
        } catch (IOException e) { e.printStackTrace(); }
    }

}