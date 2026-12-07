package com.egao.common.module.graduateExam.entity;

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
 * @author ld
 * @since 2025-11-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("graduate_exam_situation")
@ApiModel(value="GraduateExamSituation对象", description="")
public class GraduateExamSituation implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "学生id")
    @TableField("student_id")
    private Integer studentId;

    @ApiModelProperty(value = "报考年份")
    @TableField("year_id")
    private Integer yearId;

    @ApiModelProperty(value = "姓名")
    @TableField("xm")
    private String xm;

    @ApiModelProperty(value = "学号")
    @TableField("xh")
    private String xh;

    @ApiModelProperty(value = "学院")
    @TableField("college_code")
    private String collegeCode;

    @ApiModelProperty(value = "专业")
    @TableField("major_code")
    private String majorCode;

    @ApiModelProperty(value = "考研报名学校")
    @TableField("intended_school_code")
    private String intendedSchoolCode;

    @ApiModelProperty(value = "考研报名专业")
    @TableField("intended_major_code")
    private String intendedMajorCode;

    @ApiModelProperty(value = "考研报名情况，1-本校本专业，2-本校跨专业，3-外校本专业，4-外校跨专业")
    @TableField("registration_status")
    private Integer registrationStatus;

    @ApiModelProperty(value = "是否参与研究生考试，0-是，1-否")
    @TableField("is_participate_exam")
    private Integer isParticipateExam;

    @ApiModelProperty(value = "考研分数")
    @TableField("exam_score")
    private Integer examScore;

    @ApiModelProperty(value = "是否预估能够进入复试，0-是，1-否")
    @TableField("expected_interview")
    private Integer expectedInterview;

    @ApiModelProperty(value = "是否计划二战（初试阶段），0-是，1-否")
    @TableField("plan_second_pre")
    private Integer planSecondPre;

    @ApiModelProperty(value = "是否进入复试，0-是，1-否")
    @TableField("is_enter_interview")
    private Integer isEnterInterview;

    @ApiModelProperty(value = "是否录取，0-是，1-否")
    @TableField("is_admitted")
    private Integer isAdmitted;

    @ApiModelProperty(value = "是否决定二战（复试阶段），0-是，1-否")
    @TableField("plan_second_re")
    private Integer planSecondRe;

    @TableField("create_time")
    private Date createTime;

    @TableField("update_time")
    private Date updateTime;

    @ApiModelProperty(value = "逻辑删除，0-正常，1-删除")
    @TableField("deleted")
    @TableLogic
    private Integer deleted;


}
