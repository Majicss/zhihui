package com.egao.common.module.wenlanJobFair.entity;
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
 * 文澜职汇活动信息表
 * </p>
 *
 * @author ly
 * @since 2025-06-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("wenlan_job_fair")
@ApiModel(value="WenlanJobFair", description="文澜职汇活动信息表")
public class WenlanJobFair implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "自增ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "学院代码")
    @TableField("college_code")
    private String collegeCode;

    @ApiModelProperty(value = "活动名称")
    @TableField("activity_name")
    private String activityName;

    @ApiModelProperty(value = "举办时间")
    @TableField("event_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date eventTime;

    @ApiModelProperty(value = "参加活动用人单位名称")
    @TableField("company_name")
    private String companyName;

    @ApiModelProperty(value = "是否联办(0-否,1-是)")
    @TableField("is_joint")
    private Integer isJoint;

    @ApiModelProperty(value = "联办学院代码")
    @TableField("joint_college_code")
    private String jointCollegeCode;

    @ApiModelProperty(value = "新闻稿链接")
    @TableField("news_link")
    private String newsLink;

    @ApiModelProperty(value = "创建时间")
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    @ApiModelProperty(value = "删除标记(0-未删除,1-已删除)")
    @TableField("deleted")
    @TableLogic
    private Integer deleted;


}
