package com.egao.common.manage.big.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel(description = "大屏数据源 生源签约 地图数据")
@Data
public class BigDataSyqyAreaVO {

    @ApiModelProperty("省份名称")
    private String text;

    @ApiModelProperty("生源人数")
    private int studentCount;
    @ApiModelProperty("生源人数占比")
    private String studentRate;

    @ApiModelProperty("生源就业率")
    private int studentSignCount;
    @ApiModelProperty("生源就业率占比")
    private String studentSignRate;
}
