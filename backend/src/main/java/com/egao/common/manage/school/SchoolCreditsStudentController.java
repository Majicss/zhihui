package com.egao.common.manage.school;

import com.egao.common.core.annotation.OperLog;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.credits.entity.CreditsStudent;
import com.egao.common.module.credits.service.CreditsStudentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

/**
 * @author lym
 * @date 2022/1/21 14:21
 */
@Api(tags = "学生学分管理")
@RestController
@RequestMapping("${api}")
public class SchoolCreditsStudentController extends BaseController {

    @Autowired
    private CreditsStudentService creditsStudentService;

    @PreAuthorize("hasAuthority('school:credits:list')")
    @ApiOperation("分页查询")
    @OperLog(value = "学生学分管理", desc = "分页查询")
    @GetMapping("/school/credits-student/page")
    public PageResult<CreditsStudent> page(HttpServletRequest request) {
        PageParam<CreditsStudent> pageParam = new PageParam<>(request);
        return new PageResult<>(creditsStudentService.listPage(pageParam), pageParam.getTotal());
    }
}
