package com.egao.common.module.counsel.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author lym
 * @date 2022/1/24 16:58
 */
@Data
@ApiModel(description = "预约咨询学生反馈")
@TableName("counsel_student_feedback")
public class CounselStudentFeedback implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("预约咨询学生ID")
    private Integer counselStudentId;

    @ApiModelProperty("预约安排")
    private String a;

    @ApiModelProperty("咨询态度")
    private String b;

    @ApiModelProperty("咨询时间")
    private String c;

    @ApiModelProperty("咨询水平")
    private String d;

    @ApiModelProperty("您认为本次活动对自身职业发展帮助程度")
    private String e;

    @ApiModelProperty("您是否愿意向身边的同学推荐CAC工作室")
    private String f;

    @ApiModelProperty("如有不满意，请说明具体原因")
    private String g;

    @ApiModelProperty("您对CAC工作室的其他建议")
    private String h;

    @ApiModelProperty("添加时间")
    private Date createTime;

    @ApiModelProperty("是否删除 0否 1是")
    @TableLogic
    private Integer deleted;
}
