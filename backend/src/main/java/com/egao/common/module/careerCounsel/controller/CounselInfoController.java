package com.egao.common.module.careerCounsel.controller;

import com.egao.common.core.annotation.OperLog;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.careerCounsel.entity.CounselInfo;
import com.egao.common.module.careerCounsel.service.ICounselInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;

/**
 *  控制器
 *
 * @author cj
 */
@Api(tags = "管理")
@RestController
@RequestMapping("${api}")
public class CounselInfoController extends BaseController {

    private ICounselInfoService counselInfoService;

    @Autowired
    public CounselInfoController(ICounselInfoService counselInfoService){
        this.counselInfoService = counselInfoService;
    }

    @PreAuthorize("hasAuthority('teacher:career:list')")
    @ApiOperation("查询列表")
    @GetMapping("/counselInfo/list")
    public PageResult<CounselInfo> list(HttpServletRequest request) {
        PageParam<CounselInfo> pageParam = new PageParam<>(request);
        return counselInfoService.list(pageParam);
    }

    @PreAuthorize("hasAuthority('teacher:career:get')")
    @ApiOperation("查询单个")
    @GetMapping("/counselInfo/get/{id}")
    public JsonResult read(@PathVariable("id") Integer id) {
        return counselInfoService.read(id);
    }

    @PreAuthorize("hasAuthority('teacher:career:add')")
    @ApiOperation("添加")
    @PostMapping("/counselInfo/add")
    public JsonResult add(@RequestBody CounselInfo model) {
        return counselInfoService.add(model);
    }

    @PreAuthorize("hasAuthority('teacher:college:career:add')")
    @ApiOperation("添加")
    @PostMapping("/collegeCounselInfo/add")
    public JsonResult collegeAdd(@RequestBody CounselInfo model) {
        return counselInfoService.add(model);
    }

    @PreAuthorize("hasAuthority('teacher:career:cancel')")
    @ApiOperation("教师取消")
    @PutMapping("/counselInfo/cancel/{id}")
    public JsonResult cancel(@PathVariable("id") Integer id) {
        return counselInfoService.cancel(id);
    }

    @PreAuthorize("hasAuthority('teacher:career:update')")
    @ApiOperation("修改")
    @PostMapping("/counselInfo/update")
    public JsonResult update(@RequestBody CounselInfo model) {
    return counselInfoService.update(model);
    }

    @PreAuthorize("hasAuthority('teacher:career:delete')")
    @ApiOperation("删除")
    @GetMapping("/counselInfo/delete/{ids}")
    public JsonResult delete(@PathVariable("ids") Integer[] ids) {
        return counselInfoService.delete(ids);
    }

//    导入
    @PreAuthorize("hasAuthority('teacher:career:import')")
    @ApiOperation("导入")
    @Transactional
    @PostMapping("/counselInfo/import")
    public JsonResult importBatch(MultipartFile file) {
        return counselInfoService.importExcel(file);
    }

}