package com.egao.common.module.student.controller;

import com.egao.common.core.annotation.OperLog;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.student.entity.Student;
import com.egao.common.module.student.entity.vo.StudentVo;
import com.egao.common.module.student.service.StudentService;
import com.egao.common.module.system.entity.College;
import com.egao.common.module.system.entity.Major;
import com.egao.common.module.system.service.CollegeService;
import com.egao.common.module.system.service.MajorService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 控制器
 *
 * @author shu
 */
@Api(tags = "管理")
@RestController
@RequestMapping("${api}")
public class StudentController extends BaseController {

    private StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    private final String title = "学生管理";

    @PreAuthorize("hasAuthority('student')")
    @OperLog(value = title, desc = "学生详情")
    @ApiOperation("查询详情")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Integer")
    })
    @GetMapping("/student/info/detail")
    public JsonResult detail() {
        return studentService.detailStudent(getLoginUserId());
    }

    @PreAuthorize("hasAuthority('student')")
    @OperLog(value = title, desc = "修改学生信息资料")
    @ApiOperation(value = "修改学生信息资料", notes = "修改学生信息资料")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "studentVo", value = "studentVo", required = true, dataType = "studentVo")
    })
    @PostMapping("/student/info/update")
    public JsonResult update(@RequestBody StudentVo studentVo) {
        return studentService.updateStudent(studentVo);
    }

}
