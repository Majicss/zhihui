package com.egao.common.manage.college;

import com.egao.common.component.minio.config.MinioBucket;
import com.egao.common.component.minio.service.MinioService;
import com.egao.common.core.annotation.OperLog;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.world.WorldGameConstants;
import com.egao.common.module.world.entity.WorldGame;
import com.egao.common.module.world.entity.WorldGameStudent;
import com.egao.common.module.world.service.WorldGameService;
import com.egao.common.module.world.service.WorldGameStudentService;
import com.egao.common.module.world.vo.WorldGameStudentVO;
import com.egao.common.module.world.vo.WorldGameVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;

/**
 * 承办人济世杯管理
 * @author root
 */
@Api(tags = "承办人济世杯管理")
@RestController
@RequestMapping("${api}")
public class CollegeWorldGameController extends BaseController {

    @Autowired
    private WorldGameService worldGameService;
    @Autowired
    private WorldGameStudentService worldGameStudentService;
    @Autowired
    private MinioService minioService;

    private final String TITLE = "承办人济世杯";

    @PreAuthorize("hasAuthority('college:world-game:list')")
    @ApiOperation(value = "分页列表")
    @GetMapping("/college/world-game/page")
    public PageResult<WorldGame> page(HttpServletRequest request) {
        PageParam<WorldGame> pageParam = new PageParam<>(request);
        pageParam.getPageData().put("userId",getLoginUserId());
        return new PageResult<>(worldGameService.listPage(pageParam), pageParam.getTotal());
    }

    @PreAuthorize("hasAuthority('college:world-game:list')")
    @ApiOperation(value = "查看济世杯")
    @GetMapping("/college/world-game/detail")
    public JsonResult detail(Integer id) {
        return JsonResult.ok().setData(worldGameService.getById(id));
    }

    @PreAuthorize("hasAuthority('college:world-game:update')")
    @ApiOperation(value = "修改济世杯")
    @OperLog(value = TITLE, desc = "修改济世杯", result = true)
    @PutMapping("/college/world-game/update")
    public JsonResult update(@RequestBody WorldGame worldGame) {
        return worldGameService.updateWorldGame(worldGame);
    }

    @PreAuthorize("hasAuthority('college:world-game:list')")
    @ApiOperation(value = "学生报名分页列表")
    @GetMapping("/college/world-game/student")
    public PageResult<WorldGameStudent> student(HttpServletRequest request) {
        PageParam<WorldGameStudent> pageParam = new PageParam<>(request);
        List<WorldGameStudent> list = worldGameStudentService.listPage(pageParam);

        for (WorldGameStudent item : list) {
            String fileUrl = minioService.getPreSignedObjectUrl(MinioBucket.MINIO_WORLD, item.getFileUrl());
            item.setFileUrl(fileUrl);
        }

        return new PageResult<>(list, pageParam.getTotal());
    }

    @PreAuthorize("hasAuthority('college:world-game:update')")
    @ApiOperation(value = "修改获奖信息")
    @OperLog(value = TITLE, desc = "修改获奖信息", result = true)
    @PutMapping("/college/world-game/prize")
    public JsonResult prize(@RequestBody WorldGameStudent worldGameStudent) {
        worldGameStudent.setPrizeBy(getLoginUserId());
        return worldGameStudentService.updatePrize(worldGameStudent);
    }

    @PreAuthorize("hasAuthority('college:world-game:update')")
    @ApiOperation(value = "修改比赛状态")
    @OperLog(value = TITLE, desc = "修改比赛状态", result = true)
    @PutMapping("/college/world-game/gameState")
    public JsonResult gameState(@RequestBody WorldGameStudent worldGameStudent) {
        worldGameStudent.setPrizeBy(getLoginUserId());
        return worldGameStudentService.updateGameState(worldGameStudent);
    }

    @PreAuthorize("hasAuthority('college:world-game:update')")
    @ApiOperation(value = "报名审核")
    @OperLog(value = TITLE, desc = "报名审核", result = true)
    @PutMapping("/college/world-game/state")
    public JsonResult state(@RequestBody WorldGameStudent worldGameStudent) {
        if (WorldGameConstants.STATE_SUCCESS.equals(worldGameStudent.getState())) {
            worldGameStudent.setGameState(WorldGameConstants.GAME_STATE_APPLY);
            worldGameStudent.setScore(1);
        } else {
            worldGameStudent.setGameState("");
            worldGameStudent.setScore(0);
        }

        worldGameStudent.setStateTime(new Date());
        if (worldGameStudentService.updateById(worldGameStudent)) {
            return JsonResult.ok("审核成功");
        }
        return JsonResult.error("审核失败");
    }

    @PreAuthorize("hasAuthority('college:world-game:list')")
    @OperLog(value = TITLE, desc = "导入比赛状态", result = true)
    @ApiOperation("导入比赛状态")
    @PostMapping("/college/world-game/import-game-state")
    public JsonResult importGameState(MultipartFile file, Integer id) {
        return worldGameStudentService.importStudentGameState(file, id);
    }

    @PreAuthorize("hasAuthority('college:world-game:list')")
    @OperLog(value = TITLE, desc = "导入获奖状态", result = true)
    @ApiOperation("导入获奖状态")
    @PostMapping("/college/world-game/import-prize-level")
    public JsonResult importPrizeLevel(MultipartFile file, Integer id) {
        return worldGameStudentService.importStudentPrizeLevel(file, id, getLoginUserId());
    }
}
