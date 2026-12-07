package com.egao.common.module.company.entity.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 场地(Field)列表
 * @author dl
 */
@Data
@ApiModel(description = "场地")
public class FieldListVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    @ApiModelProperty("场地名称")
    private String name;

    @ApiModelProperty("场地类型")
    private String type;

    @ApiModelProperty("容纳人数")
    private Integer capacity;

    @ApiModelProperty("简介")
    private String content;

    @ApiModelProperty("排序")
    private Integer sort;
}
