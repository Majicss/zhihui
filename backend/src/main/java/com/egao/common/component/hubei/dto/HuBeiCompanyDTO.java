package com.egao.common.component.hubei.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 单位信息DTO
 * @author lym
 * @date 2024/7/29 18:19
 */
@Data
public class HuBeiCompanyDTO {

    @ApiModelProperty("单位ID")
    private Integer companyid;

    @ApiModelProperty("统一社会信用代码")
    private String unified_social_credit_code;

    @ApiModelProperty("单位名称")
    private String username;

    @ApiModelProperty("单位注册邮箱")
    private String email;

    @ApiModelProperty("单位行业代码")
    private String industry;

    @ApiModelProperty("单位地区代码")
    private Integer city;

    @ApiModelProperty("单位详细地址")
    private String address;

    @ApiModelProperty("单位类别代码")
    private Integer category;

    @ApiModelProperty("单位性质代码")
    private Integer nature;

    @ApiModelProperty("单位规模代码")
    private Integer scale;

    @ApiModelProperty("单位主要联系人")
    private String linkman;

    @ApiModelProperty("单位主要联系人手机号")
    private String telephone;

    @ApiModelProperty("单位固定电话")
    private String contact;

    @ApiModelProperty("单位法人代表")
    private String corporation;

    @ApiModelProperty("单位成立时间")
    private Integer register_time;

    @ApiModelProperty("单位注册资金")
    private BigDecimal register_fund;

    @ApiModelProperty("单位介绍")
    private String description;

    @ApiModelProperty("单位邮编 必填否")
    private String zipcode;

    @ApiModelProperty("营业执照是否长期")
    private Integer is_long_term;

    @ApiModelProperty("营业期限截止日期")
    private Integer business_term;

    @ApiModelProperty("单位传真 必填否")
    private String fax;

    @ApiModelProperty("来源网址")
    private String source_url;

    @ApiModelProperty("来源网址名称")
    private String source_name;

    @ApiModelProperty("注册时间 必填否")
    private Integer dateline;

}
