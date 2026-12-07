package com.egao.common.publicly;

import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.cms.entity.Official;
import com.egao.common.publicly.entity.PubliclyCareerVO;
import com.egao.common.publicly.entity.OfficialVO;
import com.egao.common.publicly.service.PubliclyOfficialService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

/**
 * 公务员信息列表
 *
 * @author pyx
 */
@Api(tags = "公务员信息")
@RestController
@RequestMapping("${api}")
public class PubliclyOfficialController {
    @Autowired
    private PubliclyOfficialService publiclyOfficialService;


    @ApiOperation("公务员类型集合")
    @GetMapping("/publicly/official/crawler/list")
    public JsonResult crawlerList() {
        return JsonResult.ok().setData(publiclyOfficialService.crawlerList());
    }

    @ApiOperation("列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "当前页", required = false, dataType = "Integer", paramType = "query"),
            @ApiImplicitParam(name = "limit", value = "每页条数", required = false, dataType = "Integer", paramType = "query"),
            @ApiImplicitParam(name = "id", value = "公务员类型Id", required = true, dataType = "int", paramType = "query"),
            @ApiImplicitParam(name = "title", value = "标题", required = false, dataType = "String", paramType = "query"),
    })
    @GetMapping("/publicly/official/list")
    public PageResult<OfficialVO> list(HttpServletRequest request) {
        PageParam<PubliclyCareerVO> pageParam = new PageParam<>(request);
        return new PageResult<>(publiclyOfficialService.listPage(pageParam), pageParam.getTotal());
    }

    @ApiOperation("详情")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "id", required = true, dataType = "int", paramType = "query"),
    })
    @GetMapping("/publicly/official/get")
    public JsonResult get(Integer id){
        if(id == null){
            return JsonResult.error("没有找到相应信息");
        }

        Official official = publiclyOfficialService.getId(id);
        if(official == null){
            return JsonResult.ok("公务员信息不存在");
        }

        return JsonResult.ok().setData(official);
    }

}
