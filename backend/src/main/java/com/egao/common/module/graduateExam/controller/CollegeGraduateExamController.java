package com.egao.common.module.graduateExam.controller;

import cn.hutool.core.collection.CollectionUtil;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.graduateExam.entity.GraduateExamSituation;
import com.egao.common.module.graduateExam.entity.vo.CollegeStatisticsVo;
import com.egao.common.module.graduateExam.entity.vo.GraduateExamSituationVo;
import com.egao.common.module.graduateExam.service.IGraduateExamSituationService;
import com.egao.common.module.graduateExam.service.IGraduationUpdateTimeService;
import com.egao.common.module.graduateExam.service.IGraduationsIntenMajorsService;
import com.egao.common.module.graduateExam.service.IGraduationsIntenSchoolService;
import com.egao.common.module.system.constants.CollegeMajorConstants;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.system.service.CollegeService;
import com.egao.common.module.system.service.UserService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("${api}")
public class CollegeGraduateExamController extends BaseController {

    @Autowired
    private IGraduateExamSituationService situationService;

    @Autowired
    private IGraduationsIntenMajorsService intenMajorsService;

    @Autowired
    private IGraduationsIntenSchoolService intenSchoolService;

    @Autowired
    private IGraduationUpdateTimeService graduationUpdateTimeService;

    @Autowired
    private UserService userService;




    @PreAuthorize("hasAuthority('college:graduationExam:personalList')")
    @ApiOperation("列表查询个人报名情况")
    @GetMapping("/college/graduationExam/personalList")
    public PageResult<GraduateExamSituationVo> personalSituationList(HttpServletRequest request){
        PageParam<GraduateExamSituation> param = new PageParam<>(request);
        User user = getLoginUser();
        List<String> collegeCodes = userService.getCollegeCodes(user, CollegeMajorConstants.MAJOR_XL_BK);
        if(CollectionUtil.isNotEmpty(collegeCodes)){
            param.put("collegeCodes", collegeCodes);
        }
        return  situationService.listPage(param);
    }

    @PreAuthorize("hasAuthority('college:graduationExam:read')")
    @ApiOperation("查询个人详情")
    @GetMapping("/college/graduationExam/read/{id}")
    public JsonResult read(@PathVariable("id") Integer id){
        return  situationService.read(id);
    }

    @PreAuthorize("hasAuthority('college:graduationExam:collegeList')")
    @ApiOperation("列表查询学院统计信息")
    @GetMapping("/college/graduationExam/collegeList")
    public PageResult<CollegeStatisticsVo> collegeList(HttpServletRequest request){
        PageParam<CollegeStatisticsVo> param = new PageParam<>(request);
        User user = getLoginUser();
        List<String> collegeCodes = userService.getCollegeCodes(user, CollegeMajorConstants.MAJOR_XL_BK);
        if(CollectionUtil.isNotEmpty(collegeCodes)){
            param.put("collegeCodes", collegeCodes);
        }
        return  situationService.getCollegeStatistics(param);
    }

}
