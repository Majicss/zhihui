package com.egao.common.manage.student;

import com.egao.common.core.annotation.OperLog;
import com.egao.common.core.exception.BusinessException;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.dispatch.entity.Dispatch;
import com.egao.common.module.dispatch.service.DispatchService;
import com.egao.common.module.student.entity.Student;
import com.egao.common.module.student.service.StudentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

/**
 * 派遣信息(学生)
 * @author pyx
 * @Date 2021/6/25
 */
@Api(tags = "学生派遣信息")
@RestController
@RequestMapping("${api}")
public class StudentDispatchController extends BaseController {
    @Autowired
    private DispatchService dispatchService;
    @Autowired
    private StudentService studentService;

    @PreAuthorize("hasAuthority('student')")
    @ApiOperation("分页查询派遣信息")
    @OperLog(value = "分页查询派遣信息", desc = "学生")
    @GetMapping("/student/dispatch/page")
    public PageResult<Dispatch> page(HttpServletRequest request) {
        Student student = studentService.getByUserId(getLoginUserId());
        if (student == null) {
            throw new BusinessException("学生不存在");
        }

        PageParam<Dispatch> pageParam = new PageParam<>(request);
        pageParam.put("studentId", student.getId());
        pageParam.setDefaultOrder(null, new String[]{"create_time"});
        return new PageResult<>(dispatchService.listPage(pageParam),pageParam.getTotal());
    }
}
