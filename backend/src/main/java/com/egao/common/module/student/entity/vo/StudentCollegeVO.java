package com.egao.common.module.student.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 学院学生VO
 * @author lym
 * @date 2022/6/10 21:13
 */
@Data
public class StudentCollegeVO {

    @ApiModelProperty("学院代码")
    private String collegeCode;

    @ApiModelProperty("学院名称")
    private String collegeName;

    @ApiModelProperty("学生人数")
    private Integer studentCount;
}
