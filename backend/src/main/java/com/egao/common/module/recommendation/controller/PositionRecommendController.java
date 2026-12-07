package com.egao.common.module.recommendation.controller;

import com.egao.common.core.annotation.ApiPageParam;
import com.egao.common.core.annotation.OperLog;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.recommendation.entity.StudentWillingness;
import com.egao.common.module.recommendation.entity.vo.PositionRecommendVO;
import com.egao.common.module.recommendation.service.PositionRecommendService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

/**
 * 岗位推荐控制器
 * 基于学生就业意愿与岗位信息的智能匹配推荐
 *
 * @author AI Assistant
 */
@Api(tags = "岗位推荐管理")
@RestController
@RequestMapping("${api}")
public class PositionRecommendController extends BaseController {

    @Autowired
    private PositionRecommendService positionRecommendService;

    /**
     * 获取当前学生的就业意愿信息
     */
    @PreAuthorize("hasAuthority('student')")
    @ApiOperation("获取学生就业意愿信息")
    @GetMapping("/position/recommend/willingness")
    public JsonResult getWillingness() {
        StudentWillingness willingness = positionRecommendService.getStudentWillingness(getLoginUserId());
        return JsonResult.ok().setData(willingness);
    }

    /**
     * 获取岗位推荐列表（分页）
     * 根据学生的就业意愿与企业岗位进行智能匹配
     */
    @PreAuthorize("hasAuthority('student')")
    @ApiOperation("获取岗位推荐列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "当前页码", required = false, dataType = "Integer", paramType = "query"),
            @ApiImplicitParam(name = "limit", value = "每页条数", required = false, dataType = "Integer", paramType = "query")
    })
    @ApiPageParam
    @GetMapping("/position/recommend/page")
    public JsonResult getRecommendPage(HttpServletRequest request) {
        PageParam<PositionRecommendVO> pageParam = new PageParam<>(request);
        PageResult<PositionRecommendVO> result = positionRecommendService.recommendPositions(getLoginUserId(), pageParam);
        return JsonResult.ok().setData(result);
    }

    /**
     * 获取推荐岗位详情
     * 包含完整的匹配度分析
     */
    @PreAuthorize("hasAuthority('student')")
    @ApiOperation("获取推荐岗位详情")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "positionId", value = "岗位ID", required = true, dataType = "Integer", paramType = "query")
    })
    @GetMapping("/position/recommend/detail")
    public JsonResult getRecommendDetail(@RequestParam Integer positionId) {
        PositionRecommendVO detail = positionRecommendService.getRecommendDetail(getLoginUserId(), positionId);
        return JsonResult.ok().setData(detail);
    }

    /**
     * 标记推荐岗位为已读
     */
    @PreAuthorize("hasAuthority('student')")
    @ApiOperation("标记推荐岗位为已读")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "positionId", value = "岗位ID", required = true, dataType = "Integer", paramType = "query")
    })
    @GetMapping("/position/recommend/read")
    public JsonResult markAsRead(@RequestParam Integer positionId) {
        boolean success = positionRecommendService.markAsRead(getLoginUserId(), positionId);
        return success ? JsonResult.ok() : JsonResult.error("标记失败");
    }

    /**
     * 投递简历
     */
    @PreAuthorize("hasAuthority('student')")
    @ApiOperation("投递简历")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "positionId", value = "岗位ID", required = true, dataType = "Integer", paramType = "query")
    })
    @GetMapping("/position/recommend/apply")
    public JsonResult apply(@RequestParam Integer positionId) {
        return positionRecommendService.applyPosition(getLoginUserId(), positionId);
    }

    /**
     * 获取推荐历史
     */
    @PreAuthorize("hasAuthority('student')")
    @ApiOperation("获取推荐历史")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "page", value = "当前页码", required = false, dataType = "Integer", paramType = "query"),
            @ApiImplicitParam(name = "limit", value = "每页条数", required = false, dataType = "Integer", paramType = "query")
    })
    @ApiPageParam
    @GetMapping("/position/recommend/history")
    public JsonResult getRecommendHistory(HttpServletRequest request) {
        PageParam<PositionRecommendVO> pageParam = new PageParam<>(request);
        PageResult<PositionRecommendVO> result = positionRecommendService.getRecommendHistory(getLoginUserId(), pageParam);
        return JsonResult.ok().setData(result);
    }

    /**
     * 手动触发推荐生成（管理员/定时任务调用）
     */
    @PreAuthorize("hasAuthority('admin') or hasAuthority('system')")
    @ApiOperation("手动触发推荐生成")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "yearId", value = "学年ID", required = true, dataType = "Integer", paramType = "query")
    })
    @OperLog(value = "岗位推荐", desc = "手动触发推荐生成")
    @PostMapping("/position/recommend/generate")
    public JsonResult generateRecommend(@RequestParam Integer yearId) {
        int count = positionRecommendService.batchGenerateRecommend(yearId);
        return JsonResult.ok("成功生成 " + count + " 条推荐");
    }
}
