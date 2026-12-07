package com.egao.common.module.student.entity.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 学生简历
 * @author dl
 */
@Data
public class StudentResumeVO {

    @ApiModelProperty("编号")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("学生id")
    private Integer studentId;

    @ApiModelProperty("学生姓名")
    private String studentName;

    @ApiModelProperty("学生照片")
    private String photo;
    @ApiModelProperty("学生照片预览地址")
    private String photoPreview;

    @ApiModelProperty("是否显示政治面貌：1：否 0：是")
    private String isView;

    @ApiModelProperty("自我评价")
    private String evaluation;

    @ApiModelProperty("基本素质 0：已填；1：未填")
    private String basicQuality;

    @ApiModelProperty("专业能力 0：已填；1：未填")
    private String majorAbility;

    @ApiModelProperty("基础能力 0：已填；1：未填")
    private String basicAbility;

    @ApiModelProperty("实践能力 0：已填；1：未填")
    private String practiceAbility;

    @ApiModelProperty("组织协调能力 0：已填；1：未填")
    private String organizeAbility;

    @ApiModelProperty("创新能力 0：已填；1：未填")
    private String innovateAbility;

    @ApiModelProperty("学习能力 0：已填；1：未填")
    private String studyAbility;

    @ApiModelProperty("用户编号")
    private Integer userId;

    List<StudentResumeItemVO> list;
}
