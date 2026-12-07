package com.egao.common.module.careerCounsel.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author ly
 * @since 2025-04-17
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("counsel_inform_record")
@ApiModel(value="CounselInformRecord对象", description="")
public class CounselInformRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "咨询学生学号")
    @TableField("xh")
    private String xh;

    @ApiModelProperty(value = "通知内容")
    @TableField("content")
    private String content;

    @ApiModelProperty(value = "通知内容")
    @TableField("comment")
    private String comment;

    @ApiModelProperty(value = "通知状态")
    @TableField("state")
    private Integer state;

    @ApiModelProperty(value = "失败信息")
    @TableField("error_msg")
    private String errorMsg;

    @ApiModelProperty(value = "创建时间")
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;
}
