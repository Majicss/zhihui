package com.egao.common.module.student.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 学生id、学号、姓名VO
 * @author lym
 */
@Data
public class StudentTitleVO {

    @ApiModelProperty("学生ID")
    private Integer id;

    @ApiModelProperty("学号")
    private String xh;

    @ApiModelProperty("姓名")
    private String xm;

    @ApiModelProperty("学号&姓名")
    private String title;
}
