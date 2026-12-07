package com.egao.common.module.recommendation.entity;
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
 * @since 2025-03-28
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("recommendation_undergraduate_employment")
@ApiModel(value="RecommendationUndergraduateEmployment对象", description="")
public class RecommendationUndergraduateEmployment implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @TableField("user_id")
    private Integer userId;

    @ApiModelProperty(value = "学院编码")
    @TableField("college_code")
    private String collegeCode;

    @ApiModelProperty("学号")
    @TableField("xh")
    private String xh;

    @ApiModelProperty("姓名")
    @TableField("xm")
    private String xm;

    @ApiModelProperty(value = "照片")
    @TableField("photo")
    private String photo;

    @ApiModelProperty(value = "学历")
    @TableField("degree")
    private String degree;

    @ApiModelProperty(value = "爱好特长")
    @TableField("hobby_specialty")
    private String hobbySpecialty;

    @ApiModelProperty(value = "个人技能")
    @TableField("skills")
    private String skills;

    @ApiModelProperty(value = "社会实践经历及任职情况")
    @TableField("social_practice_and_position")
    private String socialPracticeAndPosition;

    @ApiModelProperty(value = "获奖及发表作品情况")
    @TableField("awards_and_publications")
    private String awardsAndPublications;

    @ApiModelProperty(value = "个人自荐和求职意愿")
    @TableField("self_recommendation_and_job_intention")
    private String selfRecommendationAndJobIntention;

    @ApiModelProperty(value = "学院审核状态   0-未提交 1-未审核  2-审核通过  3-审核不通过")
    @TableField("status")
    private Integer status;

    @ApiModelProperty(value = "学院审核人")
    @TableField("review_user")
    private Integer reviewUser;

    @ApiModelProperty(value = "学院审核意见")
    @TableField("review_comment")
    private String reviewComment;

    @ApiModelProperty(value = "学院审核时间")
    @TableField("review_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;

    @ApiModelProperty(value = "学院联系电话")
    @TableField("college_phone")
    private String collegePhone;

    @ApiModelProperty(value = "学校盖章时间")
    @TableField("school_recommendation_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date schoolRecommendationTime;

    @TableField("gen_flag")
    private Integer genFlag;

    @TableField("rpt_url")
    private String rptUrl;

    @ApiModelProperty(value = "创建时间")
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @ApiModelProperty(value = "修改时间")
    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    @ApiModelProperty(value = "逻辑删除 0否 1是")
    @TableField("deleted")
    @TableLogic
    private Integer deleted;
}
