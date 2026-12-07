package com.egao.common.module.student.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 学生签约统计模型
 * @author lym
 */
@Data
public class StudentSignBlankCountStatistics implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("学院名称")
    private String collegeName;

    @ApiModelProperty("学院代码")
    private String collegeCode;

    @ApiModelProperty("该状态总人数")
    private Integer totalCount;
}
