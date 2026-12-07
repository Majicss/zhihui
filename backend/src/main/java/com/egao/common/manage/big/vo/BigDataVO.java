package com.egao.common.manage.big.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel(description = "大屏数据源 vo")
@Data
public class BigDataVO {

    @ApiModelProperty("文本")
    private String name;
    @ApiModelProperty("值")
    private int value;

    public BigDataVO() {}

    public BigDataVO(String name, int value) {
        this.name = name;
        this.value = value;
    }
}
