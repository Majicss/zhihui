package com.egao.common.manage.big.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@ApiModel(description = "大屏数据源 生源签约")
@Data
public class BigDataSyqyVO {

    @ApiModelProperty("生源人数")
    private int studentCount;

    @ApiModelProperty("生源本科人数")
    private int studentBkCount;
    @ApiModelProperty("生源本科人数占比")
    private String studentBkRate;

    @ApiModelProperty("生源硕士人数")
    private int studentSsCount;
    @ApiModelProperty("生源硕士人数占比")
    private String studentSsRate;

    @ApiModelProperty("生源博士人数")
    private int studentBsCount;
    @ApiModelProperty("生源博士人数占比")
    private String studentBsRate;

    @ApiModelProperty("生源本科就业率人数")
    private int studentSignBkCount;
    @ApiModelProperty("生源本科就业率人数占比")
    private String studentSignBkRate;

    @ApiModelProperty("生源硕士就业率人数")
    private int studentSignSsCount;
    @ApiModelProperty("生源硕士就业率人数占比")
    private String studentSignSsRate;

    @ApiModelProperty("生源博士就业率人数")
    private int studentSignBsCount;
    @ApiModelProperty("生源博士就业率人数占比")
    private String studentSignBsRate;

    @ApiModelProperty("生源和就业率省份数据")
    private List<BigDataSyqyAreaVO> areaList;

    @ApiModelProperty("学院就业率数据")
    private List<BigDataSyqyCollegeVO> collegeList;

    @ApiModelProperty("就业方式")
    private String[] signCategory;

}
