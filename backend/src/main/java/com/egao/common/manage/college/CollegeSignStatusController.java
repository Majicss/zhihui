package com.egao.common.manage.college;

import cn.hutool.core.util.StrUtil;
import com.egao.common.core.annotation.ApiPageParam;
import com.egao.common.core.annotation.OperLog;
import com.egao.common.core.exception.BusinessException;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.student.entity.vo.StudentSignStatusVO;
import com.egao.common.module.student.service.StudentService;
import com.egao.common.module.system.constants.DictConstants;
import com.egao.common.module.system.constants.UserConstants;
import com.egao.common.module.system.entity.Dict;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.system.service.DictService;
import com.egao.common.module.system.service.MajorService;
import com.egao.common.module.system.service.QsSchoolService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 学院就业状态管理
 * @author lym
 */
@Api(tags = "学院就业状态管理")
@RestController
@RequestMapping("${api}")
public class CollegeSignStatusController extends BaseController {

    @Autowired
    private StudentService studentService;
    @Autowired
    private MajorService majorService;
    @Autowired
    private DictService dictService;
    @Autowired
    private QsSchoolService qsSchoolService;

    private final String title = "学院就业状态管理";

    @PreAuthorize("hasAuthority('college:status:list')")
    @OperLog(value = title, desc = "分页查询就业状态")
    @ApiOperation(value = "分页查询就业状态")
    @ApiPageParam
    @GetMapping("/college/status/page")
    public PageResult<StudentSignStatusVO> page(HttpServletRequest request) {
        User loginUser = getLoginUser();

        if (StrUtil.isBlank(loginUser.getCollegeCode())) {
            throw new BusinessException("没有找到您的学院信息，请联系就业中心");
        }

        PageParam<StudentSignStatusVO> pageParam = new PageParam<>(request);

        String degree = UserConstants.DEGREE_SCOPE_ALL.equals(loginUser.getDegreeScope()) ? null : loginUser.getDegreeScope();
        pageParam.put("degree", degree);
        pageParam.put("collegeCode", loginUser.getCollegeCode());

        if (UserConstants.STUDENT_SCOPE_PART.equals(loginUser.getStudentScope())) {
            pageParam.put("collegeUserId", loginUser.getUserId());
        }

        return new PageResult<>(studentService.listSignStatusPage(pageParam), pageParam.getTotal());
    }

    @PreAuthorize("hasAuthority('college:status:list')")
    @ApiOperation(value = "查询学院专业")
    @GetMapping("/college/status/majors")
    public JsonResult majors() {
        return JsonResult.ok().setData(majorService.listAll(getLoginUser().getCollegeCode(), null));
    }

    @PreAuthorize("hasAuthority('college:status:list')")
    @ApiOperation(value = "查询就业状态字典")
    @GetMapping("/college/status/dict")
    public JsonResult dicts() {
        Map<String, List<Dict>> map = new HashMap<>();
        map.put("signStatus", dictService.cacheList(DictConstants.SIGN_STATUS));
        map.put("companyIndustry", dictService.cacheList(DictConstants.COMPANY_INDUSTRY));
        map.put("dcLqyxdm", dictService.cacheList(DictConstants.TYPE_DC_LQYXDM));
        return JsonResult.ok().setData(map);
    }

    @PreAuthorize("hasAuthority('college:status:list')")
    @ApiOperation(value = "洲国家学校级联数据")
    @GetMapping("/college/status/qs")
    public JsonResult qs() {
        return qsSchoolService.treeAll();
    }

    @PreAuthorize("hasAuthority('college:status:list')")
    @OperLog(value = title, desc = "更新学生就业状态", result = true)
    @ApiOperation(value = "更新学生就业状态")
    @PutMapping("/college/status/update")
    public JsonResult update(@RequestBody StudentSignStatusVO studentSignStatusVO) {
        if (StrUtil.isBlank(studentSignStatusVO.getSignStatusLabel())) {
            return JsonResult.error("请选择就业状态");
        }

        return studentService.updateStatus(studentSignStatusVO, getLoginUserId());
    }

    @PreAuthorize("hasAuthority('college:status:list')")
    @OperLog(value = title, desc = "导出")
    @ApiOperation(value = "导出")
    @GetMapping("/college/status/export")
    public void export(HttpServletRequest request, HttpServletResponse response) {
        User loginUser = getLoginUser();

        PageParam<StudentSignStatusVO> pageParam = new PageParam<>(request);

        String degree = UserConstants.DEGREE_SCOPE_ALL.equals(loginUser.getDegreeScope()) ? null : loginUser.getDegreeScope();
        pageParam.put("degree", degree);
        pageParam.put("collegeCode", loginUser.getCollegeCode());

        if (UserConstants.STUDENT_SCOPE_PART.equals(loginUser.getStudentScope())) {
            pageParam.put("collegeUserId", loginUser.getUserId());
        }

        // 导出不好返回异常，如参数不正确直接给一个不可能出数据的参数
        if (StrUtil.isBlank(loginUser.getCollegeCode())) {
            pageParam.put("collegeCode", "ABC");
        }

        // 取全部设置一个一定超出的长度
        pageParam.setSize(20000);
        List<StudentSignStatusVO> list = studentService.listSignStatusPage(pageParam);
        studentService.exportStatusExcel(list, response);
    }

}
