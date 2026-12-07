package com.egao.common.module.symposium.entity;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 座谈会记录表
 * </p>
 *
 * @author ly
 * @since 2025-07-07
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("symposium")
@ApiModel(value="Symposium对象", description="座谈会记录表")
public class Symposium implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "会议主题")
    @TableField("topic")
    private String topic;

    @ApiModelProperty(value = "会议日期")
    @TableField("meeting_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date meetingDate;

    @ApiModelProperty(value = "会议时间")
    @TableField("meeting_time")
    private String meetingTime;

    @ApiModelProperty(value = "会议地点")
    @TableField("location")
    private String location;

    @ApiModelProperty(value = "会议主持人")
    @TableField("host")
    private String host;

    @ApiModelProperty(value = "会议议程内容")
    @TableField("agenda")
    private String agenda;

    @ApiModelProperty(value = "单位参会名单")
    @TableField("external_attendees")
    private String externalAttendees;

    @ApiModelProperty(value = "校内参会名单")
    @TableField("internal_attendees")
    private String internalAttendees;

    @ApiModelProperty(value = "附件")
    @TableField("attachment")
    private String attachment;

    @ApiModelProperty(value = "相关链接")
    @TableField("news_link")
    private String newsLink;

    @ApiModelProperty(value = "创建时间")
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    @ApiModelProperty(value = "删除标记(0-否,1-是)")
    @TableField("deleted")
    @TableLogic
    private Boolean deleted;


}
