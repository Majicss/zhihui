package com.egao.common.module.careerCounsel.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.careerCounsel.entity.CounselStudentInfo;
import com.egao.common.module.careerCounsel.entity.vo.CounselStudentInfoVo;
import com.egao.common.module.careerCounsel.mapper.CounselStudentInfoMapper;
import com.egao.common.module.careerCounsel.service.ICounselStudentInfoService;
import com.egao.common.module.recommendation.constants.RecommendationConstants;
import com.egao.common.module.student.entity.Student;
import com.egao.common.module.student.mapper.StudentMapper;
import com.egao.common.module.system.constants.DictConstants;
import com.egao.common.module.system.entity.College;
import com.egao.common.module.system.entity.Major;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.system.mapper.CollegeMapper;
import com.egao.common.module.system.mapper.MajorMapper;
import com.egao.common.module.system.service.DictService;
import com.egao.common.module.system.service.MajorService;
import com.egao.common.module.system.service.impl.DictServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Arrays;


/**
 *  服务实现类
 *
 * @author ly
 */
@Service
public class CounselStudentInfoServiceImpl extends ServiceImpl<CounselStudentInfoMapper, CounselStudentInfo> implements ICounselStudentInfoService {

    private MajorService majorService;
    private StudentMapper studentMapper;
    private CollegeMapper collegeMapper;
    private DictService dictService;

    @Autowired
    public CounselStudentInfoServiceImpl(MajorService majorService, StudentMapper studentMapper, DictService dictService, CollegeMapper collegeMapper) {
        this.majorService = majorService;
        this.studentMapper = studentMapper;
        this.dictService = dictService;
        this.collegeMapper = collegeMapper;
    }

    @Override
    public JsonResult read() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User curUser = (User) authentication.getPrincipal();

        Student student = studentMapper.selectOne(new QueryWrapper<Student>().eq("user_id", curUser.getUserId()));
        if (student == null) {
            return JsonResult.error("当前用户未关联学生信息");
        }

        CounselStudentInfoVo vo = new CounselStudentInfoVo();
        CounselStudentInfo model = new CounselStudentInfo();
        BeanUtils.copyProperties(model, vo, "id");
        BeanUtils.copyProperties(student, vo, "id");

        vo.setXb(dictService.cacheLabel(DictConstants.TYPE_XB, student.getXb()));
        vo.setXl(dictService.cacheLabel(DictConstants.TYPE_XL, student.getXl()));

        College college = collegeMapper.selectOne(new QueryWrapper<College>().eq("code", student.getCollegeCode()));
        if (college == null) {
            return JsonResult.error("学院信息不存在（code=" + student.getCollegeCode() + "）");
        }
        vo.setCollegeName(college.getName());
        Major major = majorService.getOne(new QueryWrapper<Major>().eq("code", student.getMajorCode()), false);
        if (major == null) {
            return JsonResult.error("专业信息不存在（code=" + student.getMajorCode() + "）");
        }
        vo.setMajorName(major.getName());

        return JsonResult.ok().setData(vo);
    }
}