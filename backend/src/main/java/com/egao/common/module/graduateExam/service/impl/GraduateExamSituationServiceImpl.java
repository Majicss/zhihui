package com.egao.common.module.graduateExam.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.egao.common.core.exception.BusinessException;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.utils.ExcelUtils;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.manage.CommonRefService;
import com.egao.common.module.graduateExam.constants.GraduateExamConstants;
import com.egao.common.module.graduateExam.entity.GraduateExamSituation;
import com.egao.common.module.graduateExam.entity.GraduationUpdateTime;
import com.egao.common.module.graduateExam.entity.GraduationsIntenMajors;
import com.egao.common.module.graduateExam.entity.GraduationsIntenSchool;
import com.egao.common.module.graduateExam.entity.vo.CollegeStatisticsVo;
import com.egao.common.module.graduateExam.entity.vo.GraduateExamSituationVo;
import com.egao.common.module.graduateExam.mapper.GraduateExamSituationMapper;
import com.egao.common.module.graduateExam.mapper.GraduationUpdateTimeMapper;
import com.egao.common.module.graduateExam.mapper.GraduationsIntenMajorsMapper;
import com.egao.common.module.graduateExam.mapper.GraduationsIntenSchoolMapper;
import com.egao.common.module.graduateExam.service.IGraduateExamSituationService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.module.student.constants.StudentConstants;
import com.egao.common.module.student.entity.Student;
import com.egao.common.module.student.entity.vo.StudentSignStatisticsCollegeVO;
import com.egao.common.module.student.mapper.StudentMapper;
import com.egao.common.module.student.service.impl.StudentServiceImpl;
import com.egao.common.module.system.constants.CollegeMajorConstants;
import com.egao.common.module.system.entity.College;
import com.egao.common.module.system.entity.Major;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.system.mapper.CollegeMapper;
import com.egao.common.module.system.mapper.MajorMapper;
import com.egao.common.module.system.service.CollegeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author ld
 * @since 2025-11-11
 */
@Service
public class GraduateExamSituationServiceImpl extends ServiceImpl<GraduateExamSituationMapper, GraduateExamSituation> implements IGraduateExamSituationService {

    @Autowired
    private StudentMapper studentMapper;
    @Autowired
    private GraduationUpdateTimeMapper timeMapper;
    @Autowired
    private CollegeMapper collegeMapper;
    @Autowired
    private MajorMapper majorMapper;
    @Autowired
    private GraduationsIntenMajorsMapper intenMajorsMapper;
    @Autowired
    private GraduationsIntenSchoolMapper intenSchoolMapper;
    @Autowired
    private CommonRefService refService;
    @Autowired
    private CollegeService collegeService;

    private final Logger logger = LoggerFactory.getLogger(GraduateExamSituationServiceImpl.class.getName());

    @Override
    @SuppressWarnings("unchecked")
    public PageResult<CollegeStatisticsVo> getCollegeStatistics(PageParam<CollegeStatisticsVo> model) {
        CollegeStatisticsVo vo = new CollegeStatisticsVo();
        if (model.getPageData().get("yearId") == null) {
            throw new ParameterException("考研年份未指定");
        }
        if (model.getPageData().get("collegeCodes") != null && model.getPageData().get("collegeCodes") instanceof List) {
            vo.setCollegeCodes((List<String>) model.getPageData().get("collegeCodes"));
        }
        Integer yearId = Integer.parseInt((String) model.getPageData().get("yearId"));
        vo.setYearId(yearId);
        List<CollegeStatisticsVo> statisticsVos = getStatisticsVos(vo);

        if(CollectionUtil.isNotEmpty(vo.getCollegeCodes())){
            statisticsVos = statisticsVos.stream().filter(statisticsVo -> vo.getCollegeCodes().contains(statisticsVo.getCollegeCode())).collect(Collectors.toList());
        }

        return new PageResult<>(statisticsVos, statisticsVos.size());
    }

    @Override
    public PageResult<GraduateExamSituationVo> listPage(PageParam<GraduateExamSituation> param) {
        if (param.getPageData().get("yearId") == null) {
            throw new ParameterException("考研年份未指定");
        }
//        if (param.getPageData().get("collegeCode") != null || param.getPageData().get("secCollegeCode") != null) {
//            List<String> codes = new ArrayList<>();
//            if (param.getPageData().get("collegeCode") != null) {
//                codes.add((String)param.getPageData().get("collegeCode"));
//            }
//            if (param.getPageData().get("secCollegeCode") != null) {
//                codes.add((String)param.getPageData().get("secCollegeCode"));
//            }
//            param.put("collegeCodes", codes);
//        }
        List<GraduateExamSituationVo> vos = models2vo(baseMapper.listPage(param));
        return new PageResult<>(vos,param.getTotal());
    }

//    @Override
//    public PageResult<GraduateExamSituationVo> listPage(PageParam<GraduateExamSituation> param) {
//        if (param.getPageData().get("yearId") == null) {
//            throw new ParameterException("考研年份未指定");
//        }
//        Integer yearId = Integer.parseInt((String) param.getPageData().get("yearId"));
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        LambdaQueryWrapper<GraduateExamSituation> wrapper = new LambdaQueryWrapper<>();
//
//        if (param.getPageData().get("collegeCode") != null || param.getPageData().get("secCollegeCode") != null) {
//            List<String> codes = new ArrayList<>();
//            if (param.getPageData().get("collegeCode") != null) {
//                codes.add((String)param.getPageData().get("collegeCode"));
//            }
//            if (param.getPageData().get("secCollegeCode") != null) {
//                codes.add((String)param.getPageData().get("secCollegeCode"));
//            }
//            List<Student> students = studentMapper.selectList(new LambdaQueryWrapper<Student>()
//                    .in(Student::getCollegeCode, codes)
//                    .eq(Student::getDeleted, 0)
//                    .eq(Student::getYearId, yearId)
//            );
//            if(CollectionUtil.isNotEmpty(students)) {
//                List<Integer> ids = students.stream().map(Student::getId).collect(Collectors.toList());
//                wrapper.in(GraduateExamSituation::getStudentId, ids);
//            }
//            else{
//                return new PageResult<>(new ArrayList<>(), 0);
//            }
//        }
//
//        wrapper.eq(GraduateExamSituation::getYearId, yearId);
//        wrapper.like(param.getPageData().get("xh") != null, GraduateExamSituation::getXh, param.getPageData().get("xh"));
//        wrapper.like(param.getPageData().get("xm") != null, GraduateExamSituation::getXm, param.getPageData().get("xm"));
//        wrapper.ge(param.getPageData().get("leastScore") != null, GraduateExamSituation::getExamScore, param.getPageData().get("leastScore"));
//        wrapper.le(param.getPageData().get("largestScore") != null, GraduateExamSituation::getExamScore, param.getPageData().get("largestScore"));
//        wrapper.eq(param.getPageData().get("intendedSchoolCode") != null, GraduateExamSituation::getIntendedSchoolCode, param.getPageData().get("intendedSchoolCode"));
//        wrapper.eq(param.getPageData().get("intendedMajorCode") != null, GraduateExamSituation::getIntendedMajorCode, param.getPageData().get("intendedMajorCode"));
//
//
//        return new PageResult<>(models2vo(this.page(param, wrapper).getRecords()), param.getTotal());
//    }

    private List<GraduateExamSituationVo> models2vo(List<GraduateExamSituation> list) {
        List<GraduateExamSituationVo> vos = new ArrayList<>();
        if (list == null && list.size() == 0) {
            throw new ParameterException("参数对象为空");
        }

        List<String> intenMajorCodes = new ArrayList<>();
        List<String> intenSchoolCodes = new ArrayList<>();
        List<String> collegeCodes = new ArrayList<>();
        List<String> majorCodes = new ArrayList<>();
        list.forEach(situation -> {
            GraduateExamSituationVo vo = new GraduateExamSituationVo();
            BeanUtil.copyProperties(situation, vo);

            if (!intenMajorCodes.contains(situation.getIntendedMajorCode())) {
                intenMajorCodes.add(situation.getIntendedMajorCode());
            }
            if (!intenSchoolCodes.contains(situation.getIntendedSchoolCode())) {
                intenSchoolCodes.add(situation.getIntendedSchoolCode());
            }
            if (!collegeCodes.contains(situation.getCollegeCode())) {
                collegeCodes.add(situation.getCollegeCode());
            }
            if (!majorCodes.contains(situation.getMajorCode())) {
                majorCodes.add(situation.getMajorCode());
            }
            vos.add(vo);
        });

        Map<String, GraduationsIntenMajors> intenMajorsMap = reItenMajors(intenMajorCodes);
        Map<String, GraduationsIntenSchool> intenSchoolMap = reItenSchool(intenSchoolCodes);
        Map<String, College> collegeMap = refService.refCollege(collegeCodes);
        Map<String, Major> majorsMap = refService.refMajor(majorCodes);
        vos.forEach(vo -> {
            if (intenMajorsMap.get(vo.getIntendedMajorCode()).getMajorName() != null) {
                vo.setIntendedMajorName(intenMajorsMap.get(vo.getIntendedMajorCode()).getMajorName());
            }
            if (intenSchoolMap.get(vo.getIntendedSchoolCode()).getSchoolName() != null) {
                vo.setIntendedSchoolName(intenSchoolMap.get(vo.getIntendedSchoolCode()).getSchoolName());
            }
            if (collegeMap.get(vo.getCollegeCode()).getName() != null) {
                vo.setCollegeName(collegeMap.get(vo.getCollegeCode()).getName());
            }
            if (majorsMap.get(vo.getMajorCode()).getName() != null) {
                vo.setMajorName(majorsMap.get(vo.getMajorCode()).getName());
            }
            model2vo(vo);
        });
        return vos;
    }


    /**
     * 获取统计人数集合
     * @param model
     * @return
     */
    private List<CollegeStatisticsVo> getStatisticsVos(CollegeStatisticsVo model) {
        //基于学院的毕业生数量查找
        List<StudentSignStatisticsCollegeVO> graduatesList = studentMapper.collegeGraduatesCount( GraduateExamConstants.UNDERGRADUATE, model);
        Map<String, Integer> graduatesMap = new HashMap<>();
        graduatesList.forEach(graduate -> {
            graduatesMap.put(graduate.getCollegeCode(), graduate.getStudentCount());
        });
        List<College> colleges = collegeService.listAll(CollegeMajorConstants.MAJOR_XL_BK, "")
                .stream().filter(college -> graduatesMap.get(college.getCode()) == null).collect(Collectors.toList());
        colleges.forEach(college -> {
            graduatesMap.put(college.getCode(), 0);
        });

        List<CollegeStatisticsVo> signList = baseMapper.collegeStudentSignCount(model.getYearId(), model.getCollegeCodes());
        List<CollegeStatisticsVo> thThList = baseMapper.collegeThisSchThisMajCount(model.getYearId(), model.getCollegeCodes());
        List<CollegeStatisticsVo> thDifList = baseMapper.collegeThisSchDiffMajCount(model.getYearId(), model.getCollegeCodes());
        List<CollegeStatisticsVo> othThList = baseMapper.collegeOtherSchThisMajCount(model.getYearId(), model.getCollegeCodes());
        List<CollegeStatisticsVo> othDifList = baseMapper.collegeOtherSchDiffMajCount(model.getYearId(), model.getCollegeCodes());
        List<CollegeStatisticsVo> participateList = baseMapper.collegeParticipateCount(model.getYearId(), model.getCollegeCodes());
        List<CollegeStatisticsVo> expectList = baseMapper.collegeExpectSecCount(model.getYearId(), model.getCollegeCodes());
        List<CollegeStatisticsVo> planList = baseMapper.collegePlanSecCount(model.getYearId(), model.getCollegeCodes());
        List<CollegeStatisticsVo> enterList = baseMapper.collegeEnterInterviewCount(model.getYearId(), model.getCollegeCodes());
        List<CollegeStatisticsVo> admittedList = baseMapper.collegeAdmittedCount(model.getYearId(), model.getCollegeCodes());
        List<CollegeStatisticsVo> decideList = baseMapper.collegeDecideSecCount(model.getYearId(), model.getCollegeCodes());

        List<CollegeStatisticsVo> statisticsVos = new ArrayList<>();
        //遍历map设置统计人数和比例
        for (String collegeCodeKey:graduatesMap.keySet()) {
            Integer graduatesCount = graduatesMap.get(collegeCodeKey);
            CollegeStatisticsVo statisticsVo = new CollegeStatisticsVo();
            String collegeCode = collegeCodeKey;
            College college = collegeMapper.selectOne(new LambdaQueryWrapper<College>().eq(College::getCode, collegeCode));
            statisticsVo.setCollegeCode(college.getCode());
            statisticsVo.setCollegeName(college.getName());
            statisticsVo.setYearId(model.getYearId());
            statisticsVo.setGraduateNumber(graduatesCount);
            statisticsVo.setSignNumber(getCount(signList, collegeCode));
            statisticsVo.setThisSchThisMajNum(getCount(thThList, collegeCode));
            statisticsVo.setThisSchDifMajNum(getCount(thDifList, collegeCode));
            statisticsVo.setOtherSchThisMajNum(getCount(othThList, collegeCode));
            statisticsVo.setOtherSchDifMajNum(getCount(othDifList, collegeCode));
            statisticsVo.setParticipateExamNum(getCount(participateList, collegeCode));
            statisticsVo.setExpectedInterviewNum(getCount(expectList, collegeCode));
            statisticsVo.setPlanSecExamNum(getCount(planList, collegeCode));
            statisticsVo.setEnterInterviewNum(getCount(enterList, collegeCode));
            statisticsVo.setIsAdmittedNum(getCount(admittedList, collegeCode));
            statisticsVo.setDecideSecExamNum(getCount(decideList, collegeCode));
            statisticsVos.add(statisticsVo);
        }

        //计算比例
        statisticsVos.forEach(vo -> {
            if (vo.getGraduateNumber() > 0) {
                vo.setProportionOfSignToGraduates(vo.getSignNumber() * 1.0/ vo.getGraduateNumber());
            }else {
                vo.setProportionOfSignToGraduates((double) 0);
            }

            if (vo.getGraduateNumber() > 0) {
                vo.setProportionOfParToGra(vo.getParticipateExamNum() * 1.0/ vo.getGraduateNumber());
            }else {
                vo.setProportionOfParToGra((double) 0);
            }

            if (vo.getGraduateNumber() > 0) {
                vo.setProportionOfDecideToGra(vo.getDecideSecExamNum() * 1.0/ vo.getGraduateNumber());
            }else {
                vo.setProportionOfDecideToGra((double) 0);
            }

            if (vo.getSignNumber() > 0) {
                vo.setProportionOfThThToSign(vo.getThisSchThisMajNum() * 1.0/ vo.getSignNumber());
            }else {
                vo.setProportionOfThThToSign((double) 0);
            }

            if (vo.getSignNumber() > 0) {
                vo.setProportionOfThDifToSign(vo.getThisSchDifMajNum() * 1.0 / vo.getSignNumber());

            }else {
                vo.setProportionOfThDifToSign((double) 0);
            }


            if (vo.getSignNumber() > 0) {
                vo.setProportionOfOthThToSign(vo.getOtherSchThisMajNum() * 1.0 / vo.getSignNumber());
            }else {
                vo.setProportionOfOthThToSign((double) 0);
            }

            if (vo.getSignNumber() > 0) {
                vo.setProportionOfOthDifToSign(vo.getOtherSchDifMajNum() * 1.0 / vo.getSignNumber());
            }else {
                vo.setProportionOfOthDifToSign((double) 0);
            }

            if (vo.getParticipateExamNum() > 0) {
                vo.setProportionOfExpectToPar(vo.getExpectedInterviewNum() * 1.0 / vo.getParticipateExamNum());
            }else {
                vo.setProportionOfExpectToPar((double) 0);
            }

            if (vo.getParticipateExamNum() > 0) {
                vo.setProportionOfPlanToPar(vo.getPlanSecExamNum() * 1.0 / vo.getParticipateExamNum());
            }else {
                vo.setProportionOfPlanToPar((double) 0);
            }

            if (vo.getParticipateExamNum() > 0) {
                vo.setProportionOfEnterToPar(vo.getEnterInterviewNum() * 1.0/ vo.getParticipateExamNum());
            }else {
                vo.setProportionOfEnterToPar((double) 0);
            }

            if (vo.getParticipateExamNum() > 0) {
                vo.setProportionOfAdmitToPar(vo.getIsAdmittedNum() * 1.0 / vo.getParticipateExamNum());
            }else {
                vo.setProportionOfAdmitToPar((double) 0);
            }
        });
        return statisticsVos;
    }

    /**
     * 获取统计人数
     *
     * @param list
     * @param collegeCode
     * @return Integer
     */
    private Integer getCount(List<CollegeStatisticsVo> list, String collegeCode) {
        List<CollegeStatisticsVo> vos = list.stream().filter(vo -> vo.getCollegeCode().equals(collegeCode)).limit(1).collect(Collectors.toList());
        if(CollectionUtil.isEmpty(vos)){
            return 0;
        }else {
            return vos.get(0).getNums();
        }
    }

    @Override
    public JsonResult read(Integer id) {
        if (id == null) {
            throw new ParameterException("参数对象id为空");
        }

        GraduateExamSituationVo model = new GraduateExamSituationVo();
        GraduateExamSituation situation = baseMapper.selectById(id);
        BeanUtil.copyProperties(situation, model);
        if (situation == null) {
            throw new ParameterException("该考研意愿情况表已被删除");
        }
        College college = collegeMapper.selectOne(new LambdaQueryWrapper<College>().eq(College::getCode, situation.getCollegeCode()));
        model.setCollegeName(college.getName());

        List<Major> major = majorMapper.selectList(new LambdaQueryWrapper<Major>().eq(Major::getCode, situation.getMajorCode()));
        if (major != null && !major.isEmpty()) {
            model.setMajorName(major.get(0).getName());
        }

        //报考专业和学校的vo转换
        GraduationsIntenMajors intenMajors = intenMajorsMapper.selectOne(new LambdaQueryWrapper<GraduationsIntenMajors>()
                .eq(GraduationsIntenMajors::getMajorCode, situation.getIntendedMajorCode()));
        model.setIntendedMajorName(intenMajors.getMajorName());
        GraduationsIntenSchool intenSchool = intenSchoolMapper.selectOne(new LambdaQueryWrapper<GraduationsIntenSchool>()
                .eq(GraduationsIntenSchool::getSchoolCode, situation.getIntendedSchoolCode()));
        model.setIntendedSchoolName(intenSchool.getSchoolName());

        model2vo(model);
        return JsonResult.ok().setData(model);
    }

    private void model2vo(GraduateExamSituationVo model) {
        if (model.getExpectedInterview() == 0) {
            model.setExpectedInterviewVal(GraduateExamConstants.IS);
        }else {
            model.setExpectedInterviewVal(GraduateExamConstants.NOT);
        }

        if (model.getIsAdmitted() == 0) {
            model.setIsAdmittedVal(GraduateExamConstants.IS);
        }else {
            model.setIsAdmittedVal(GraduateExamConstants.NOT);
        }

        if (model.getPlanSecondPre() == 0) {
            model.setPlanSecondPreVal(GraduateExamConstants.IS);
        }else {
            model.setPlanSecondPreVal(GraduateExamConstants.NOT);
        }

        if (model.getPlanSecondRe() == 0) {
            model.setPlanSecondReVal(GraduateExamConstants.IS);
        }else {
            model.setPlanSecondReVal(GraduateExamConstants.NOT);
        }

        if (model.getIsEnterInterview() == 0) {
            model.setIsEnterInterviewVal(GraduateExamConstants.IS);
        }else {
            model.setIsEnterInterviewVal(GraduateExamConstants.NOT);
        }

        if (model.getIsParticipateExam() == 0) {
            model.setIsParticipateExamVal(GraduateExamConstants.IS);
        }else {
            model.setIsParticipateExamVal(GraduateExamConstants.NOT);
        }
        switch (model.getRegistrationStatus()) {
            case 1:
                model.setRegistrationStatusVal(GraduateExamConstants.THIS_SCHOOL_THIS_MAJOR_VAL);
                break;
            case 2:
                model.setRegistrationStatusVal(GraduateExamConstants.THIS_SCHOOL_DIFFERENT_MAJOR_VAL);
                break;
            case 3:
                model.setRegistrationStatusVal(GraduateExamConstants.OTHER_SCHOOL_THIS_MAJOR_VAL);
                break;
            case 4:
                model.setRegistrationStatusVal(GraduateExamConstants.OTHER_SCHOOL_DIFFERENT_MAJOR_VAL);
                break;
        }
    }

    @Override
    public JsonResult read() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        Student student = studentMapper.selectOne(new QueryWrapper<Student>().eq("user_id", curUser.getUserId()));

        GraduateExamSituation situation = baseMapper.selectOne(new LambdaQueryWrapper<GraduateExamSituation>()
                .eq(GraduateExamSituation::getStudentId, student.getId()));
        if (situation == null) {
//            return JsonResult.ok();
            throw new ParameterException("无法找到该生考研情况");
        }
        return read(situation.getId());
    }

    private Student verifyStudent(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();
        Student student = studentMapper.selectOne(new QueryWrapper<Student>().eq("user_id", curUser.getUserId()));

        if(!StudentConstants.STUDENT_XL_BK.equals(student.getXl())
                && !StudentConstants.STUDENT_XL_BKRXW.equals(student.getXl())){
            throw new BusinessException("该学生非本科或本科双学位");
        }
        return student;
    }

    @Transactional
    @Override
    public JsonResult signAdd(GraduateExamSituation model) {
        Student student = verifyStudent();

        if (model == null) {
            throw new ParameterException("参数对象为空");
        }

        Date date = new Date();
        GraduationUpdateTime updateTime = timeMapper.selectOne(new LambdaQueryWrapper<GraduationUpdateTime>()
                .eq(GraduationUpdateTime::getStage, GraduateExamConstants.SIGN_STAGE)
                .eq(GraduationUpdateTime::getYearId, student.getYearId())
        );
        if (updateTime == null || !(date.after(updateTime.getStartTime()) && date.before(updateTime.getEndTime()))) {
            throw new ParameterException("当前时段不在报名阶段");
        }



        GraduateExamSituation tem = baseMapper.selectOne(new LambdaQueryWrapper<GraduateExamSituation>()
                .eq(GraduateExamSituation::getStudentId, student.getId()));
        if (tem != null) {
            throw new ParameterException("已存在考研意愿情况表，请勿重复添加");
        }

        GraduateExamSituation situation = new GraduateExamSituation();
        situation.setStudentId(student.getId());
        situation.setXm(student.getXm());
        situation.setXh(student.getXh());
        situation.setCollegeCode(student.getCollegeCode());
        situation.setMajorCode(student.getMajorCode());
        situation.setIntendedSchoolCode(model.getIntendedSchoolCode());
        situation.setIntendedMajorCode(model.getIntendedMajorCode());
        situation.setRegistrationStatus(model.getRegistrationStatus());
        situation.setYearId(student.getYearId());

        situation.setCreateTime(new Date());
        situation.setUpdateTime(new Date());
        baseMapper.insert(situation);
        return JsonResult.ok("新增成功");
    }

    @Transactional
    @Override
    public JsonResult signUpdate(GraduateExamSituation model) {
        if (model == null) {
            throw new ParameterException("参数对象为空");
        }
        if (model.getId() == null) {
            throw new ParameterException("参数对象id为空");
        }
        Student student = verifyStudent();

        Date date = new Date();
        GraduationUpdateTime updateTime = timeMapper.selectOne(new LambdaQueryWrapper<GraduationUpdateTime>()
                .eq(GraduationUpdateTime::getStage, GraduateExamConstants.SIGN_STAGE)
                .eq(GraduationUpdateTime::getYearId, student.getYearId())
        );
        if (updateTime == null || !(date.after(updateTime.getStartTime()) && date.before(updateTime.getEndTime()))) {
            throw new ParameterException("当前时段不在报名阶段");
        }

        GraduateExamSituation graduateExamSituation = baseMapper.selectById(model.getId());
        graduateExamSituation.setIntendedSchoolCode(model.getIntendedSchoolCode());
        graduateExamSituation.setIntendedMajorCode(model.getIntendedMajorCode());
        graduateExamSituation.setRegistrationStatus(model.getRegistrationStatus());
        graduateExamSituation.setUpdateTime(new Date());
        baseMapper.updateById(graduateExamSituation);
        return JsonResult.ok("报名阶段修改成功");
    }

    @Transactional
    @Override
    public JsonResult preliminaryUpdate(GraduateExamSituation model) {
        if (model == null) {
            throw new ParameterException("参数对象为空");
        }
        if (model.getId() == null) {
            throw new ParameterException("参数对象id为空");
        }
        if(model.getExamScore() > 500 || model.getExamScore() < 0){
            throw new ParameterException("考研分数超出范围");
        }
        Student student = verifyStudent();

        Date date = new Date();
        GraduationUpdateTime updateTime = timeMapper.selectOne(new LambdaQueryWrapper<GraduationUpdateTime>()
                .eq(GraduationUpdateTime::getStage, GraduateExamConstants.PRE_STAGE)
                .eq(GraduationUpdateTime::getYearId, student.getYearId())
        );
        if (updateTime == null || !(date.after(updateTime.getStartTime()) && date.before(updateTime.getEndTime()))) {
            throw new ParameterException("当前时段不在初试阶段");
        }



        GraduateExamSituation graduateExamSituation = baseMapper.selectById(model.getId());
        graduateExamSituation.setExamScore(model.getExamScore());
        graduateExamSituation.setExpectedInterview(model.getExpectedInterview());
        graduateExamSituation.setPlanSecondPre(model.getPlanSecondPre());
        graduateExamSituation.setUpdateTime(new Date());
        graduateExamSituation.setIsParticipateExam(model.getIsParticipateExam());
        baseMapper.updateById(graduateExamSituation);
        return JsonResult.ok("初试阶段修改成功");
    }

    @Transactional
    @Override
    public JsonResult secondUpdate(GraduateExamSituation model) {
        if (model == null) {
            throw new ParameterException("参数对象为空");
        }
        if (model.getId() == null) {
            throw new ParameterException("参数对象id为空");
        }
        Student student = verifyStudent();

        Date date = new Date();
        GraduationUpdateTime updateTime = timeMapper.selectOne(new LambdaQueryWrapper<GraduationUpdateTime>()
                .eq(GraduationUpdateTime::getStage, GraduateExamConstants.RE_STAGE)
                .eq(GraduationUpdateTime::getYearId, student.getYearId())
        );
        if (!(date.after(updateTime.getStartTime()) && date.before(updateTime.getEndTime()))) {
            throw new ParameterException("当前时段不在复试阶段");
        }

        GraduateExamSituation graduateExamSituation = baseMapper.selectById(model.getId());
        if(graduateExamSituation.getIsParticipateExam() == GraduateExamConstants.INT_NOT){
            throw new ParameterException("学生未参与研究生考试。");
        }

        graduateExamSituation.setIsEnterInterview(model.getIsEnterInterview());
        graduateExamSituation.setIsAdmitted(model.getIsAdmitted());
        graduateExamSituation.setPlanSecondRe(model.getPlanSecondRe());
        graduateExamSituation.setUpdateTime(new Date());
        baseMapper.updateById(graduateExamSituation);
        return JsonResult.ok("复试阶段修改成功");
    }

    @Transactional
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

    private Map<String, GraduationsIntenMajors> reItenMajors(List<String> codes) {
        Map<String, GraduationsIntenMajors> map = new HashMap<>();
        if (codes != null && codes.size() > 0) {
            QueryWrapper<GraduationsIntenMajors> wrapper = new QueryWrapper<>();
            wrapper.in("major_code", codes);
            List<GraduationsIntenMajors> majorsList = intenMajorsMapper.selectList(wrapper);
            for(GraduationsIntenMajors intenMajors : majorsList) {
                map.put(intenMajors.getMajorCode(), intenMajors);
            }
        }
        return map;
    }

    private Map<String, GraduationsIntenSchool> reItenSchool(List<String> codes) {
        Map<String, GraduationsIntenSchool> map = new HashMap<>();
        if (codes != null && codes.size() > 0) {
            QueryWrapper<GraduationsIntenSchool> wrapper = new QueryWrapper<>();
            wrapper.in("school_code", codes);
            List<GraduationsIntenSchool> schoolList = intenSchoolMapper.selectList(wrapper);
            for(GraduationsIntenSchool intenSchool : schoolList) {
                map.put(intenSchool.getSchoolCode(), intenSchool);
            }
        }
        return map;
    }

    @Override
    public void export(int yearId, HttpServletResponse response) {
        CollegeStatisticsVo vo = new CollegeStatisticsVo();
        vo.setYearId(yearId);
        List<CollegeStatisticsVo> vos = getStatisticsVos(vo);
        if (vos != null || vos.size() > 0) {
            ExcelWriter writer = ExcelUtil.getWriter(true);
            writer.setOnlyAlias(true);
            excelAddHeaderAlias(writer);

            writer.write(vos, true);
            ExcelUtils.autoColumnMaxSizeAll(writer.getSheet());

            String fileName = "graduateExam-statistic-" + DateUtil.format(new Date(), DatePattern.PURE_DATE_PATTERN) + ".xlsx";

            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
            response.setHeader("Content-Disposition", "attachment;filename=" + fileName);

            try {
                OutputStream out = response.getOutputStream();
                writer.flush(out, true);
                writer.close();
                IoUtil.close(out);
            } catch (IOException e) {
                writer.close();
                logger.error("导出失败 - GraduateExamSituationServiceImpl - export", e);
            } finally {
                writer.close();
            }
        }
    }

    private void excelAddHeaderAlias(ExcelWriter writer) {
        writer.addHeaderAlias("yearId", "毕业年份");
        writer.addHeaderAlias("collegeName", "学院");
        writer.addHeaderAlias("graduateNumber", "毕业生人数");
        writer.addHeaderAlias("signNumber", "考研报名人数");
        writer.addHeaderAlias("proportionOfSignToGraduates", "报名人数占毕业生人数的比例");
        writer.addHeaderAlias("thisSchThisMajNum", "本校本专业报名人数");
        writer.addHeaderAlias("proportionOfThThToSign", "本校本专业报名人数占报名人数的比例");
        writer.addHeaderAlias("thisSchDifMajNum", "本校跨专业报名人数");
        writer.addHeaderAlias("proportionOfThDifToSign", "本校跨专业报名人数占报名人数的比例");
        writer.addHeaderAlias("otherSchThisMajNum", "外校本专业报名人数");
        writer.addHeaderAlias("proportionOfOthThToSign", "外校本专业报名人数占报名人数的比例");
        writer.addHeaderAlias("otherSchDifMajNum", "外校跨专业报名人数");
        writer.addHeaderAlias("proportionOfOthDifToSign", "外校跨专业报名人数占报名人数的比例");
        writer.addHeaderAlias("participateExamNum", "已参加考研人数");
        writer.addHeaderAlias("proportionOfParToGra", "已参加考研人数占毕业生的比例");
        writer.addHeaderAlias("expectedInterviewNum", "预估进入复试人数");
        writer.addHeaderAlias("proportionOfExpectToPar", "预估进入复试人数占已参加考研人数比例");
        writer.addHeaderAlias("planSecExamNum", "计划二战人数");
        writer.addHeaderAlias("proportionOfPlanToPar", "计划二次考研人数占已参加考研人数比例");
        writer.addHeaderAlias("enterInterviewNum", "进入复试人数");
        writer.addHeaderAlias("proportionOfEnterToPar", "进入复试人数占已参加考研人数比例");
        writer.addHeaderAlias("isAdmittedNum", "被录取人数");
        writer.addHeaderAlias("proportionOfAdmitToPar", "录取人数占已参加考研人数比例");
        writer.addHeaderAlias("decideSecExamNum", "决定二战人数");
        writer.addHeaderAlias("proportionOfDecideToGra", "决定二次考研人数占毕业生人数的比例");
    }
}



