package com.egao.common.module.symposium.controller;

import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.symposium.entity.Symposium;
import com.egao.common.module.symposium.service.ISymposiumService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;

/**
 * 座谈会记录表 控制器
 *
 * @author ly
 */
@Api(tags = "座谈会记录表管理")
@RestController
@RequestMapping("${api}")
public class SymposiumController extends BaseController {

    private ISymposiumService symposiumService;

    @Autowired
    public SymposiumController(ISymposiumService symposiumService){
        this.symposiumService = symposiumService;
    }

    @PreAuthorize("hasAuthority('symposium:list')")
    @ApiOperation("查询列表座谈会记录表")
    @GetMapping("/symposium/list")
    public PageResult<Symposium> list(HttpServletRequest request) {
        PageParam<Symposium> pageParam = new PageParam<>(request);
        return symposiumService.list(pageParam);
    }

    @PreAuthorize("hasAuthority('symposium:get')")
    @ApiOperation("查询单个座谈会记录表")
    @GetMapping("/symposium/get/{id}")
    public JsonResult read(@PathVariable("id") Integer id) {
        return symposiumService.read(id);
    }

    @PreAuthorize("hasAuthority('symposium:add')")
    @ApiOperation("添加座谈会记录表")
    @PostMapping("/symposium/add")
    public JsonResult add(@RequestBody Symposium model) {
    return symposiumService.add(model);
    }

    @PreAuthorize("hasAuthority('symposium:update')")
    @ApiOperation("修改座谈会记录表")
    @PostMapping("/symposium/update")
    public JsonResult update(@RequestBody Symposium model) {
    return symposiumService.update(model);
    }

    @PreAuthorize("hasAuthority('symposium:delete')")
    @ApiOperation("删除座谈会记录表")
    @GetMapping("/symposium/delete/{ids}")
    public JsonResult delete(@PathVariable("ids") Integer[] ids) {
        return symposiumService.delete(ids);
    }

}