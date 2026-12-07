package com.egao.common.publicly.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 双选会参会单位VO
 * @author pyx
 */
@Data
public class PubliclyMutualCompanyVO {

    @ApiModelProperty("号牌")
    private Integer numberPlate;

    @ApiModelProperty("单位id")
    private Integer companyId;

    @ApiModelProperty("单位名称")
    private String companyName;

    @ApiModelProperty("单位行业")
    private String industry;

    @ApiModelProperty("单位规模")
    private String scale;

    @ApiModelProperty("双选会报名id")
    private Integer mutualApplyId;
}
