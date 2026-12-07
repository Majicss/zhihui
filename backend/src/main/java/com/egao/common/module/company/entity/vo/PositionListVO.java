package com.egao.common.module.company.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 职位信息列表VO
 * @author dl
 */
@Data
public class PositionListVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("编号")
    private Integer id;

    @ApiModelProperty("职位名称")
    private String name;

    @ApiModelProperty("职位类型（全职、兼职、实习）")
    private String type;

    @ApiModelProperty("职位人数")
    private String number;

    @ApiModelProperty("学历（博士、硕士、本科）")
    private String degree;

    @ApiModelProperty("职位状态 0：正常 1：失效")
    private String state;

    @ApiModelProperty("添加时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date createTime;
}
