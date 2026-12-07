package com.egao.common.manage.student;

import com.egao.common.core.annotation.ApiPageParam;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.student.constants.StudentConstants;
import com.egao.common.module.student.constants.StudentSignConstants;
import com.egao.common.module.student.entity.*;
import com.egao.common.module.student.service.StudentBasicService;
import com.egao.common.module.student.service.StudentService;
import com.egao.common.module.student.service.StudentSignService;
import com.egao.common.module.student.service.StudentSignSetService;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.system.service.DictService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.elasticsearch.common.collect.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

/**
 * 学校基层
 * @author lsh
 */
@Api(tags = "学校基层")
@RestController
@RequestMapping("${api}")
public class StudentBasicController extends BaseController {

    @Autowired
    private StudentService studentService;
    @Autowired(required = false)
    private StudentBasicService studentBasicService;
    @Autowired
    private StudentSignService studentSignService;
    @Autowired
    private DictService dictService;
    @Autowired
    private StudentSignSetService studentSignSetService;

    private final String title = "学生基层就业填报管理";

    @PreAuthorize("hasAuthority('student')")
    @ApiOperation(value = "学生基层就业填报详情")
    @ApiPageParam
    @GetMapping("/student/basic/detail")
    public JsonResult activityPage(HttpServletRequest request) {
        Student student = studentService.getByUserId(getLoginUserId());

        if (student == null) {
            return JsonResult.error("没有找到学生数据");
        }
        StudentBasic studentBasic = studentBasicService.BasicDetails(student);
        boolean bool = false;
        String companyName = "";
        StudentSign stateValid = studentSignService.getStateValid(getLoginUserId());
        if (stateValid != null
                && StudentSignConstants.SIGN_STATE_SCHOOL_PASS.equals(stateValid.getSignState())
                && StudentSignConstants.DISPATCH_STATE_SCHOOL_PASS.equals(stateValid.getDispatchState())
                && (StudentSignConstants.SIGN_CATEGORY_XYJY.equals(stateValid.getSignCategory())
                || StudentSignConstants.SIGN_CATEGORY_ZZCY.equals(stateValid.getSignCategory())
                || StudentSignConstants.SIGN_CATEGORY_SX.equals(stateValid.getSignCategory()))
        ) {
            bool = true;
            if (StudentSignConstants.SIGN_CATEGORY_XYJY.equals(stateValid.getSignCategory())){
                companyName = stateValid.getDealSignCompanyName();
            }
            if (StudentSignConstants.SIGN_CATEGORY_ZZCY.equals(stateValid.getSignCategory())){
                companyName = stateValid.getVentureCompanyName();
            }
            if (StudentSignConstants.SIGN_CATEGORY_SX.equals(stateValid.getSignCategory())){
                String label = dictService.cacheLabel("dc_lqyxdm", stateValid.getStudySchoolName());
                companyName = label;
            }

        }

        StudentSignSet studentSignSet = studentSignSetService.get();
        return JsonResult.ok().setData(studentBasic)
                .put("bool", bool)
                .put("companyName",companyName)
                .put("basic", studentSignSet.getBasic())
                ;
    }

    @PreAuthorize("hasAuthority('student')")
    @ApiOperation(value = "学生基层新增")
    @ApiPageParam
    @PostMapping("/student/basic/save")
    public JsonResult basicSave(@RequestBody StudentBasic studentBasic) {
        if (studentBasic.getCityId() != null &&
                studentBasicService.validateCityBelonging(
                        studentBasic.getProvinceId(),
                        studentBasic.getCityId()
                )) {
        } else {
            return JsonResult.error("城市不属于该省份");
        }

        if (studentBasic.getProvinceId() != null) {
            Integer calculatedWesternFlag = Set.of(5,20,22,23,24,25,26,27,28,29,30,31)
                    .contains(studentBasic.getProvinceId()) ? 1 : 2;

            if (studentBasic.getWesternFlag() == null ||
                    !studentBasic.getWesternFlag().equals(calculatedWesternFlag)) {
                studentBasic.setWesternFlag(calculatedWesternFlag); // 强制覆盖
            }
        }

        studentBasic.setState("0");
        boolean save = studentBasicService.saveOrUpdate(studentBasic);
        return save ? JsonResult.ok() : JsonResult.error("保存失败");
    }

    // 获取所有省份
    @PreAuthorize("hasAuthority('student')")
    @ApiOperation(value = "获取所有省份")
    @GetMapping("/student/basic/region/provinces")
    public JsonResult getProvinces() {
        return JsonResult.ok().setData(studentBasicService.GetProvinces());
    }

    // 根据省份获取城市
    @PreAuthorize("hasAuthority('student')")
    @ApiOperation(value = "根据省份获取城市")
    @GetMapping("/student/basic/region/cities")
    public JsonResult getCities(@RequestParam Integer provinceId) {
        return JsonResult.ok().setData(studentBasicService.GetCitiesByProvince(provinceId));
    }

}
