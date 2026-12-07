package com.egao.common.module.system.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 权限标识页面对象
 * @author system
 */
@Data
public class PermissionVO {

    @ApiModelProperty(value = "权限标识", notes = "@PreAuthorize(\"hasAuthority('*')\")")
    private String permissionId;

    public PermissionVO() {
        this.permissionId = permissionId;
    }

    public PermissionVO(String permissionId) {
        this.permissionId = permissionId;
    }
}
