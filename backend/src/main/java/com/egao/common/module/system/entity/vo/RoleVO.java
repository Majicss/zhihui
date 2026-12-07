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
public class RoleVO {

    @ApiModelProperty(value = "权限名称")
    private String name;

    @ApiModelProperty(value = "权限标识集合")
    private List<PermissionVO> permissions = new ArrayList<>();
}
