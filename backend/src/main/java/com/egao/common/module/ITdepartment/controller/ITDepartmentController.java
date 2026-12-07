package com.egao.common.module.ITdepartment.controller;

import com.egao.common.core.annotation.OperLog;
import com.egao.common.core.web.BaseController;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.ITdepartment.service.IYgbYjsjbxxJyxtService;
import com.egao.common.module.ITdepartment.service.IJwxtXsjbxxJyxtService;
import com.egao.common.module.system.entity.User;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("${api}")
public class ITDepartmentController extends BaseController {


    @Autowired
    private IJwxtXsjbxxJyxtService jwxtXsjbxxJyxtService;

    @Autowired
    private IYgbYjsjbxxJyxtService ygbYjsjbxxJyxtService;

    private final String title = "信息管理部";
    @PreAuthorize("hasAuthority('sys:ITDepartment:sync')")
    @OperLog(value = title, desc = "学生详情信息")
    @PostMapping("/sys/ITDepartment/sync")
    public JsonResult student(Integer yearId) {
        User user = getLoginUser();
        String bksMsg = jwxtXsjbxxJyxtService.syncData(yearId,user);
        String yjsMsg = ygbYjsjbxxJyxtService.syncData(yearId,user);
        return JsonResult.ok("信管部数据同步完成。<br/>" + bksMsg + "<br/>" + yjsMsg);

    }

}
