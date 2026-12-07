package com.egao.common.manage.school;

import com.egao.common.core.annotation.ApiPageParam;
import com.egao.common.core.annotation.OperLog;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.company.service.CompanyService;
import com.egao.common.module.cooperative.constants.CooperativeProjectConstants;
import com.egao.common.module.cooperative.entity.CooperativeProject;
import com.egao.common.module.cooperative.entity.CooperativeProjectActivity;
import com.egao.common.module.cooperative.entity.CooperativeProjectActivityStudent;
import com.egao.common.module.cooperative.entity.CooperativeProjectRecord;
import com.egao.common.module.cooperative.entity.vo.CooperativeProjectActivityListVO;
import com.egao.common.module.cooperative.entity.vo.CooperativeProjectActivityStudentListVO;
import com.egao.common.module.cooperative.entity.vo.CooperativeProjectListVO;
import com.egao.common.module.cooperative.entity.vo.CooperativeProjectRecordListVO;
import com.egao.common.module.cooperative.service.CooperativeProjectActivityService;
import com.egao.common.module.cooperative.service.CooperativeProjectActivityStudentService;
import com.egao.common.module.cooperative.service.CooperativeProjectRecordService;
import com.egao.common.module.cooperative.service.CooperativeProjectService;
import com.egao.common.module.system.service.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;

/**
 * 产教融合 校级项目管理
 * @author root
 */
@Api(tags = "产教融合 校级管理")
@RestController
@RequestMapping("${api}")
public class SchoolCooperativeController  extends BaseController {

    @Autowired
    private CooperativeProjectService cooperativeProjectService;
    @Autowired
    private CooperativeProjectActivityService cooperativeProjectActivityService;
    @Autowired
    private CooperativeProjectActivityStudentService cooperativeProjectActivityStudentService;
    @Autowired
    private CooperativeProjectRecordService cooperativeProjectRecordService;
    @Autowired
    private CompanyService companyService;
    @Autowired
    private UserService userService;

    private final static String title = "校级产教融合";

    @PreAuthorize("hasAuthority('school:cooperative:list')")
    @ApiOperation(value = "产教融合校级项目列表")
    @ApiPageParam
    @GetMapping("/school/cooperative/page")
    public PageResult<CooperativeProjectListVO> page(HttpServletRequest request) {
        PageParam<CooperativeProject> pageParam = new PageParam<>(request);
        return new PageResult<>(cooperativeProjectService.listPage(pageParam), pageParam.getTotal());
    }

    @PreAuthorize("hasAuthority('school:cooperative:list')")
    @ApiOperation(value = "产教融合单位")
    @GetMapping("/school/cooperative/company")
    public JsonResult company() {
        return JsonResult.ok().setData(companyService.listCooperative());
    }

    @PreAuthorize("hasAuthority('school:cooperative:list')")
    @ApiOperation(value = "产教融合导师")
    @GetMapping("/school/cooperative/teacher")
    public JsonResult teacher() {
        return JsonResult.ok().setData(userService.listCooperative());
    }

    @PreAuthorize("hasAuthority('school:cooperative:detail')")
    @ApiOperation(value = "产教融合项目详情")
    @GetMapping("/school/cooperative/detail")
    public JsonResult detail(Integer id) {
        return JsonResult.ok().setData(cooperativeProjectService.detail(id, CooperativeProjectConstants.RR_SCHOOL));
    }

    @PreAuthorize("hasAuthority('school:cooperative:save')")
    @OperLog(value = title, desc = "添加项目", result = true)
    @ApiOperation(value = "添加项目")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "CooperativeProject", value = "CooperativeProject", required = true, dataType = "CooperativeProject")
    })
    @PostMapping("/school/cooperative/save")
    public JsonResult save(@RequestBody CooperativeProject cooperativeProject) {
        return cooperativeProjectService.addCooperativeProject(cooperativeProject);
    }

    @PreAuthorize("hasAuthority('school:cooperative:update')")
    @OperLog(value = title, desc = "修改项目", result = true)
    @ApiOperation(value = "修改项目")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "CooperativeProject", value = "CooperativeProject", required = true, dataType = "CooperativeProject")
    })
    @PutMapping("/school/cooperative/update")
    public JsonResult update(@RequestBody CooperativeProject cooperativeProject) {
        return cooperativeProjectService.updateCooperativeProject(cooperativeProject);
    }

    @PreAuthorize("hasAuthority('school:cooperative:delete')")
    @OperLog(value = title, desc = "修改项目", result = true)
    @ApiOperation(value = "删除项目")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "CooperativeProject", value = "CooperativeProject", required = true, dataType = "CooperativeProject")
    })
    @PutMapping("/school/cooperative/delete")
    public JsonResult delete(@RequestBody CooperativeProject cooperativeProject) {
        return cooperativeProjectService.deleteCooperativeProject(cooperativeProject.getId());
    }

    @PreAuthorize("hasAuthority('school:cooperative:detail')")
    @ApiOperation(value = "产教融合校级项目活动列表")
    @ApiPageParam
    @GetMapping("/school/cooperative/activity-page")
    public PageResult<CooperativeProjectActivityListVO> activityPage(HttpServletRequest request) {
        PageParam<CooperativeProjectActivity> pageParam = new PageParam<>(request);
        return new PageResult<>(cooperativeProjectActivityService.listPageActivity(pageParam), pageParam.getTotal());
    }

    @PreAuthorize("hasAuthority('school:cooperative:detail')")
    @ApiOperation(value = "产教融合校级项目风采列表")
    @ApiPageParam
    @GetMapping("/school/cooperative/shine-page")
    public PageResult<CooperativeProjectActivityListVO> shinePage(HttpServletRequest request) {
        PageParam<CooperativeProjectActivity> pageParam = new PageParam<>(request);
        return new PageResult<>(cooperativeProjectActivityService.listPageShine(pageParam), pageParam.getTotal());
    }

    @PreAuthorize("hasAuthority('school:cooperative:detail')")
    @ApiOperation(value = "产教融合校级项目工作动态列表")
    @ApiPageParam
    @GetMapping("/school/cooperative/dynamic-page")
    public PageResult<CooperativeProjectActivityListVO> dynamicPage(HttpServletRequest request) {
        PageParam<CooperativeProjectActivity> pageParam = new PageParam<>(request);
        return new PageResult<>(cooperativeProjectActivityService.listPageDynamic(pageParam), pageParam.getTotal());
    }

    @PreAuthorize("hasAuthority('school:cooperative:detail')")
    @ApiOperation(value = "产教融合校级项目项目记录列表")
    @ApiPageParam
    @GetMapping("/school/cooperative/record-page")
    public PageResult<CooperativeProjectRecordListVO> recordPage(HttpServletRequest request) {
        PageParam<CooperativeProjectRecord> pageParam = new PageParam<>(request);
        return new PageResult<>(cooperativeProjectRecordService.listPage(pageParam), pageParam.getTotal());
    }

    @PreAuthorize("hasAuthority('school:cooperative:detail')")
    @ApiOperation(value = "产教融合校级项目活动详情")
    @ApiPageParam
    @GetMapping("/school/cooperative/activity-detail")
    public JsonResult activityDetail(Integer id) {
        return JsonResult.ok().setData(cooperativeProjectActivityService.detail(id, CooperativeProjectConstants.RR_SCHOOL));
    }

    @PreAuthorize("hasAuthority('school:cooperative:update')")
    @OperLog(value = title, desc = "活动审核", result = true)
    @ApiOperation(value = "活动审核")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "CooperativeProject", value = "CooperativeProject", required = true, dataType = "CooperativeProject")
    })
    @PutMapping("/school/cooperative/activity-audit")
    public JsonResult activityAudit(@RequestBody CooperativeProjectActivity cooperativeProjectActivity) {
        return cooperativeProjectActivityService.audit(cooperativeProjectActivity);
    }

    @PreAuthorize("hasAuthority('school:cooperative:delete')")
    @OperLog(value = title, desc = "删除活动", result = true)
    @ApiOperation(value = "删除活动")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "CooperativeProjectActivity", value = "CooperativeProjectActivity", required = true, dataType = "CooperativeProjectActivity")
    })
    @PutMapping("/school/cooperative/delete-activity")
    public JsonResult delete(@RequestBody CooperativeProjectActivity cooperativeProjectActivity) {
        return cooperativeProjectActivityService.deleteCooperativeProjectActivity(cooperativeProjectActivity.getId(), CooperativeProjectConstants.RR_SCHOOL);
    }

    @PreAuthorize("hasAuthority('school:cooperative:detail')")
    @ApiOperation(value = "产教融合校级学生报名列表")
    @ApiPageParam
    @GetMapping("/school/cooperative/student-page")
    public PageResult<CooperativeProjectActivityStudentListVO> studentPage(HttpServletRequest request) {
        PageParam<CooperativeProjectActivityStudent> pageParam = new PageParam<>(request);
        return new PageResult<>(cooperativeProjectActivityStudentService.listPage(pageParam), pageParam.getTotal());
    }

    @PreAuthorize("hasAuthority('school:cooperative:detail')")
    @OperLog(value = title, desc = "签到导入", result = true)
    @ApiOperation("签到导入")
    @Transactional
    @PostMapping("/school/cooperative/import")
    public JsonResult importStudent(MultipartFile file, Integer id) {
        return cooperativeProjectActivityStudentService.importStudent(file, id);
    }

}
