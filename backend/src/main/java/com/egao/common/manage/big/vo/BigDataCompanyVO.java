package com.egao.common.manage.big.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@ApiModel(description = "大屏数据源 单位信息")
@Data
public class BigDataCompanyVO {

    @ApiModelProperty("单位城市数据")
    private List<BigDataVO> cityList;

    @ApiModelProperty("单位行业数据")
    private List<BigDataVO> industryList;

    @ApiModelProperty("单位招聘职位数据")
    private List<BigDataVO> positionList;

}
