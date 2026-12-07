package com.egao.common.module.world.vo;

import cn.hutool.core.date.DatePattern;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 济世杯学生报名VO
 * @author root
 */
@Data
public class WorldGameStudentVO {

    @ApiModelProperty("主键编号")
    private Integer id;

    @ApiModelProperty("济世杯ID")
    private Integer worldGameId;

    @ApiModelProperty("学生ID")
    private Integer studentId;

    @ApiModelProperty("姓名")
    private String xm;

    @ApiModelProperty("学号")
    private String xh;

    @ApiModelProperty("性别")
    private String xb;

    @ApiModelProperty("学院")
    private String collegeName;

    @ApiModelProperty("专业")
    private String majorName;

    @ApiModelProperty("政治面貌")
    private String zzmm;

    @ApiModelProperty("手机号")
    private String mobile;

    @ApiModelProperty(value = "报名状态", notes = "0成功 1审核不通过 2待审核")
    private String state;

    @ApiModelProperty(value = "获奖级别", notes =" 1 一等奖，2 二等奖，3 三等奖，4 优秀奖")
    private String prizeLevel;

    @ApiModelProperty(value = "比赛状态", notes = "1报名 2复赛 3决赛")
    private String gameState;

    @ApiModelProperty("备注")
    private String remarks;

    @ApiModelProperty("报名时间")
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_MINUTE_PATTERN)
    private Date createTime;

    @ApiModelProperty("签到状态 0签到 1未签到")
    private String sign;

    @ApiModelProperty("得分")
    private String score;

    @ApiModelProperty("签到时间")
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_MINUTE_PATTERN)
    private Date signDate;

    @ApiModelProperty("查询获奖 true查询")
    private Boolean selectPrize;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("开始时间")
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date startTime;

    @ApiModelProperty("结束时间")
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date endTime;

    @ApiModelProperty("学生上传附件名称")
    private String fileName;

    @ApiModelProperty("学生上传附件地址")
    private String fileUrl;

    @ApiModelProperty("举办地点")
    private String address;

    @ApiModelProperty("截止报名时间")
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date closeTime;

    @ApiModelProperty("取消备注")
    private String cancelContent;

}
