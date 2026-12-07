package com.egao.common.module.wenlanJobFair.controller;

import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.wenlanJobFair.entity.WenlanJobFair;
import com.egao.common.module.wenlanJobFair.entity.WenlanJobFairVo;
import com.egao.common.module.wenlanJobFair.service.IWenlanJobFairService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;

/**
 * 文澜职汇活动信息表 控制器
 *
 * @author ly
 */
@Api(tags = "文澜职汇活动信息表管理")
@RestController
@RequestMapping("${api}")
public class WenlanJobFairController extends BaseController {

    private IWenlanJobFairService wenlanJobFairService;

    @Autowired
    public WenlanJobFairController(IWenlanJobFairService wenlanJobFairService){
        this.wenlanJobFairService = wenlanJobFairService;
    }

    /**
     * 学院端
     */
    @PreAuthorize("hasAuthority('wenlanJobFair:collegeList')")
    @ApiOperation("学院查询列表文澜职汇活动信息表")
    @GetMapping("/wenlanJobFair/collegeList")
    public PageResult<WenlanJobFairVo> collegeList(HttpServletRequest request) {
        PageParam<WenlanJobFair> pageParam = new PageParam<>(request);
        return wenlanJobFairService.collegeList(pageParam);
    }

    @PreAuthorize("hasAuthority('wenlanJobFair:get')")
    @ApiOperation("查询单个文澜职汇活动信息表")
    @GetMapping("/wenlanJobFair/get/{id}")
    public JsonResult read(@PathVariable("id") Integer id) {
        return wenlanJobFairService.read(id);
    }

    @PreAuthorize("hasAuthority('wenlanJobFair:add')")
    @ApiOperation("添加文澜职汇活动信息表")
    @PostMapping("/wenlanJobFair/add")
    public JsonResult add(@RequestBody WenlanJobFair model) {
    return wenlanJobFairService.add(model);
    }

    @PreAuthorize("hasAuthority('wenlanJobFair:update')")
    @ApiOperation("修改文澜职汇活动信息表")
    @PostMapping("/wenlanJobFair/update")
    public JsonResult update(@RequestBody WenlanJobFair model) {
    return wenlanJobFairService.update(model);
    }

    @PreAuthorize("hasAuthority('wenlanJobFair:delete')")
    @ApiOperation("删除文澜职汇活动信息表")
    @GetMapping("/wenlanJobFair/delete/{ids}")
    public JsonResult delete(@PathVariable("ids") Integer[] ids) {
        return wenlanJobFairService.delete(ids);
    }

    /**
     * 就业中心端
     */
    @PreAuthorize("hasAuthority('wenlanJobFair:list')")
    @ApiOperation("就业中心查询列表文澜职汇活动信息表")
    @GetMapping("/wenlanJobFair/list")
    public PageResult<WenlanJobFairVo> list(HttpServletRequest request) {
        PageParam<WenlanJobFair> pageParam = new PageParam<>(request);
        return wenlanJobFairService.list(pageParam);
    }


}