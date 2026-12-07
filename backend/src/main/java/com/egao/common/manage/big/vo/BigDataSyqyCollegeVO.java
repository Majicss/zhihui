package com.egao.common.manage.big.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@ApiModel(description = "大屏数据源 生源签约 学院数据")
@Data
public class BigDataSyqyCollegeVO {

    @ApiModelProperty("学院名称")
    private String text;

    @ApiModelProperty("生源人数")
    private int studentCount;

    @ApiModelProperty("生源就业率人数")
    private int studentSignCount;
    @ApiModelProperty("生源就业率")
    private double studentSignRateDouble;
    @ApiModelProperty("生源就业率")
    private String studentSignRate;

    @ApiModelProperty("协议就业人数")
    private int xyjy;
    @ApiModelProperty("自主创业人数")
    private int zzcy;
    @ApiModelProperty("自由职业人数")
    private int zyzy;
    @ApiModelProperty("升学人数")
    private int sx;
    @ApiModelProperty("出国出境人数")
    private int cgcj;
    @ApiModelProperty("待就业人数")
    private int djy;

    @ApiModelProperty("学历毕业去向数据")
    private List<BigDataSyqyCollegeXlVO> xlList;
}
