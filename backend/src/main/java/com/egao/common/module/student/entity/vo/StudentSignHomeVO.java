package com.egao.common.module.student.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 首页统计VO
 * @author lym
 */
@Data
public class StudentSignHomeVO {

    @ApiModelProperty("签约ID")
    private Integer id;

    @ApiModelProperty("信息状态 0有效 1无效")
    private String state;

    @ApiModelProperty("毕业年份")
    private Integer yearId;
    @ApiModelProperty(value = "学历 1本科 2研究生")
    private String degree;

    @ApiModelProperty("邀约时间 起")
    private Date signInvitedTimeStart;
    @ApiModelProperty("邀约时间 始")
    private Date signInvitedTimeEnd;

    @ApiModelProperty("签约时间 起")
    private Date signTimeStart;
    @ApiModelProperty("签约时间 始")
    private Date signTimeEnd;

    @ApiModelProperty("审核状态 1待审核")
    private String category;


}
