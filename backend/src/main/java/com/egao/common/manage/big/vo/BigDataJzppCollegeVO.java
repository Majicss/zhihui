package com.egao.common.manage.big.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel(description = "大屏数据源 精准匹配学院数据源")
@Data
public class BigDataJzppCollegeVO {

    @ApiModelProperty("学院名称")
    private String collegeName;

    @ApiModelProperty("数值")
    private int[] data;

}
