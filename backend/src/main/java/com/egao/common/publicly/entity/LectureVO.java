package com.egao.common.publicly.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 就业讲座VO
 * @author pyx
 */
@Data
public class LectureVO {
    @ApiModelProperty("编号")
    private Integer id;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date startTime;

    @ApiModelProperty("结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date endTime;

    @ApiModelProperty("报名人数")
    private Integer applyAllNum;

    @ApiModelProperty("报名截止时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date applyEndTime;

    @ApiModelProperty("举办地点")
    private String holdAddress;

    @ApiModelProperty("报名人数限制")
    private Integer applyNum;

    @ApiModelProperty("报名状态 0未截止 1截止报名")
    private Integer applyState;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date createTime;
}
