package com.egao.common.module.company.entity.vo;


import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class CompanyFromCodeVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    private Integer id;

    @ApiModelProperty("单位名称")
    private String name;

    @ApiModelProperty("社会统一信用代码 9或18位")
    private String organizationCode;

    @ApiModelProperty("单位性质")
    private String nature;

    @ApiModelProperty("单位性质内容")
    private String natureContent;

    @ApiModelProperty("单位行业")
    private String industry;

    @ApiModelProperty("单位行业内容")
    private String industryContent;

    @ApiModelProperty("单位规模")
    private String scale;

    @ApiModelProperty("单位区县级地区")
    private String syszd;

    @ApiModelProperty("单位区县级地区内容")
    private String syszdContent;

    @ApiModelProperty("单位所在地级别")
    private String companyLevel;

    @ApiModelProperty("单位所在地级别内容")
    private String companyLevelContent;

    @ApiModelProperty("所在省份")
    private String province;

    @ApiModelProperty("所在城市")
    private String city;

    @ApiModelProperty("湖北重点产业")
    private String hbIndustry;

    @ApiModelProperty("湖北重点产业内容")
    private String hbIndustryContent;

    @ApiModelProperty("联系人")
    private String contactName;

    @ApiModelProperty("联系电话")
    private String contactMobile;

    @ApiModelProperty("单位详细地址")
    private String address;

    @ApiModelProperty("邮政编码")
    private String zipCode;

    @ApiModelProperty("添加时间")
    private Date createTime;

    @ApiModelProperty("编辑时间")
    private Date updateTime;
}
