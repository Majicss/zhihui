package com.egao.common.manage.big.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@ApiModel(description = "大屏数据源 100件事")
@Data
public class BigDataYbjsVO {

    @ApiModelProperty("年份")
    private int[] years;

    @ApiModelProperty("数据")
    private List<int[]> data;
}
