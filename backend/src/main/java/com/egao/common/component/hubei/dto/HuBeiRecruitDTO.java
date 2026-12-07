package com.egao.common.component.hubei.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 招聘公告DTO
 * @author lym
 * @date 2024/7/31 11:46
 */
@Data
public class HuBeiRecruitDTO {

    @ApiModelProperty("来源招聘公告表主键id")
    private Integer pid;

    @ApiModelProperty("单位表主键id")
    private Integer companyid;

    @ApiModelProperty("招聘公告名称")
    private String title;

    @ApiModelProperty("工作城市地区代码")
    private String city;

    @ApiModelProperty("工作城市地区中文")
    private String city_zh;

    @ApiModelProperty("招聘公告有效期")
    private Integer validtime;

    @ApiModelProperty("招聘公告详情")
    private String description;

    @ApiModelProperty("招聘公告名称")
    private String source_url;

    @ApiModelProperty("来源网址名称")
    private String source_name;

    @ApiModelProperty("发布时间")
    private Integer dateline;

    @ApiModelProperty("招聘公告名称")
    private List<HuBeiJobsDTO> jobs;

}
