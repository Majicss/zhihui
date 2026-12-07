package com.egao.common.module.system.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * IdNameVO
 * @author root
 */
@Data
public class IdNameVO {

    @ApiModelProperty(value = "id")
    private Integer id;

    @ApiModelProperty(value = "name")
    private String name;
}
