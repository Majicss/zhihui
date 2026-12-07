package com.egao.common.module.guidance.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 就业讲座报名信息实体类
 * @author pyx
 */
@Data
@ApiModel(description = "就业讲座报名")
@TableName("lecture_apply")
public class LectureApply implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("就业讲座报名")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("讲座id")
    private Integer lectureId;

    @ApiModelProperty("讲座名称")
    @TableField(exist = false)
    private String lectureName;

    @ApiModelProperty("学生id")
    private Integer studentId;

    @ApiModelProperty("学号")
    @TableField(exist = false)
    private String studentCode;

    @ApiModelProperty("学生姓名")
    @TableField(exist = false)
    private String studentName;

    @ApiModelProperty("学生所在学院")
    @TableField(exist = false)
    private String collegeName;

    @ApiModelProperty("学生专业")
    @TableField(exist = false)
    private String majorName;

    @ApiModelProperty("联系电话")
    @TableField(exist = false)
    private String studentMobile;

    @ApiModelProperty("审核状态(0待审核 1审核通过 2审核不通过 3取消报名)")
    private Integer state;

    @ApiModelProperty("是否签到(0是 1否)")
    private Integer signIn;

    @ApiModelProperty("审核备注")
    private String content;

    @ApiModelProperty("报名时间")
    private Date createTime;

    @ApiModelProperty("修改时间")
    private Date updateTime;

    @ApiModelProperty("逻辑删除")
    @TableLogic
    private Integer deleted;

    @ApiModelProperty("讲座id")
    private String oldId;

    @ApiModelProperty("讲座id")
    private String oldLecture;

    @ApiModelProperty("字符串ID集合")
    @TableField(exist = false)
    private String ids;
}
