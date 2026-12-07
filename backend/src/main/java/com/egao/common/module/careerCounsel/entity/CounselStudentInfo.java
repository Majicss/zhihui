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
@TableName("counsel_student_info")
@ApiModel(value="CounselStudentInfo对象", description="")
public class CounselStudentInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "用户id")
    @TableField("user_id")
    private Integer userId;

    @ApiModelProperty(value = "学号")
    @TableField("xh")
    private String xh;

    @ApiModelProperty(value = "姓名")
    @TableField("xm")
    private String xm;

    @ApiModelProperty(value = "年级")
    @TableField("grade")
    private String grade;

    @ApiModelProperty(value = "学院编号")
    @TableField("college_code")
    private String collegeCode;

    @ApiModelProperty(value = "专业编号")
    @TableField("major_code")
    private String majorCode;

    @ApiModelProperty(value = "未签到次数")
    @TableField("no_signin_count")
    private Integer noSigninCount;

    @ApiModelProperty(value = "最新未签到时间")
    @TableField("latest_no_sign_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date latestNoSignTime;

    @ApiModelProperty(value = "是否被拉黑 0-否 1-是")
    @TableField("blacklist")
    private Integer blacklist;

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


}
