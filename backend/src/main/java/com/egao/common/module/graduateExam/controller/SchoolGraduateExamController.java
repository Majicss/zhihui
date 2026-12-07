package com.egao.common.module.graduateExam.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.graduateExam.entity.GraduateExamSituation;
import com.egao.common.module.graduateExam.entity.GraduationUpdateTime;
import com.egao.common.module.graduateExam.entity.vo.CollegeStatisticsVo;
import com.egao.common.module.graduateExam.entity.vo.GraduateExamSituationVo;
import com.egao.common.module.graduateExam.service.IGraduateExamSituationService;
import com.egao.common.module.graduateExam.service.IGraduationUpdateTimeService;
import com.egao.common.module.graduateExam.service.IGraduationsIntenMajorsService;
import com.egao.common.module.graduateExam.service.IGraduationsIntenSchoolService;
import com.egao.common.module.system.service.YearService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Date;

@RestController
@RequestMapping("${api}")
public class SchoolGraduateExamController extends BaseController {

    @Autowired
    private IGraduateExamSituationService situationService;

    @Autowired
    private IGraduationsIntenMajorsService intenMajorsService;

    @Autowired
    private IGraduationsIntenSchoolService intenSchoolService;

    @Autowired
    private IGraduationUpdateTimeService graduationUpdateTimeService;

    @Autowired
    private YearService yearService;


    @PreAuthorize("hasAuthority('school:graduationExam:collegeList')")
    @ApiOperation("列表查询学院统计信息")
    @GetMapping("/school/graduationExam/collegeList")
    public PageResult<CollegeStatisticsVo> collegeList(HttpServletRequest request){
        PageParam<CollegeStatisticsVo> param = new PageParam<>(request);
        return situationService.getCollegeStatistics(param);
    }

    @PreAuthorize("hasAuthority('school:graduationExam:personalList')")
    @ApiOperation("列表查询个人报名情况")
    @GetMapping("/school/graduationExam/personalList")
    public PageResult<GraduateExamSituationVo> personalSituationList(HttpServletRequest request){
        PageParam<GraduateExamSituation> param = new PageParam<>(request);
        return situationService.listPage(param);
    }


    @PreAuthorize("hasAuthority('school:graduationsIntenMajors:import-file')")
    @ApiOperation("导入专业代码")
    @PostMapping("/school/graduationsIntenMajors/import-file")
    public JsonResult importFile(MultipartFile file){
        return  intenMajorsService.importFile(file);
    }

    @PreAuthorize("hasAuthority('school:graduationsIntenMajors:export-template')")
    @ApiOperation("导入专业代码模版(导出模块)")
    @GetMapping("/school/graduationsIntenMajors/export-template")
    public void exportTemplate(HttpServletResponse response){
        intenMajorsService.exportTemplate(response);
    }



    @PreAuthorize("hasAuthority('school:graduationsIntenSchool:import-file')")
    @ApiOperation("导入学校代码")
    @PostMapping("/school/graduationsIntenSchool/import-file")
    public JsonResult importSchoolFile(MultipartFile file){
        return  intenSchoolService.importFile(file);
    }

    @PreAuthorize("hasAuthority('school:graduationsIntenSchool:export-template')")
    @ApiOperation("导入学校代码模版(导出模块)")
    @GetMapping("/school/graduationsIntenSchool/export-template")
    public void exportSchoolTemplate(HttpServletResponse response){
        intenSchoolService.exportTemplate(response);
    }


    @PreAuthorize("hasAuthority('school:graduationUpdate:list')")
    @ApiOperation("查询所有时间段")
    @GetMapping("/school/graduationUpdate/list")
    public JsonResult list(){
        return  graduationUpdateTimeService.listAll();
    }

    @PreAuthorize("hasAuthority('school:graduationUpdate:add')")
    @ApiOperation("新增时间段")
    @PostMapping("/school/graduationUpdate/add")
    public JsonResult add(@RequestBody GraduationUpdateTime model){
        if (model == null) {
            throw new ParameterException("参数对象为空");
        }
        if(model.getYearId() == null || yearService.getYear(model.getYearId()) == null){
            throw new ParameterException("年份数据为空或者未定义该年份。");
        }
        if (graduationUpdateTimeService.getOne(new LambdaQueryWrapper<GraduationUpdateTime>()
                .eq(GraduationUpdateTime::getStage, model.getStage())
                .eq(GraduationUpdateTime::getYearId, model.getYearId())) != null) {
            throw new ParameterException("此时间段已存在");
        }
        model.setCreateTime(new Date());
        model.setUpdateTime(new Date());
        graduationUpdateTimeService.save(model);
        return  JsonResult.ok("时间段添加成功");
    }

    @PreAuthorize("hasAuthority('school:graduationUpdate:update')")
    @ApiOperation("更改时间段")
    @PostMapping("/school/graduationUpdate/update")
    public JsonResult update(@RequestBody GraduationUpdateTime model){
        if (model == null) {
            throw new ParameterException("参数对象为空");
        }
        if (model.getId() == null) {
            throw new ParameterException("参数对象id为空");
        }

        if (graduationUpdateTimeService.getOne(new LambdaQueryWrapper<GraduationUpdateTime>()
                .eq(GraduationUpdateTime::getStage, model.getStage())
                .eq(GraduationUpdateTime::getYearId, model.getYearId())
                .ne(GraduationUpdateTime::getId, model.getId()))
                != null)
        {
            throw new ParameterException("此阶段已存在");
        }
        model.setYearId(null);

        model.setUpdateTime(new Date());
        graduationUpdateTimeService.updateById(model);
        return  JsonResult.ok("已修改时间段");
    }

    @PreAuthorize("hasAuthority('school:graduationUpdate:del')")
    @ApiOperation("删除时间段")
    @GetMapping("/school/graduationUpdate/del/{ids}")
    public JsonResult del(@PathVariable("ids") Integer[] ids) {
        return graduationUpdateTimeService.delete(ids);
    }

    @PreAuthorize("hasAuthority('school:graduationExam:export')")
    @ApiOperation("导出考研统计情况")
    @GetMapping("/school/graduationExam/export/{yearId}")
    public void export(@PathVariable("yearId") int yearId, HttpServletResponse response) throws IOException {
        situationService.export(yearId, response);
    }
}
