package com.egao.common.component.hubei.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 招聘公告、宣讲会等下属职位
 * @author lym
 * @date 2024/7/31 11:51
 */
@Data
public class HuBeiJobsDTO {

    @ApiModelProperty("职位表主键id")
    private Integer jobid;

    @ApiModelProperty("职位名称")
    private String job_name;

    @ApiModelProperty("专业要求")
    private String major;

    @ApiModelProperty("招聘人数")
    private Integer nums;

    @ApiModelProperty("薪资")
    private Integer treatment;

    @ApiModelProperty("学历要求")
    private Integer education;

    @ApiModelProperty("工作性质")
    private Integer category;

    @ApiModelProperty("来源职位详情链接地址")
    private String source_url;
}
