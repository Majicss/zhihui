package com.egao.common.manage.big.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel(description = "大屏数据源 生源签约 学院数据 学历毕业去向数据")
@Data
public class BigDataSyqyCollegeXlVO {

    @ApiModelProperty("毕业去向名称")
    private String text;

    @ApiModelProperty("本科毕业去向人数")
    private int bkCount;
    @ApiModelProperty("硕士毕业去向人数")
    private int ssCount;
    @ApiModelProperty("博士毕业去向人数")
    private int bsCount;

    public BigDataSyqyCollegeXlVO() {}

    public BigDataSyqyCollegeXlVO(String text) {
        this.text = text;
    }
}
