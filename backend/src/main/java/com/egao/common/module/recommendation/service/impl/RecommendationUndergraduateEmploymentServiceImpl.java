package com.egao.common.module.recommendation.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.component.minio.config.MinioBucket;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.manage.CommonRefService;
import com.egao.common.module.recommendation.constants.RecommendationConstants;
import com.egao.common.module.recommendation.entity.GraduateEmploymentCertification;
import com.egao.common.module.recommendation.entity.RecommendationUndergraduateEmployment;
import com.egao.common.module.recommendation.entity.vo.GraduateEmploymentCertificationVo;
import com.egao.common.module.recommendation.entity.vo.RecommendationAuditParam;
import com.egao.common.module.recommendation.entity.vo.RecommendationListVo;
import com.egao.common.module.recommendation.entity.vo.RecommendationUndergraduateEmploymentVo;
import com.egao.common.module.recommendation.mapper.RecommendationUndergraduateEmploymentMapper;
import com.egao.common.module.recommendation.service.IRecommendationUndergraduateEmploymentService;
import com.egao.common.module.student.entity.Student;
import com.egao.common.module.student.entity.StudentInfo;
import com.egao.common.module.student.mapper.StudentInfoMapper;
import com.egao.common.module.student.mapper.StudentMapper;
import com.egao.common.module.student.service.StudentInfoService;
import com.egao.common.module.student.service.StudentService;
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
import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.*;
import com.itextpdf.text.Utilities;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URL;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;


/**
 *  服务实现类
 *
 * @author ly
 */
@Service
public class RecommendationUndergraduateEmploymentServiceImpl extends ServiceImpl<RecommendationUndergraduateEmploymentMapper, RecommendationUndergraduateEmployment> implements IRecommendationUndergraduateEmploymentService {

    @Value("${minio.recmdDir}")
    private String recmdDir;
    @Value("${minio.endpoint}")
    private String endpoint;
    @Value("${pdf.font}")
    private String pdfFont;
    @Value("${pdf.picture}")
    private String pdfPicture;

    private UserMapper userMapper;
    private StudentMapper studentMapper;
    private StudentInfoMapper studentInfoMapper;
    private CollegeMapper collegeMapper;
    private MajorMapper majorMapper;
    private CommonRefService refService;
    private StudentService studentService;
    private StudentInfoService studentInfoService;
    private DictService dictService;

    @Autowired
    public RecommendationUndergraduateEmploymentServiceImpl(UserMapper userMapper, StudentMapper studentMapper, StudentInfoMapper studentInfoMapper, CollegeMapper collegeMapper, MajorMapper majorMapper, CommonRefService refService, StudentService studentService, StudentInfoService studentInfoService, DictService dictService) {
        this.userMapper = userMapper;
        this.studentMapper = studentMapper;
        this.studentInfoMapper = studentInfoMapper;
        this.collegeMapper = collegeMapper;
        this.majorMapper = majorMapper;
        this.refService = refService;
        this.studentService = studentService;
        this.studentInfoService = studentInfoService;
        this.dictService = dictService;
    }

    @Override
    public PageResult<RecommendationListVo> list(PageParam<RecommendationUndergraduateEmployment> page) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        Integer userId = curUser.getUserId();

        QueryWrapper<RecommendationUndergraduateEmployment> wrapper = new QueryWrapper<>();
        wrapper.ge(page.getPageData().get("beginDate") != null, "update_time", page.getPageData().get("beginDate"));
        wrapper.lt(page.getPageData().get("endDate") != null, "update_time", page.getPageData().get("endDate"));
        wrapper.eq(page.getPageData().get("status") != null, "status", page.getPageData().get("status"));

        // 学生只能查看自己的记录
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

    public List<RecommendationListVo> models2vos(List<RecommendationUndergraduateEmployment> models) {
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
            throw new ParameterException("参数对象id为空");
        }

        RecommendationUndergraduateEmployment model = baseMapper.selectById(id);
        if(model == null){
            throw new ParameterException("该推荐表已删除！");
        }

        Integer userId = model.getUserId();
        Student student = studentService.getByUserId(userId);
        if (student == null) {
            throw new ParameterException("学生信息异常");
        }
        StudentInfo studentInfo = studentInfoService.getByStudentId(student.getId());

        RecommendationUndergraduateEmploymentVo vo = new RecommendationUndergraduateEmploymentVo();
        BeanUtils.copyProperties(student, vo);
        if (studentInfo != null) {
            BeanUtils.copyProperties(studentInfo, vo);
        }
        BeanUtils.copyProperties(model, vo);

        College college = collegeMapper.selectOne(new QueryWrapper<College>().eq("code", student.getCollegeCode()));
        vo.setCollegeName(college.getName());

        List<String> codes = new LinkedList<>();
        if (!codes.contains(student.getMajorCode())){
            codes.add(student.getMajorCode());
        }
        Map<String, Major> map = refService.refMajor(codes);
        Major major = map.get(student.getMajorCode());
        vo.setMajorName(major.getName());

        vo.setXb(dictService.cacheLabel(RecommendationConstants.XB, student.getXb()));
        vo.setXw(dictService.cacheLabel(RecommendationConstants.XW, student.getXw()));
        vo.setXl(dictService.cacheLabel(RecommendationConstants.XL, student.getXl()));
        vo.setZzmm(dictService.cacheLabel(RecommendationConstants.ZZMM, student.getZzmm()));
        vo.setMz(dictService.cacheLabel(RecommendationConstants.MZ, student.getMz()));
        vo.setSyszd(dictService.cacheLabel(RecommendationConstants.SYSZD, student.getSyszd()));
        if (vo.getFxxw() != null) {
            vo.setFxxw(dictService.cacheLabel(RecommendationConstants.XW, student.getXw()));
        }
        return JsonResult.ok().setData(vo);
    }

    @Override
    public JsonResult read() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        QueryWrapper<RecommendationUndergraduateEmployment> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", curUser.getUserId());
        RecommendationUndergraduateEmployment model = baseMapper.selectOne(wrapper);

        if (model == null) {
            RecommendationUndergraduateEmploymentVo vo = new RecommendationUndergraduateEmploymentVo();

            Student student = studentMapper.selectOne(new QueryWrapper<Student>().eq("user_id", curUser.getUserId()));
            vo.setXm(student.getXm());
            vo.setXh(student.getXh());
            vo.setDegree(student.getDegree());
            vo.setXb(dictService.cacheLabel(RecommendationConstants.XB, student.getXb()));
            vo.setYearId(student.getYearId());
            College college = collegeMapper.selectOne(new QueryWrapper<College>().eq("code", student.getCollegeCode()));
            vo.setCollegeName(college.getName());

            List<String> codes = new LinkedList<>();
            if (!codes.contains(student.getMajorCode())){
                codes.add(student.getMajorCode());
            }
            Map<String, Major> map = refService.refMajor(codes);
            Major major = map.get(student.getMajorCode());
            vo.setMajorName(major.getName());

            vo.setXw(dictService.cacheLabel(RecommendationConstants.XW, student.getXw()));
            vo.setCsrq(student.getCsrq());
            vo.setZzmm(dictService.cacheLabel(RecommendationConstants.ZZMM, student.getZzmm()));
            vo.setMz(dictService.cacheLabel(RecommendationConstants.MZ, student.getMz()));
            vo.setSyszd(dictService.cacheLabel(RecommendationConstants.SYSZD, student.getSyszd()));

            StudentInfo studentInfo = studentInfoMapper.selectOne(new QueryWrapper<StudentInfo>().eq("user_id", curUser.getUserId()));
            vo.setFxzy(studentInfo.getFxzy());
            vo.setFxxw(dictService.cacheLabel(RecommendationConstants.FXXW, studentInfo.getFxxw()));
            return JsonResult.ok().setData(vo);
        }
        return read(model.getId());
    }

    @Override
    @Transactional
    public JsonResult add(RecommendationUndergraduateEmployment model) {
        if (model == null) {
            throw new ParameterException("参数对象为空");
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();

        QueryWrapper<RecommendationUndergraduateEmployment> wrapper = new QueryWrapper<>();
        wrapper.eq("user_id", curUser.getUserId());

        RecommendationUndergraduateEmployment tmp = baseMapper.selectOne(wrapper);
        model.setUserId(curUser.getUserId());

        Student student = studentMapper.selectOne(new QueryWrapper<Student>().eq("user_id", curUser.getUserId()));
        model.setXh(student.getXh());
        model.setCollegeCode(student.getCollegeCode());
        model.setXm(student.getXm());
        model.setDegree(student.getDegree());
        model.setUpdateTime(new Date());
        if (tmp == null) {
            model.setStatus(RecommendationConstants.RECOMMENDATION_STATUS_INIT);
            model.setCreateTime(model.getUpdateTime());
            baseMapper.insert(model);
        } else {
            if (tmp.getStatus().equals(RecommendationConstants.RECOMMENDATION_STATUS_INIT)
                    || tmp.getStatus().equals(RecommendationConstants.RECOMMENDATION_STATUS_REJECT)) {
                model.setId(tmp.getId());
                model.setCreateTime(tmp.getCreateTime());
                baseMapper.updateById(model);
            } else {
                return JsonResult.error("已有数据进入审核流程，请勿重复添加");
            }
        }
        return read(model.getId());
    }

    @Override
    public JsonResult submit(Integer id) {
        if (id == null) {
            throw new ParameterException("参数对象id为空");
        }
        RecommendationUndergraduateEmployment model = baseMapper.selectById(id);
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
    public JsonResult update(RecommendationUndergraduateEmployment model) {
        if (model == null) {
            throw new ParameterException("参数对象为空");
        }

        if (model.getId() == null) {
            throw new ParameterException("参数对象id为空");
        }
        RecommendationUndergraduateEmployment tmp = baseMapper.selectById(model.getId());
        if (tmp.getStatus().equals(RecommendationConstants.RECOMMENDATION_STATUS_INIT)
                || tmp.getStatus().equals(RecommendationConstants.RECOMMENDATION_STATUS_REJECT)) {
            model.setUpdateTime(new Date());
            baseMapper.updateById(model);
            return read(model.getId());
        }
        return JsonResult.error("当前审核状态不能修改");
    }

    @Override
    public JsonResult delete(Integer[] ids) {
        if (ids == null) {
            throw new ParameterException("参数对象为空");
        }
        if (ids.length > 0) {
            baseMapper.deleteBatchIds(Arrays.asList(ids));
        }
        return JsonResult.ok("删除成功");
    }

    @Override
    public JsonResult audit(RecommendationAuditParam param) {
        if (param == null) {
            throw new ParameterException("参数对象为空");
        }

        if (param.getId() == null) {
            throw new ParameterException("参数对象id为空");
        }

        RecommendationUndergraduateEmployment model = baseMapper.selectById(param.getId());
        if (RecommendationConstants.RECOMMENDATION_STATUS_INIT.equals(model.getStatus())) {
            throw new ParameterException("尚未提交，不满足审核条件");
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        model.setReviewUser(curUser.getUserId());
        model.setStatus(param.getStatus());
        model.setReviewComment(param.getComment());
        model.setCollegePhone(param.getCollegePhone());
        model.setReviewTime(new Date());
        model.setSchoolRecommendationTime(new Date());
        baseMapper.updateById(model);

        return read(model.getId());
    }

    @Override
    public JsonResult export(Integer id, HttpServletResponse response) throws IOException {
        RecommendationUndergraduateEmploymentVo vo = (RecommendationUndergraduateEmploymentVo) read(id).getData();
        String url = endpoint + "/" + MinioBucket.MINIO_RECMD + "/" + RecommendationConstants.REC_UNDER_EMPL + "/" + vo.getUserId() + ".pdf";
        String path = recmdDir + File.separator + RecommendationConstants.REC_UNDER_EMPL + File.separator + vo.getUserId() + ".pdf";
        if (!vo.getStatus().equals(RecommendationConstants.RECOMMENDATION_STATUS_PASS)) {
            return JsonResult.error("未通过审核，无法导出");
        }
        if (vo.getGenFlag().equals(RecommendationConstants.GEN_FLAG_NO)) {
            try {

                PdfWriter writer = new PdfWriter(new FileOutputStream(path));
                PdfDocument pdf = new PdfDocument(writer);
                Document document = new Document(pdf);
                addTableToDocument(document, vo);
                document.close();
                writer.close();
                UpdateWrapper<RecommendationUndergraduateEmployment> wrapper = new UpdateWrapper<>();
                wrapper.eq("id", vo.getId()).set("gen_flag", RecommendationConstants.GEN_FLAG_YES)
                        .set("rpt_url", url);
                baseMapper.update(null, wrapper);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition",
                "attachment; filename=" + RecommendationConstants.REC_UNDER_EMPL + ".pdf");
        File file = new File(path);
        byte[] fileBytes = Files.readAllBytes(file.toPath());
        try (OutputStream os = response.getOutputStream()) {
            os.write(fileBytes);
        }
        return JsonResult.ok(url);
    }

    private void addTableToDocument(Document document, RecommendationUndergraduateEmploymentVo vo) {

        try{
            String fontUrl = pdfFont + "simsun.ttc,1";
            PdfFont font = PdfFontFactory.createFont(
                    fontUrl,
                    PdfEncodings.IDENTITY_H,                 // 编码
                    PdfFontFactory.EmbeddingStrategy.FORCE_EMBEDDED  // 嵌入策略
            );

            Table table = new Table(8).setFont(font);
            table.setWidth(UnitValue.createPercentValue(100));
            table.setHeight(UnitValue.createPercentValue(100));
            table.setTextAlignment(TextAlignment.CENTER);

            //表头
            ImageData imageData = ImageDataFactory.create(pdfPicture + "schoolPhoto.png");
            Image schoolPhoto = new Image(imageData);
            Cell schoolPhotoCell = new Cell(1, 3).add(schoolPhoto.setAutoScale(true)).setBorder(Border.NO_BORDER).setMinHeight(40).setVerticalAlignment(VerticalAlignment.MIDDLE);
            Cell title = new Cell(1, 5).add(new Paragraph(vo.getYearId() + "届本科毕业生就业推荐表")).setFontSize(20).setBold().setBorder(Border.NO_BORDER).setMinHeight(40).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(schoolPhotoCell);
            table.addCell(title);
            // 第1行
            addCellTOTable(table, "学院", vo.getCollegeName(), font);
            addCellTOTable(table, "主修专业", vo.getMajorName(), font);
            addCellTOTable(table, "应授学位", vo.getXw(), font);

            Cell photoCell = new Cell(4, 2).setWidth(90);
            if (vo.getPhoto() != null) {
                ImageData photoData = ImageDataFactory.create(vo.getPhoto());
                Image photo = new Image(photoData);
                photo.scaleToFit(100, 120);
                photo.setTextAlignment(TextAlignment.CENTER);
                photoCell.add(photo).setVerticalAlignment(VerticalAlignment.MIDDLE).setTextAlignment(TextAlignment.CENTER);
            }
            table.addCell(photoCell);

            // 第2行
            addCellTOTable(table, "姓名", vo.getXm(), font);
            String fxzy = vo.getFxzy() != null? vo.getFxzy() : "无";
            addCellTOTable(table, "辅修专业", fxzy, font);
            String fxxw = vo.getFxxw() != null? vo.getFxzy() : "无";
            addCellTOTable(table, "应授学位", fxxw, font);
            // 第3行
            SimpleDateFormat formatSdf = new SimpleDateFormat("yyyyMM");
            addCellTOTable(table, "出生年月", formatSdf.format(vo.getCsrq()), font);
            addCellTOTable(table, "政治面貌", vo.getZzmm(), font);
            addCellTOTable(table, "民族", vo.getMz(), font);
            // 第4行
            Cell xbLabel = new Cell().add(new Paragraph("性别")).setBold().setVerticalAlignment(VerticalAlignment.MIDDLE);
            Cell xbValue = new Cell().add(new Paragraph(vo.getXb())).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(xbLabel);
            table.addCell(xbValue);
            Cell sydLabel = new Cell().add(new Paragraph("生源地")).setBold().setVerticalAlignment(VerticalAlignment.MIDDLE);
            Cell sydValue = new Cell(1, 3).add(new Paragraph(vo.getSyszd())).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(sydLabel);
            table.addCell(sydValue);
            // 第5行
            Cell hobbyLabel = new Cell().add(new Paragraph("爱好特长")).setBold().setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(hobbyLabel);
            String hobbySpecialty = vo.getHobbySpecialty();
            if (hobbySpecialty == null) {
                hobbySpecialty = "无";
            }
            Cell hobbyValue = new Cell(1, 7).add(new Paragraph(hobbySpecialty)).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(hobbyValue);
            // 第6行
            Cell phoneLabel = new Cell().add(new Paragraph("联系电话")).setBold().setVerticalAlignment(VerticalAlignment.MIDDLE);
            String phone = vo.getMobile();
            if (phone == null) {
                phone = "无";
            }
            Cell phoneValue = new Cell(1, 3).add(new Paragraph(phone)).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(phoneLabel);
            table.addCell(phoneValue);
            Cell emailLabel = new Cell().add(new Paragraph("电子信箱")).setBold().setVerticalAlignment(VerticalAlignment.MIDDLE);
            String email = vo.getEmail();
            if (email == null) {
                email = "无";
            }
            Cell emailValue = new Cell(1, 3).add(new Paragraph(email)).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(emailLabel);
            table.addCell(emailValue);
            //第7行
            Cell skillsLabel = new Cell().add(new Paragraph("个人技能")).setBold().setMinHeight(160).setVerticalAlignment(VerticalAlignment.MIDDLE);
            String skills = vo.getSkills();
            if (skills == null) {
                    skills = "无";
            }
            Cell skillsValue = new Cell(1, 7).add(new Paragraph(skills)).setMinHeight(160).setTextAlignment(TextAlignment.LEFT).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(skillsLabel);
            table.addCell(skillsValue);
            //第8行
            Cell socialPracticeAndPositionLabel = new Cell().add(new Paragraph("社会实践经历及任职情况")).setBold().setMinHeight(170).setVerticalAlignment(VerticalAlignment.MIDDLE);
            String socialPracticeAndPosition = vo.getSocialPracticeAndPosition();
            if (socialPracticeAndPosition == null) {
                socialPracticeAndPosition = "无";
            }
            Cell socialPracticeAndPositionValue = new Cell(1, 7).add(new Paragraph(socialPracticeAndPosition)).setMinHeight(170).setTextAlignment(TextAlignment.LEFT).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(socialPracticeAndPositionLabel);
            table.addCell(socialPracticeAndPositionValue);
            //第9行
            Cell awardsAndPublicationsLabel = new Cell().add(new Paragraph("获奖及发表作品情况")).setBold().setMinHeight(170).setVerticalAlignment(VerticalAlignment.MIDDLE);
            String awardsAndPublications = vo.getAwardsAndPublications();
            if (awardsAndPublications == null) {
                awardsAndPublications = "无";
            }
            Cell awardsAndPublicationsValue = new Cell(1, 7).add(new Paragraph(awardsAndPublications)).setMinHeight(170).setTextAlignment(TextAlignment.LEFT).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(awardsAndPublicationsLabel);
            table.addCell(awardsAndPublicationsValue);

            // 第10行
            Cell selfRecommendationAndJobIntentionLabel = new Cell().add(new Paragraph("个人自荐和求职意愿")).setBold().setMinHeight(200).setVerticalAlignment(VerticalAlignment.MIDDLE);
            String selfRecommendationAndJobIntention = vo.getSelfRecommendationAndJobIntention();
            if(selfRecommendationAndJobIntention == null) {
                selfRecommendationAndJobIntention = "无";
            }
            Cell selfRecommendationAndJobIntentionValue = new Cell(1,7).add(new Paragraph(selfRecommendationAndJobIntention)).setMinHeight(200).setTextAlignment(TextAlignment.LEFT).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(selfRecommendationAndJobIntentionLabel);
            table.addCell(selfRecommendationAndJobIntentionValue);

            // 第11行
            Cell reviewCommentLabel = new Cell(2,1).add(new Paragraph("学院鉴定")).setBold().setMinHeight(180).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(reviewCommentLabel);

            String reviewComment = vo.getReviewComment();
            if(reviewComment == null) {
                reviewComment = "无";
            }
            Cell reviewCommentValue = new Cell(1,7).add(new Paragraph(reviewComment)).setMinHeight(160).setBorderBottom(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(reviewCommentValue);

            String collegePhone = vo.getCollegePhone();
            if(collegePhone == null) {
                collegePhone = "无";
            }
            Cell collegePhoneValue = new Cell(1,4).add(new Paragraph("联系电话："+collegePhone).setMarginLeft(10)).setMinHeight(20).setBorderTop(Border.NO_BORDER).setBorderRight(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(collegePhoneValue);

            SimpleDateFormat formatDate = new SimpleDateFormat("yyyy年MM月dd日");
            String reviewDate = "无";
            Date reviewTime = vo.getReviewTime();
            if (reviewTime != null) {
                reviewDate = formatDate.format(reviewTime);
            }
            Cell reviewDateValue = new Cell(1,3).add(new Paragraph(reviewDate).setMarginRight(10)).setMinHeight(20).setBorderTop(Border.NO_BORDER).setBorderLeft(Border.NO_BORDER).setTextAlignment(TextAlignment.RIGHT).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(reviewDateValue);

            // 第12行
            Cell schoolCommentLabel = new Cell(3,1).add(new Paragraph("学校推荐意见")).setBold().setMinHeight(180).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(schoolCommentLabel);
            String schoolComment = "请交由学院审核！";
            if(vo.getStatus() == RecommendationConstants.RECOMMENDATION_STATUS_PASS){
                schoolComment = "同意！";
            }
            Cell schoolCommentValue = new Cell(1,7).add(new Paragraph(schoolComment)).setMinHeight(40).setBorderBottom(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(schoolCommentValue);

            Cell schoolPhone = new Cell(1,4).add(new Paragraph("联系电话：18838295327").setMarginLeft(10)).setMinHeight(120).setBorderTop(Border.NO_BORDER).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT).setVerticalAlignment(VerticalAlignment.BOTTOM);
            table.addCell(schoolPhone);

            Cell schoolSealCell = new Cell(1,3).add(new Paragraph("签章").setMarginRight(10)).setMinHeight(120).setBorderTop(Border.NO_BORDER).setBorderLeft(Border.NO_BORDER).setBorderBottom(Border.NO_BORDER).setTextAlignment(TextAlignment.RIGHT).setVerticalAlignment(VerticalAlignment.BOTTOM);
            if(vo.getStatus() == RecommendationConstants.RECOMMENDATION_STATUS_PASS){
                addSeal(schoolSealCell);
            }
            table.addCell(schoolSealCell);

            Cell schoolEmail = new Cell(1,4).add(new Paragraph("电子信箱：1173570759@qq.com").setMarginLeft(10)).setMinHeight(20).setBorderTop(Border.NO_BORDER).setBorderRight(Border.NO_BORDER).setTextAlignment(TextAlignment.LEFT);
            table.addCell(schoolEmail);

            String schoolRecommendationDate = "无";
            Date schoolRecommendationTime = vo.getSchoolRecommendationTime();
            if (schoolRecommendationTime != null) {
                schoolRecommendationDate = formatDate.format(schoolRecommendationTime);
            }
            Cell schoolRecommendationDateValue = new Cell(1,3).add(new Paragraph(schoolRecommendationDate).setMarginRight(10)).setMinHeight(20).setBorderTop(Border.NO_BORDER).setBorderLeft(Border.NO_BORDER).setTextAlignment(TextAlignment.RIGHT).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(schoolRecommendationDateValue);

            // 备注
            Cell bzLabel = new Cell().add(new Paragraph("备注")).setMinHeight(120).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(bzLabel);
            Paragraph bz = new Paragraph().add("1、本表仅供本校全日制普通高等学校毕业生就业推荐使用；").add("\n").add("2、毕业生学习成绩见职慧“学生成绩表”及“辅修专业成绩表”；").add("\n").add("3、用人单位若同意录用，应要求毕业生出具《毕业生就业协议书》，签署就业协议，学校将依据就业协议签发《就业报到证》和转递毕业生户口及档案。");
            Cell bzValue = new Cell(1,7).add(bz).setMinHeight(150).setTextAlignment(TextAlignment.LEFT).setVerticalAlignment(VerticalAlignment.MIDDLE);
            table.addCell(bzValue);

            //学号行
            Cell xh = new Cell(1,8).add(new Paragraph("学号："+vo.getXh())).setMinHeight(20).setTextAlignment(TextAlignment.RIGHT).setBorder(Border.NO_BORDER);
            table.addCell(xh);

            document.add(table);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void addCellTOTable(Table table, String label, String value, PdfFont font){
        table.addCell(new Cell().add(new Paragraph(label)).setMinHeight(40).setFont(font).setBold()
                .setVerticalAlignment(VerticalAlignment.MIDDLE));
        table.addCell(new Cell().add(new Paragraph(value)).setMinHeight(40).setFont(font)
                .setVerticalAlignment(VerticalAlignment.MIDDLE));
    }

    private void addSeal(Cell cell) {
        try{
            ImageData sealData = ImageDataFactory.create(pdfPicture + "recommendationSeal.jpg");
            Image sealImage = new Image(sealData);

            BackgroundPosition backgroundPosition = new BackgroundPosition().setPositionX(BackgroundPosition.PositionX.RIGHT).setPositionY(BackgroundPosition.PositionY.BOTTOM);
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
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}