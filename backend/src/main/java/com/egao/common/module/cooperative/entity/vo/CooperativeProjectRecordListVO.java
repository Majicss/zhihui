package com.egao.common.module.cooperative.entity.vo;

import cn.hutool.core.date.DatePattern;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 产教融合项目记录集合VO对象
 * @author root
 */
@Data
public class CooperativeProjectRecordListVO {

    @ApiModelProperty("主键编号")
    private Integer id;

    @ApiModelProperty("项目活动ID")
    private Integer cooperativeProjectActivityId;

    @ApiModelProperty("角色")
    private String role;

    @ApiModelProperty("操作")
    private String operate;

    @ApiModelProperty("操作说明")
    private String content;

    @ApiModelProperty("活动类型")
    private String type;

    @ApiModelProperty("活动标题")
    private String title;

    @ApiModelProperty("操作人姓名")
    private String createBy;

    @ApiModelProperty("操作时间")
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_MINUTE_PATTERN)
    private Date createTime;
}
