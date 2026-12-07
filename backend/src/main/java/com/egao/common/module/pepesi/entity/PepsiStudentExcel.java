package com.egao.common.module.pepesi.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * PepsiStudentExcel
 *
 * @author pyx
 * @date 2021/5/14
 */
@ApiModel(description = "学生100件事Excel导出属性")
@Data
public class PepsiStudentExcel {

    @ApiModelProperty("学院")
    private String college;

    @ApiModelProperty("专业")
    private String major;

    @ApiModelProperty("学号")
    private String xh;

    @ApiModelProperty("姓名")
    private String xm;

    @ApiModelProperty("性别")
    private String xb;

    @ApiModelProperty("学历")
    private String xl;

    @ApiModelProperty("未完成")
    private Integer noFinishCount;

    @ApiModelProperty("已完成")
    private Integer finishCount;

    @ApiModelProperty("毕业年份")
    private Integer yearId;

}
