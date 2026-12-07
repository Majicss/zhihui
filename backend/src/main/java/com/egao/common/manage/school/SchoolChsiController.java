package com.egao.common.manage.school;

import com.egao.common.core.annotation.ApiPageParam;
import com.egao.common.core.annotation.OperLog;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.chsi.entity.ChsiRecord;
import com.egao.common.module.chsi.service.ChsiPositionService;
import com.egao.common.module.chsi.service.ChsiRecordService;
import com.egao.common.module.company.entity.Position;
import com.egao.common.module.company.entity.vo.PositionFormVO;
import com.egao.common.module.company.entity.vo.PositionListVO;
import com.egao.common.module.company.service.PositionService;
import com.egao.common.module.student.entity.StudentBasic;
import com.egao.common.module.student.service.StudentBasicService;
import com.egao.common.module.student.service.StudentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@Api(tags = "校基层就业管理")
@RestController
@RequestMapping("${api}")
public class SchoolChsiController extends BaseController {

    @Autowired
    private ChsiRecordService chsiRecordService;

    @Autowired
    private PositionService positionService;

    @Autowired
    private ChsiPositionService chsiPositionService;

    private final static String title = "职位记录管理";

    @PreAuthorize("hasAuthority('school:chsi-record:list')")
    @ApiOperation(value = "分页查询职位记录", notes = "创建时间倒序")
    @OperLog(value = title, desc = "分页查询职位记录")
    @ApiPageParam
    @GetMapping("/school/chsi-record/page")
    public PageResult<ChsiRecord> page(HttpServletRequest request) {
        PageParam<ChsiRecord> pageParam = new PageParam<>(request);
        return new PageResult<>(chsiRecordService.listPage(pageParam), pageParam.getTotal());
    }

    @PreAuthorize("hasAuthority('school:chsi-record:detail')")
    @ApiOperation(value = "获取职位详情")
    @OperLog(value = title, desc = "获取职位详情")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "职位id", required = true, dataType = "Integer")
    })
    @GetMapping("/school/chsi-record/detail")
    public JsonResult detail(Integer id) {
        return positionService.detail(id);
    }


    @PreAuthorize("hasAuthority('school:chsi-record:map')")
    @ApiOperation(value = "获取职位记录字典")
    @OperLog(value = title, desc = "获取职位记录字典")
    @GetMapping("/school/chsi-record/dict")
    public JsonResult getChsiDictMap() {
        return chsiRecordService.getRecordMap();
    }


    @PreAuthorize("hasAuthority('school:chsi-record:upload-add')")
    @ApiOperation(value = "上报职位记录新增")
    @OperLog(value = title, desc = "上报职位记录新增")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "positionFormVO", value = "positionFormVO", required = true, dataType = "PositionFormVO")
    })
    @PutMapping("/school/chsi-record/upload-add")
    public JsonResult uploadAdd(@RequestBody PositionFormVO vo) {
        return positionService.uploadAddPosition(vo.getId());
    }

    @PreAuthorize("hasAuthority('school:chsi-record:upload-update')")
    @ApiOperation(value = "上报职位记录更新")
    @OperLog(value = title, desc = "上报职位记录更新")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "positionFormVO", value = "positionFormVO", required = true, dataType = "PositionFormVO")
    })
    @PutMapping("/school/chsi-record/upload-update")
    public JsonResult uploadUpdate(@RequestBody PositionFormVO vo) {
        return positionService.uploadUpdatePosition(vo.getId());
    }


    @PreAuthorize("hasAuthority('school:chsi-record:upload-offline')")
    @ApiOperation(value = "上报职位记录下线")
    @OperLog(value = title, desc = "上报职位记录下线")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "positionFormVO", value = "positionFormVO", required = true, dataType = "PositionFormVO")
    })
    @PutMapping("/school/chsi-record/upload-offline")
    public JsonResult uploadOffline(@RequestBody PositionFormVO vo) {
        return positionService.uploadOfflinePosition(vo.getId());
    }


    @PreAuthorize("hasAuthority('school:chsi-record:download')")
    @ApiOperation(value = "下载职位信息")
    @OperLog(value = title, desc = "下载职位信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "startTime", value = "起始时间", dataType = "String"),
            @ApiImplicitParam(name = "endTime", value = "截止时间", dataType = "Stirng")
    })
    @GetMapping("/school/chsi-record/download")
    public JsonResult downloadChsiPosition(String startTime, String endTime) {
        return chsiPositionService.downloadAndAfter(startTime,endTime);
    }




    @PreAuthorize("hasAuthority('school:chsi-record:upload-old')")
    @ApiOperation(value = "上报旧职位数据")
    @OperLog(value = title, desc = "上报旧职位数据")
    @ApiPageParam
    @PostMapping("/school/chsi-record/upload-old")
    public PageResult<Integer> uploadOldPositions(HttpServletRequest request) {
        PageParam<Position> pageParam = new PageParam<>(request);
        return new PageResult<>(positionService.uploadOldPositions(pageParam), pageParam.getTotal());
    }


    @PreAuthorize("hasAuthority('school:chsi-record:upload-add')")
    @ApiOperation(value = "批量上报出错职位记录")
    @OperLog(value = title, desc = "批量上报出错职位记录")

    @PutMapping("/school/chsi-record/upload-failed")
    public JsonResult uploadFailed() {
        return positionService.uploadFailed();
    }




}