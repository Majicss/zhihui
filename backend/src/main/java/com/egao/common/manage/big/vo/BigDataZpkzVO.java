package com.egao.common.manage.big.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@ApiModel(description = "大屏数据源 招聘开展")
@Data
public class BigDataZpkzVO {

    @ApiModelProperty("宣讲会场次")
    private int preachCount;
    @ApiModelProperty("宣讲会今日场次")
    private int preachTodayCount;
    @ApiModelProperty("宣讲会参与学生人数")
    private int preachStudentCount;

    @ApiModelProperty("双选会场次")
    private int mutualCount;
    @ApiModelProperty("双选会今日场次")
    private int mutualTodayCount;
    @ApiModelProperty("双选会参与学生人数")
    private int mutualStudentCount;

    @ApiModelProperty("空中宣讲会场次")
    private int preachCloudCount;
    @ApiModelProperty("空中宣讲会今日场次")
    private int preachCloudTodayCount;
    @ApiModelProperty("空中宣讲会参与学生人数")
    private int preachCloudStudentCount;

}
