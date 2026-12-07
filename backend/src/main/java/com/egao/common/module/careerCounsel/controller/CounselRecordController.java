package com.egao.common.module.careerCounsel.controller;

import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.careerCounsel.entity.CounselRecord;
import com.egao.common.module.careerCounsel.entity.vo.CounselRecordVo;
import com.egao.common.module.careerCounsel.service.ICounselRecordService;
import com.egao.common.module.recommendation.entity.vo.RecommendationAuditParam;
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
public class CounselRecordController extends BaseController {

    private ICounselRecordService counselRecordService;

    @Autowired
    public CounselRecordController(ICounselRecordService counselRecordService){
        this.counselRecordService = counselRecordService;
    }

    @PreAuthorize("hasAuthority('teacher:career:list')")
    @ApiOperation("查询列表")
    @GetMapping("/counselRecord/listpage")
    public PageResult<CounselRecordVo> list(HttpServletRequest request) {
        PageParam<CounselRecord> pageParam = new PageParam<>(request);
        return counselRecordService.listPage(pageParam);
    }

    @PreAuthorize("hasAuthority('teacher:career:get')")
    @ApiOperation("查询单个")
    @GetMapping("/counselRecord/get/{id}")
    public JsonResult read(@PathVariable("id") Integer id) {
        return counselRecordService.read(id);
    }

    @PreAuthorize("hasAuthority('teacher:career:delete')")
    @ApiOperation("删除")
    @GetMapping("/counselRecord/delete/{ids}")
    public JsonResult delete(@PathVariable("ids") Integer[] ids) {
        return counselRecordService.delete(ids);
    }

//    审核
    @PreAuthorize("hasAuthority('teacher:career:audit')")
    @ApiOperation("审核")
    @PostMapping("/counselRecord/audit")
    public JsonResult audit(@RequestBody RecommendationAuditParam param) {
        return counselRecordService.audit(param);
    }

//    签到
    @PreAuthorize("hasAuthority('teacher:career:sign')")
    @ApiOperation("签到")
    @PostMapping("/counselRecord/sign")
    public JsonResult sign(@RequestBody CounselRecord model) {
        return counselRecordService.sign(model);
    }


//    完成咨询
    @PreAuthorize("hasAuthority('teacher:career:finish')")
    @ApiOperation("完成咨询")
    @PostMapping("/counselRecord/finish")
    public JsonResult finish(@RequestBody CounselRecord model) {
        return counselRecordService.finish(model);
    }


}