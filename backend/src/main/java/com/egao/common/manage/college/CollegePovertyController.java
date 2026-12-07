package com.egao.common.manage.college;

import cn.hutool.core.util.StrUtil;
import com.egao.common.core.annotation.ApiPageParam;
import com.egao.common.core.annotation.OperLog;
import com.egao.common.core.exception.BusinessException;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.student.entity.StudentPoverty;
import com.egao.common.module.student.service.StudentPovertyService;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.system.service.MajorService;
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
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * 学院管理学生贫困信息
 * 涵精准帮扶和52县
 * @author lym
 */
@Api(tags = "学院管理学生贫困信息")
@RestController
@RequestMapping("${api}")
public class CollegePovertyController extends BaseController {

    @Autowired
    private StudentPovertyService studentPovertyService;
    @Autowired
    private MajorService majorService;
    @Autowired
    private UserService userService;

    private final String title = "学院学生贫困管理";

    @PreAuthorize("hasAuthority('college:poverty:list')")
    @OperLog(value = title, desc = "分页查询")
    @ApiOperation(value = "分页查询")
    @ApiPageParam
    @GetMapping("/college/poverty/page")
    public PageResult<StudentPoverty> page(HttpServletRequest request) {
        User loginUser = getLoginUser();

        if (StrUtil.isBlank(loginUser.getCollegeCode())) {
            throw new BusinessException("没有找到您的学院信息，请联系就业中心");
        }
        List<String> collegeCodes = userService.getCollegeCodes(loginUser, null);

        PageParam<StudentPoverty> pageParam = new PageParam<>(request);

        // 异常情况 没有找到类型必须条件 返回空数据
        if (StrUtil.isBlank(pageParam.getString("category"))) {
            return new PageResult<>();
        }

        pageParam.put("collegeCodes", collegeCodes);

        return new PageResult<>(studentPovertyService.listPage(pageParam), pageParam.getTotal());
    }

    @PreAuthorize("hasAuthority('college:poverty:list')")
    @ApiOperation(value = "当前用户所属学院专业集合")
    @GetMapping("/college/poverty/majors")
    public JsonResult majors() {
        return JsonResult.ok().setData(majorService.listAll(getLoginUser().getCollegeCode(), null));
    }

    @PreAuthorize("hasAuthority('college:poverty:detail')")
    @OperLog(value = title, desc = "查看详情")
    @ApiOperation(value = "查看详情")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "主键ID", required = true, dataType = "Integer")
    })
    @GetMapping("/college/poverty/detail")
    public JsonResult detail(Integer id) {
        return studentPovertyService.detail(id);
    }

    @PreAuthorize("hasAuthority('college:poverty:update')")
    @OperLog(value = title, desc = "保存信息", result = true)
    @ApiOperation(value = "保存信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "studentPoverty", value = "studentPoverty", required = true, dataType = "StudentPoverty")
    })
//    @PutMapping("/college/poverty/submit")
    @PutMapping("/college/poverty/save")
    public JsonResult pickDispatchHiredWay(@RequestBody StudentPoverty studentPoverty) {
        return studentPovertyService.updateStudentPoverty(studentPoverty, getLoginUserId());
    }

    @PreAuthorize("hasAuthority('college:poverty:update')")
    @OperLog(value = title, desc = "提交信息", result = true)
    @ApiOperation(value = "提交信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "studentPoverty", value = "studentPoverty", required = true, dataType = "StudentPoverty")
    })
    @PutMapping("/college/poverty/submit")
    public JsonResult submitStudentPoverty(@RequestBody StudentPoverty studentPoverty) {
        return studentPovertyService.submitStudentPoverty(studentPoverty, getLoginUserId());
    }

    @PreAuthorize("hasAuthority('college:poverty:import')")
    @OperLog(value = title, desc = "导入", result = true)
    @ApiOperation("导入")
    @Transactional
    @PostMapping("/college/poverty/import")
    public JsonResult importBatch(MultipartFile file, String category) {
        return studentPovertyService.importExcel(file, category, getLoginUserId());
    }

    @PreAuthorize("hasAuthority('college:poverty:export')")
    @OperLog(value = title, desc = "导出")
    @ApiOperation(value = "导出")
    @GetMapping("/college/poverty/export")
    public void export(HttpServletRequest request, HttpServletResponse response) {
        User user = getLoginUser();

        if (StrUtil.isBlank(user.getCollegeCode())) {
            throw new BusinessException("没有找到您的学院信息，请联系就业中心");
        }
        Map<String, Object> pageParam = new PageParam<>(request).getNoPageParam();

        List<String> collegeCodes = userService.getCollegeCodes(user, null);
        Map<String,Object> pageData = (Map<String,Object>) pageParam.get("pageData");
        pageData.put("collegeCodes", collegeCodes);
        studentPovertyService.exportExcel(pageParam, response);
    }
}
