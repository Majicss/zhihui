package com.egao.common.component.hubei.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 职位信息DTO
 * @author lym
 * @date 2024/7/31 9:19
 */
@Data
public class HuBeiJobDTO {

    @ApiModelProperty("单位ID")
    private Integer companyid;

    @ApiModelProperty("职位ID")
    private Integer jobid;

    @ApiModelProperty("职位名称")
    private String jobname;

    @ApiModelProperty("职位类别 使用下发的标准代码")
    private Integer skill;

    @ApiModelProperty("工作城市地区代码 使用下发的标准代码")
    private Integer city;

    @ApiModelProperty("工作详细地点")
    private String address;

    @ApiModelProperty("工作性质 使用下发的标准代码")
    private Integer category;

    @ApiModelProperty("招聘人数")
    private Integer num;

    @ApiModelProperty("薪资 使用下发的标准代码")
    private Integer salary;

    @ApiModelProperty("学历要求 使用下发的标准代码")
    private Integer education;

    @ApiModelProperty("需求专业")
    private String major;

    @ApiModelProperty("职位有效期")
    private Integer validtime;

    @ApiModelProperty("职位详情 2000字以内")
    private String description;

    @ApiModelProperty("招聘联系人")
    private String linkman;

    @ApiModelProperty("招聘联系人电话")
    private String contact;

    @ApiModelProperty("简历接收邮箱")
    private String email;

    @ApiModelProperty("来源职位详情链接地址")
    private String source_url;

    @ApiModelProperty("来源网址名称")
    private String source_name;

    @ApiModelProperty("发布时间")
    private Integer dateline;

}
