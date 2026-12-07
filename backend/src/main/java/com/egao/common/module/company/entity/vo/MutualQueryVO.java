package com.egao.common.module.company.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class MutualQueryVO {
//    @ApiModelProperty("id")
//    private Integer id;
//
//    @ApiModelProperty("单位编号")
//    private Integer companyId;
//
//    @ApiModelProperty("单位名称")
//    private String companyName;
//
//    @ApiModelProperty("标题")
//    private String title;

//    @ApiModelProperty("宣讲会Id")
//    private Integer mutualId;

//    @ApiModelProperty("宣讲会标题")
//    private String mutualTitle;

    @ApiModelProperty("宣讲会标题")
    private String title;

    @ApiModelProperty("宣讲会Id")
    private Integer id;

    @ApiModelProperty("场地名称")
    private String fieldName;

    @ApiModelProperty("举办日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date startTime;

    @ApiModelProperty("举办时间段")
    private String timeType;








}
