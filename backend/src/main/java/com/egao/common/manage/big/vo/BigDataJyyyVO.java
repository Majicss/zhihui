package com.egao.common.manage.big.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@ApiModel(description = "大屏数据源 就业意愿")
@Data
public class BigDataJyyyVO {

    @ApiModelProperty("意向地区排名")
    private List<BigDataVO> areaList;
    @ApiModelProperty("意向岗位排名")
    private List<BigDataVO> positionList;
    @ApiModelProperty("意向行业排名")
    private List<BigDataVO> industryList;

    @ApiModelProperty("意愿匹配")
    private List<BigDataVO> intentionList;
    @ApiModelProperty("薪资分布")
    private List<BigDataVO> salaryList;

    @ApiModelProperty("就业意向")
    private String[] intentions;
    @ApiModelProperty("毕业年份")
    private int[] years;
    @ApiModelProperty("研究生毕业年份")
    private int[] yjsYears;
    @ApiModelProperty("就业意向本科数据源")
    private List<int[]> intentionBkData;
    @ApiModelProperty("就业意向研究生数据源")
    private List<int[]> intentionYjsData;
    @ApiModelProperty("就业意向完成情况本科数据")
    private int[] intentionDoneBkData;
    @ApiModelProperty("就业意向完成情况本科占比数据")
    private double[] intentionDoneBkDataRate;
    @ApiModelProperty("就业意向完成情况研究生数据")
    private int[] intentionDoneYjsData;
    @ApiModelProperty("就业意向完成情况研究生占比数据")
    private double[] intentionDoneYjsDataRate;

    @ApiModelProperty("就业意向困难生意向")
    private int[] intentionKnsData;
    @ApiModelProperty("就业意向民族生意向")
    private int[] intentionMzData;

}
