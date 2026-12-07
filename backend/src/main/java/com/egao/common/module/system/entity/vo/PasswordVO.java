package com.egao.common.module.system.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 角色页面对象
 * @author system
 */
@Data
public class PasswordVO {

    @ApiModelProperty(value = "新密码")
    private String newPsw;

    @ApiModelProperty(value = "旧密码")
    private String oldPsw;
}
