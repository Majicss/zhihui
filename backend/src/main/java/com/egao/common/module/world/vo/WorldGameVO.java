package com.egao.common.module.world.vo;

import cn.hutool.core.date.DatePattern;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 济世杯VO
 * @author root
 */
@Data
public class WorldGameVO {

    @ApiModelProperty("主键编号")
    private Integer id;

    @ApiModelProperty("承办人用户id")
    private Integer userId;

    @ApiModelProperty("封面图")
    private String imgUrl;

    @ApiModelProperty("是否需要附件 0需要，1不需要")
    private Integer world;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("举办地点")
    private String address;

    @ApiModelProperty("开始时间")
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_MINUTE_PATTERN)
    private Date startTime;

    @ApiModelProperty("结束时间")
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_MINUTE_PATTERN)
    private Date endTime;

    @ApiModelProperty("截止报名时间")
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_MINUTE_PATTERN)
    private Date closeTime;

    @ApiModelProperty("报名人数限制")
    private Integer number;

    @ApiModelProperty("报名人数")
    private Integer studentCount;

    @ApiModelProperty("报名取消人数")
    private Integer studentNoCount;

    @ApiModelProperty("添加人")
    private String createBy;

    @ApiModelProperty("添加时间")
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_PATTERN)
    private Date createTime;

    @ApiModelProperty("承办人姓名")
    private String name;
}
