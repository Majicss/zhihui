package com.egao.common.publicly;

import com.egao.common.core.annotation.OperLog;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.publicly.entity.LectureVO;
import com.egao.common.publicly.service.PubliclyLectureService;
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
 * 就业讲座
 * @author pyx
 */
@Api(tags = "就业讲座")
@RestController
@RequestMapping("${api}")
public class PubliclyLectureController extends BaseController {
    @Autowired
    private PubliclyLectureService publiclyLectureService;

    @ApiOperation("列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "当前页", required = false, dataType = "Integer", paramType = "query"),
            @ApiImplicitParam(name = "limit", value = "每页条数", required = false, dataType = "Integer", paramType = "query"),
            @ApiImplicitParam(name = "title", value = "标题", required = false, dataType = "String", paramType = "query"),
    })
    @GetMapping("/publicly/lecture/list")
    public PageResult<LectureVO> list(HttpServletRequest request){
        PageParam<LectureVO> pageParam = new PageParam<>(request);
        return new PageResult<>(publiclyLectureService.listPage(pageParam),pageParam.getTotal());
    }

    @ApiOperation("详情")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "id", required = true, dataType = "int", paramType = "query"),
    })
    @OperLog(value = "就业讲座", desc = "查询详情")
    @GetMapping("/publicly/lecture/get")
    public JsonResult get(Integer id){
        if(id == null){
            return JsonResult.error("没有找到相应信息");
        }

        return publiclyLectureService.getId(getLoginUserId(),id);
    }
}
