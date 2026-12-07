package com.egao.common.module.careerCounsel.entity;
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
 * 
 * </p>
 *
 * @author ly
 * @since 2025-04-17
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("counsel_record")
@ApiModel(value="CounselRecord对象", description="")
public class CounselRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "咨询学生id")
    @TableField("user_id")
    private Integer userId;

    @ApiModelProperty(value = "咨询信息id")
    @TableField("counsel_info_id")
    private Integer counselInfoId;

    @ApiModelProperty(value = "咨询类型")
    @TableField("counsel_type")
    private String counselType;

    @ApiModelProperty(value = "咨询师姓名")
    @TableField("teacher_name")
    private String teacherName;

    @ApiModelProperty(value = "咨询内容")
    @TableField("counsel_content")
    private String counselContent;

    @ApiModelProperty(value = "附件url")
    @TableField("attachment_url")
    private String attachmentUrl;

    @ApiModelProperty(value = "咨询日期")
    @TableField("counsel_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date counselDate;

    @ApiModelProperty(value = "咨询时间")
    @TableField("counsel_time")
    private String counselTime;

    @ApiModelProperty(value = "咨询地点")
    @TableField("counsel_place")
    private String counselPlace;

    @ApiModelProperty(value = "0-未取消 1-取消 2-待审核 3-审核通过 4-审核不通过 5-已签到 6-未签到 7-已反馈")
    @TableField("status")
    private Integer status;

    @ApiModelProperty(value = "创建时间")
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @ApiModelProperty(value = "修改时间")
    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    @ApiModelProperty(value = "逻辑删除 0-否 1-是")
    @TableField("deleted")
    @TableLogic
    private Integer deleted;

    @ApiModelProperty(value ="审核人")
    @TableField("review_user")
    private Integer reviewUser;

    @ApiModelProperty(value = "审核意见")
    @TableField("review_comment")
    private String reviewComment;

    @ApiModelProperty(value = "审核时间")
    @TableField("review_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;

    @ApiModelProperty(value ="签到人")
    @TableField("sign_user")
    private Integer signUser;

    @ApiModelProperty(value = "签到时间")
    @TableField("sign_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date signTime;

    @ApiModelProperty(value = "完成咨询时间")
    @TableField("finish_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date finishTime;

}
