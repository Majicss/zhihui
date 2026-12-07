package com.egao.common.module.company.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class CompanyExcelVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("单位名称")
    private String name;

    @ApiModelProperty("社会统一信用代码 9或18位")
    private String organizationCode;

    @ApiModelProperty("单位性质")
    private String nature;

    @ApiModelProperty("单位行业")
    private String industry;

    @ApiModelProperty("单位规模")
    private String scale;

    @ApiModelProperty("所在省份")
    private String province;

    @ApiModelProperty("所在城市")
    private String city;

    @ApiModelProperty("联系人")
    private String contactName;

    @ApiModelProperty("联系电话")
    private String contactMobile;

    @ApiModelProperty("用户名")
    private String userName;

    @ApiModelProperty("邮政编码")
    private String zipCode;

    @ApiModelProperty("网址")
    private String website;

    @ApiModelProperty("单位详细地址")
    private String address;

}
