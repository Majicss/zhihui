package com.egao.common.manage.big.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel(description = "大屏数据源 精准匹配")
@Data
public class BigDataJzppVO {

    @ApiModelProperty("推荐信息总数")
    private int count;

    @ApiModelProperty("推荐信息查看总数")
    private int readCount;

    @ApiModelProperty("推荐信息发送简历总数")
    private int resumeCount;

    @ApiModelProperty("推荐信息学院名称数据")
    private String[] collegeNames;
    @ApiModelProperty("推荐信息学院总数数据")
    private int[] collegeCounts;
    @ApiModelProperty("推荐信息学院查看数据")
    private int[] collegeReadCounts;
}
