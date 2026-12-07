package com.egao.common.module.system.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 用户页面对象
 * @author lym
 */
@Data
public class UserVO {

    @ApiModelProperty("用户id")
    private Integer id;

    @ApiModelProperty("用户登录名,学号,工号")
    private String username;

    @ApiModelProperty("姓名")
    private String name;

    @ApiModelProperty("头像")
    private String avatar;

    @ApiModelProperty("用户状态，0正常，1冻结")
    private Integer state;

    @ApiModelProperty("是否删除,0否,1是")
    private Integer deleted;

    @ApiModelProperty("用户权限标识")
    private RoleVO role;
}
