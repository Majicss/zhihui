package com.egao.common.module.graduateExam.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.graduateExam.entity.GraduateExamSituation;
import com.egao.common.module.graduateExam.entity.GraduationUpdateTime;
import com.egao.common.module.graduateExam.entity.GraduationsIntenMajors;
import com.egao.common.module.graduateExam.entity.GraduationsIntenSchool;
import com.egao.common.module.graduateExam.entity.vo.CollegeStatisticsVo;
import com.egao.common.module.graduateExam.entity.vo.GraduateExamSituationVo;
import com.egao.common.module.graduateExam.service.IGraduateExamSituationService;
import com.egao.common.module.graduateExam.service.IGraduationUpdateTimeService;
import com.egao.common.module.graduateExam.service.IGraduationsIntenMajorsService;
import com.egao.common.module.graduateExam.service.IGraduationsIntenSchoolService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Date;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author ld
 * @since 2025-11-11
 */
@RestController
@RequestMapping("${api}")
public class StudentGraduateExamController extends BaseController {

    @Autowired
    private IGraduateExamSituationService situationService;

    @Autowired
    private IGraduationsIntenMajorsService intenMajorsService;

    @Autowired
    private IGraduationsIntenSchoolService intenSchoolService;

    @Autowired
    private IGraduationUpdateTimeService graduationUpdateTimeService;



    @PreAuthorize("hasAuthority('student:graduationExam:read')")
    @ApiOperation("查询本人信息")
    @GetMapping("/student/graduationExam/readMe")
    public JsonResult read(){
        return  situationService.read();
    }

    @PreAuthorize("hasAuthority('student:graduationExam:signAdd')")
    @ApiOperation("新增考研情况")
    @PostMapping("/student/graduationExam/signAdd")
    public JsonResult signAdd(@RequestBody GraduateExamSituation model){
        return  situationService.signAdd(model);
    }

    @PreAuthorize("hasAuthority('student:graduationExam:signUpdate')")
    @ApiOperation("报名阶段修改")
    @PostMapping("/student/graduationExam/signUpdate")
    public JsonResult signUpdate(@RequestBody GraduateExamSituation model){
        return  situationService.signUpdate(model);
    }

    @PreAuthorize("hasAuthority('student:graduationExam:preliminaryUpdate')")
    @ApiOperation("初试阶段修改")
    @PostMapping("/student/graduationExam/preliminaryUpdate")
    public JsonResult preliminaryUpdate(@RequestBody GraduateExamSituation model){
        return  situationService.preliminaryUpdate(model);
    }

    @PreAuthorize("hasAuthority('student:graduationExam:secondUpdate')")
    @ApiOperation("复试阶段修改")
    @PostMapping("/student/graduationExam/secondUpdate")
    public JsonResult secondUpdate(@RequestBody GraduateExamSituation model){
        return  situationService.secondUpdate(model);
    }

    @PreAuthorize("hasAuthority('student:graduationExam:del')")
    @ApiOperation("删除考研意愿登记")
    @GetMapping("/student/graduationExam/del/{ids}")
    public JsonResult delete(@PathVariable("ids") Integer[] ids){
        return  situationService.delete(ids);
    }

    @PreAuthorize("hasAuthority('student:graduationsIntenMajors:reMajorCode')")
    @ApiOperation("返回专业代码")
    @GetMapping("/student/graduationsIntenMajors/reMajorCode")
    public JsonResult reMajorCode(){
        List<GraduationsIntenMajors> majorsList = intenMajorsService.list();
        return  JsonResult.ok().setData(majorsList);
    }

    @PreAuthorize("hasAuthority('student:graduationsIntenSchool:reSchoolCode')")
    @ApiOperation("返回学校代码")
    @GetMapping("/student/graduationsIntenSchool/reSchoolCode")
    public JsonResult reSchoolCode(){
        List<GraduationsIntenSchool> schoolList = intenSchoolService.list();
        return  JsonResult.ok().setData(schoolList);
    }

}


