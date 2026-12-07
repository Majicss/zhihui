package com.egao.common.component.elasticsearch.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * ElasticSearch 数据VO
 * @author lym
 */
@Data
public class ElasticPushMsgFormVO {

    @ApiModelProperty("业务类型（1：招聘；2：宣讲会；3：空中宣讲会）")
    private String type;

    @ApiModelProperty("时间范围")
    private String applyTime;

    @ApiModelProperty("院系编码")
    private String collegeCode;

    @ApiModelProperty("是否已读")
    private String readFlag;

    @ApiModelProperty("是否发送简历")
    private String resumeFlag;

    @ApiModelProperty("统计条件")
    private String key;

    @ApiModelProperty("年份ID编码")
    private Integer yearId;

    @ApiModelProperty("单位编号")
    private Integer companyId;

    @ApiModelProperty("学生编号编号")
    private Integer studentId;

    @ApiModelProperty("学生编号编号")
    private Integer businessId;
}
