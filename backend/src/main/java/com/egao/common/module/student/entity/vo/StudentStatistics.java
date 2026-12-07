package com.egao.common.module.student.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 生源统计模型
 */
@Data
public class StudentStatistics {

    @ApiModelProperty("学院名称")
    private String collegeName;

    @ApiModelProperty("生源总人数")
    private Integer count;

    @ApiModelProperty("就业意向完成数")
    private Integer questionnaire;
    @ApiModelProperty("就业意向 求职数")
    private Integer questionnaireQz;
    @ApiModelProperty("就业意向 升学数")
    private Integer questionnaireSx;
    @ApiModelProperty("就业意向 考公数")
    private Integer questionnaireKg;
    @ApiModelProperty("就业意向 考研数")
    private Integer questionnaireKy;

    @ApiModelProperty("学生生源完成数")
    private Integer student;

    @ApiModelProperty("学院审核通过数")
    private Integer college;
}
