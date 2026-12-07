package com.egao.common.module.employRecord.controller;

import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.employRecord.entity.EmployRecordParam;
import com.egao.common.module.employRecord.entity.EmployRecordVO;
import com.egao.common.module.employRecord.entity.EmploymentRecord;
import com.egao.common.module.employRecord.service.IEmploymentRecordService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;

/**
 * 学生就业台账表 控制器
 *
 * @author Athrun
 */
@Api(tags = "学生就业台账表管理")
@RestController
@RequestMapping("${api}")
public class EmploymentRecordController extends BaseController {

    private IEmploymentRecordService employmentRecordService;

    @Autowired
    public EmploymentRecordController(IEmploymentRecordService employmentRecordService){
        this.employmentRecordService = employmentRecordService;
    }

    @PreAuthorize("hasAuthority('employRecord:list:school')")
    @ApiOperation("查询列表学生就业台账表-学校")
    @GetMapping("/employmentRecord/school/list")
    public PageResult<EmployRecordVO> listAdmin(HttpServletRequest request) {
        PageParam<EmployRecordVO> pageParam = new PageParam<>(request);
        return employmentRecordService.listAdmin(pageParam);
    }


    @PreAuthorize("hasAuthority('employRecord:list:college')")
    @ApiOperation("查询列表学生就业台账表-学院")
    @GetMapping("/employmentRecord/college/list")
    public PageResult<EmployRecordVO> listCollege(HttpServletRequest request) {
        PageParam<EmployRecordVO> pageParam = new PageParam<>(request);
        return employmentRecordService.listCollege(pageParam);
    }

    @PreAuthorize("hasAuthority('employRecord:list:school')")
    @ApiOperation("导出学生就业台账表-学校")
    @PostMapping("/employmentRecord/school/export")
    public JsonResult exportSchool(@RequestBody EmployRecordParam param) {
        return employmentRecordService.exportSchool(param);
    }

    @PreAuthorize("hasAuthority('employRecord:list:school')")
    @ApiOperation("导出学生就业台账表-学院")
    @PostMapping("/employmentRecord/college/export")
    public JsonResult exportCollege(@RequestBody EmployRecordParam param) {
        return employmentRecordService.exportCollege(param);
    }

//    @PreAuthorize("hasAuthority('school:statistics:inten')")
//    @ApiOperation("查询列表学生就业台账表")
//    @GetMapping("/employmentRecord/list")
//    public PageResult<EmploymentRecord> list(HttpServletRequest request) {
//        PageParam<EmploymentRecord> pageParam = new PageParam<>(request);
//        return employmentRecordService.list(pageParam);
//    }

    @PreAuthorize("hasAuthority('employRecord:my')")
    @ApiOperation("查询当前学生就业台账表")
    @GetMapping("/employmentRecord/my")
    public JsonResult read() {
        return employmentRecordService.read();
    }

    @PreAuthorize("hasAuthority('employRecord:read')")
    @ApiOperation("查询单个学生就业台账表")
    @GetMapping("/employmentRecord/read/{id}")
    public JsonResult read(@PathVariable("id") Integer id) {
        return employmentRecordService.read(id);
    }

//    @ApiOperation("添加学生就业台账表")
//    @PostMapping("/employmentRecord/add")
//    public JsonResult add(@RequestBody EmploymentRecord model) {
//    return employmentRecordService.add(model);
//    }

    @PreAuthorize("hasAuthority('employRecord:update')")
    @ApiOperation("修改学生就业台账表")
    @PostMapping("/employmentRecord/update")
    public JsonResult update(@RequestBody EmploymentRecord model) {
    return employmentRecordService.update(model);
    }

//    @ApiOperation("删除学生就业台账表")
//    @GetMapping("/employmentRecord/delete/{ids}")
//    public JsonResult delete(@PathVariable("ids") Integer[] ids) {
//        return employmentRecordService.delete(ids);
//    }

}