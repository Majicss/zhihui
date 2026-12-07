package com.egao.common.module.student.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 学生毕业去向登记确认VO
 * @author lym
 * @date 2022/6/10 21:09
 */
@Data
public class StudentSignConfirmVO {

    @ApiModelProperty("学院代码")
    private String collegeCode;

    @ApiModelProperty("学院名称")
    private String collegeName;

    @ApiModelProperty("学生人数")
    private Integer studentCount;

    @ApiModelProperty("已确认人数")
    private Integer confirmCount;

    @ApiModelProperty("未确认人数")
    private Integer confirmNoCount;

    public StudentSignConfirmVO() {}

    public StudentSignConfirmVO(String collegeCode, String collegeName, Integer studentCount) {
        this.collegeCode = collegeCode;
        this.collegeName = collegeName;
        this.studentCount = studentCount;
    }
}
