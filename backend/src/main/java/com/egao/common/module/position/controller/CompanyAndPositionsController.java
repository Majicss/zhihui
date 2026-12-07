package com.egao.common.module.position.controller;


import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.position.entity.CompanyAndPositions;
import com.egao.common.module.position.entity.vo.CompanyAndPositionsListVo;
import com.egao.common.module.position.entity.vo.CompanyAndPositionsVo;
import com.egao.common.module.position.service.ICompanyAndPositionsService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author ld
 * @since 2025-07-02
 */
@RestController
@RequestMapping("${api}")
public class CompanyAndPositionsController {

    @Autowired
    private ICompanyAndPositionsService positionsService;

    @PreAuthorize("hasAuthority('caPosition:allList')")
    @ApiOperation("就业中心查询列表")
    @GetMapping("/company-and-positions/allList")
    public PageResult<CompanyAndPositionsListVo> allList(HttpServletRequest request){
        PageParam<CompanyAndPositions> page = new PageParam<>(request);
        return positionsService.allList(page);
    }

    @PreAuthorize("hasAuthority('caPosition:collegeList')")
    @ApiOperation("学院查询列表")
    @GetMapping("/company-and-positions/collegeList")
    public PageResult<CompanyAndPositionsListVo> collegeList(HttpServletRequest request){
        PageParam<CompanyAndPositions> page = new PageParam<>(request);
        return positionsService.collegeList(page);
    }

    @PreAuthorize("hasAuthority('caPosition:read')")
    @ApiOperation("查询单个")
    @GetMapping("/company-and-positions/read/{id}")
    public JsonResult read(@PathVariable("id") Integer id){
        return positionsService.read(id);
    }

    @PreAuthorize("hasAuthority('caPosition:dict')")
    @ApiOperation("获取单位字典")
    @GetMapping("/company-and-positions/dict")
    public JsonResult getDict(){
        return positionsService.getDict();
    }

    @PreAuthorize("hasAuthority('caPosition:add')")
    @ApiOperation("添加电子台账")
    @PostMapping("/company-and-positions/add")
    public JsonResult add(@RequestBody CompanyAndPositionsVo model){
        return positionsService.insert(model);
    }

    @PreAuthorize("hasAuthority('caPosition:update')")
    @ApiOperation("修改电子台账")
    @PostMapping("/company-and-positions/update")
    public JsonResult update(@RequestBody CompanyAndPositionsVo model){
        return positionsService.update(model);
    }

    @PreAuthorize("hasAuthority('caPosition:delete')")
    @ApiOperation("删除电子台账")
    @GetMapping("/company-and-positions/delete/{ids}")
    public JsonResult delete(@PathVariable("ids") Integer[] ids){
        return positionsService.delete(ids);
    }

}

