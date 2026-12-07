package com.egao.common.component.hubei.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 宣讲会DTO
 * @author lym
 * @date 2024/7/31 11:55
 */
@Data
public class HuBeiPreachDTO {

    @ApiModelProperty("来源宣讲会表主键id")
    private Integer xid;

    @ApiModelProperty("单位表主键id")
    private Integer companyid;

    @ApiModelProperty("宣讲会名称")
    private String title;

    @ApiModelProperty("举办学校名称")
    private String school;

    @ApiModelProperty("举办地址")
    private String address;

    @ApiModelProperty("举办日期")
    private Integer date;

    @ApiModelProperty("举办开始时间 如08:00")
    private String starttime;

    @ApiModelProperty("举办结束时间 如10:00")
    private String endtime;

    @ApiModelProperty("宣讲会类型 使用下发的标准代码")
    private String type;

    @ApiModelProperty("宣讲会详情")
    private String description;

    @ApiModelProperty("招聘联系人")
    private String linkman;

    @ApiModelProperty("招聘联系人电话")
    private String contact;

    @ApiModelProperty("简历投递邮箱")
    private String email;

    @ApiModelProperty("来源宣讲会详情链接地址")
    private String source_url;

    @ApiModelProperty("来源网址名称")
    private String source_name;

    @ApiModelProperty("发布时间 10位标准时间戳")
    private Integer dateline;

    @ApiModelProperty("关联招聘职位信息")
    private List<HuBeiJobsDTO> jobs;
}
