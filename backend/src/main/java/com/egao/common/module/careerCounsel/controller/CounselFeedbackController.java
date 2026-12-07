package com.egao.common.module.careerCounsel.controller;

import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.careerCounsel.entity.CounselFeedback;
import com.egao.common.module.careerCounsel.service.ICounselFeedbackService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;

/**
 *  控制器
 *
 * @author cj
 */
@Api(tags = "管理")
@RestController
@RequestMapping("${api}")
public class CounselFeedbackController extends BaseController {

    private ICounselFeedbackService counselFeedbackService;

    @Autowired
    public CounselFeedbackController(ICounselFeedbackService counselFeedbackService){
        this.counselFeedbackService = counselFeedbackService;
    }

    @PreAuthorize("hasAuthority('teacher:career:get')")
    @ApiOperation("根据counselRecordId查询单个")
    @GetMapping("/counselFeedback/get/{counselRecordId}")
    public JsonResult read(@PathVariable("counselRecordId") Integer counselRecordId) {
        return counselFeedbackService.read(counselRecordId);
    }

    @PreAuthorize("hasAuthority('teacher:career:delete')")
    @ApiOperation("根据counselRecordIds删除")
    @GetMapping("/counselFeedback/delete/{counselRecordIds}")
    public JsonResult delete(@PathVariable("counselRecordIds") Integer[] counselRecordIds) {
        return counselFeedbackService.delete(counselRecordIds);
    }

}