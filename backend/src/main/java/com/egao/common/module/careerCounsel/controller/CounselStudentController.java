package com.egao.common.module.careerCounsel.controller;

import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.careerCounsel.entity.CounselFeedback;
import com.egao.common.module.careerCounsel.entity.CounselRecord;
import com.egao.common.module.careerCounsel.entity.CounselStudentInfo;
import com.egao.common.module.careerCounsel.entity.vo.ReserveParam;
import com.egao.common.module.careerCounsel.entity.vo.UpdateParam;
import com.egao.common.module.careerCounsel.service.ICounselFeedbackService;
import com.egao.common.module.careerCounsel.service.ICounselInfoService;
import com.egao.common.module.careerCounsel.service.ICounselRecordService;
import com.egao.common.module.careerCounsel.service.ICounselStudentInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

/**
 *  控制器
 *
 * @author ly
 */
@Api(tags = "管理")
@RestController
@RequestMapping("${api}")
public class CounselStudentController extends BaseController {

    private ICounselInfoService counselInfoService;
    private ICounselStudentInfoService counselStudentInfoService;
    private ICounselRecordService counselRecordService;
    private ICounselFeedbackService counselFeedbackService;

    @Autowired
    public CounselStudentController(ICounselInfoService counselInfoService, ICounselStudentInfoService counselStudentInfoService, ICounselRecordService counselRecordService, ICounselFeedbackService counselFeedbackService){
        this.counselInfoService = counselInfoService;
        this.counselStudentInfoService = counselStudentInfoService;
        this.counselRecordService = counselRecordService;
        this.counselFeedbackService = counselFeedbackService;
    }

    @PreAuthorize("hasAuthority('student:career:guide')")
    @ApiOperation("基础信息展现")
    @GetMapping("/counselStudent/my")
    public JsonResult read() {
        return counselStudentInfoService.read();
    }

    @PreAuthorize("hasAuthority('student:career:guide')")
    @ApiOperation("就业中心及学院可预约咨询信息展现")
    @GetMapping("/counselStudent/counselInfo")
    public JsonResult showCounselInfo(String date, String collegeCode){
        return counselInfoService.readCounsel(date,collegeCode);
    }

    @PreAuthorize("hasAuthority('student:career:guide')")
    @ApiOperation("预约咨询")
    @PostMapping("/counselStudent/reserve")
    public JsonResult reserve(@RequestBody ReserveParam params) {
        return counselRecordService.add(params);
    }

    @PreAuthorize("hasAuthority('student:career:guide')")
    @ApiOperation("咨询记录列表")
    @GetMapping("/counselStudent/list")
    public PageResult<CounselRecord> list(HttpServletRequest request) {
        PageParam<CounselRecord> pageParam = new PageParam<>(request);
        return counselRecordService.list(pageParam);
    }

    @PreAuthorize("hasAuthority('student:career:guide')")
    @ApiOperation("取消预约")
    @PutMapping("/counselStudent/cancel/{id}")
    public JsonResult cancel(@PathVariable("id") Integer id) {
        return counselRecordService.cancelCounsel(id);
    }

    @PreAuthorize("hasAuthority('student:career:guide')")
    @ApiOperation("查询单个预约信息")
    @GetMapping("/counselStudent/read/{id}")
    public JsonResult read(@PathVariable("id") Integer id) {
        return counselRecordService.read(id);
    }

    @PreAuthorize("hasAuthority('student:career:guide')")
    @ApiOperation("修改预约信息")
    @PostMapping("/counselStudent/update")
    public JsonResult update(@RequestBody UpdateParam params) {
        return counselRecordService.updateCounsel(params);
    }

    @Transactional
    @PreAuthorize("hasAuthority('student:career:guide')")
    @ApiOperation("评价咨询")
    @PostMapping("/counselStudent/feedback")
    public JsonResult feedback(@RequestBody CounselFeedback model) {
        return counselFeedbackService.add(model);
    }
}