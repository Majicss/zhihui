package com.egao.common.module.company.entity.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 场地(Field)表实体类
 * @author dl
 */
@Data
@ApiModel(description = "场地")
public class FieldFormVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;

    @ApiModelProperty("场地名称")
    private String name;

    @ApiModelProperty("场地类型 1预约场地 2非预约场地")
    private String type;

    @ApiModelProperty("容纳人数")
    private Integer capacity;

    @ApiModelProperty("简介")
    private String content;

    @ApiModelProperty("排序")
    private Integer sort;

}