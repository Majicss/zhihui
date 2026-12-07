package com.egao.common.module.outer.controller;

import com.egao.common.core.annotation.OperLog;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.outer.entity.OuterPreach;
import com.egao.common.module.outer.service.OuterPreachService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Map;

/**
 * 校外宣讲会管理
 * @author pyx
 */
@Api(tags = "校外宣讲会管理")
@RestController
@RequestMapping("${api}")
public class OuterPreachController extends BaseController {
    @Autowired
    private OuterPreachService outerPreachService;

    @PreAuthorize("hasAuthority('outer:preach:list')")
    @ApiOperation("分页校外宣讲会")
    @OperLog(value = "校外宣讲会管理", desc = "分页查询校外宣讲会信息")
    @GetMapping("/outer/preach/page")
    public PageResult<OuterPreach> page(HttpServletRequest request) {
        PageParam<OuterPreach> pageParam = new PageParam<>(request);
        pageParam.setDefaultOrder(null, new String[]{"create_time"});
        return new PageResult<>(outerPreachService.listPage(pageParam),pageParam.getTotal());
    }

    @PreAuthorize("hasAuthority('outer:preach:insert')")
    @ApiOperation("添加校外宣讲会")
    @OperLog(value = "校外宣讲会管理", desc = "添加校外宣讲会", result = true)
    @PostMapping("/outer/preach/insert")
    public JsonResult insert(@RequestBody OuterPreach outerPreach) {
        return outerPreachService.insertOuterPreach(outerPreach);
    }

    @PreAuthorize("hasAuthority('outer:preach:update')")
    @ApiOperation("修改校外宣讲会")
    @OperLog(value = "校外宣讲会管理", desc = "修改校外宣讲会", result = true)
    @PutMapping("/outer/preach/update")
    public JsonResult update(@RequestBody OuterPreach outerPreach) {
        return outerPreachService.updateOuterPreach(outerPreach);
    }

    @PreAuthorize("hasAuthority('outer:preach:delete')")
    @ApiOperation("删除校外宣讲会")
    @OperLog(value = "校外宣讲会管理", desc = "删除校外宣讲会", result = true)
    @DeleteMapping("/outer/preach/delete")
    public JsonResult delete(Integer id) {
        return outerPreachService.deleteOuterPreach(id);
    }


    @PreAuthorize("hasAuthority('outer:preach:detail')")
    @ApiOperation("查询单个校外宣讲会信息")
    @OperLog(value = "校外宣讲会管理", desc = "查询单个校外宣讲会信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "校外宣讲会id", required = false, dataType = "Integer", paramType = "query"),
    })
    @GetMapping("/outer/preach/get")
    public JsonResult listGetId(Integer id) {
        return outerPreachService.getId(id);
    }

    @PreAuthorize("hasAuthority('outer:preach:list')")
    @OperLog(value = "校外宣讲会信息", desc = "导出校外宣讲会信息")
    @ApiOperation(value = "导出校外宣讲会信息")
    @GetMapping("/outer/preach/export")
    public void export(HttpServletRequest request, HttpServletResponse response) {
        Map<String, Object> pageParam = new PageParam<>(request).getNoPageParam();
        outerPreachService.exportExcel(pageParam, response);
    }
}
