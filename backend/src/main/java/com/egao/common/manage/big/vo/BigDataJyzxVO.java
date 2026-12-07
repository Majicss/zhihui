package com.egao.common.manage.big.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@ApiModel(description = "大屏数据源 就业咨询")
@Data
public class BigDataJyzxVO {

    @ApiModelProperty("月份标签")
    private String[] monthNames;

    @ApiModelProperty("咨询类型标签")
    private String[] typeNames;

    @ApiModelProperty("数据源")
    private List<int[]> data;

}
