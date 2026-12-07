package com.egao.common.module.system.controller;

import com.egao.common.core.web.BaseController;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 登录接口
 * @author lym
 */
@Api(tags = "登录")
@RestController
@RequestMapping("${api}")
public class LoginController extends BaseController {

    @ApiOperation(value = "账号密码登录", notes = "登录操作由JwtLoginFilter完成")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "username", value = "账号", required = true, dataType = "string", paramType = "query"),
            @ApiImplicitParam(name = "password", value = "密码", required = true, dataType = "string", paramType = "query"),
    })
    @PostMapping("/login")
    public void login() {
    }
}
