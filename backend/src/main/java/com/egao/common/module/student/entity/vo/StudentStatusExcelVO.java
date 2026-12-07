package com.egao.common.module.student.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 学生就业状况excel导出VO
 * @author pyx
 * @Date 2021/6/4
 */
@Data
public class StudentStatusExcelVO {
    @ApiModelProperty("周期")
    private String cycle;
    @ApiModelProperty("总数")
    private Integer sum;

    @ApiModelProperty("未登记（人数-占比-同比）")
    private String data1;
    @ApiModelProperty("已签约")
    private String data2;
    @ApiModelProperty("升学(境内)")
    private String data3;
    @ApiModelProperty("计划继续找工作")
    private String data4;
    @ApiModelProperty("考研复试中")
    private String data5;
    @ApiModelProperty("计划出国出境")
    private String data6;
    @ApiModelProperty("计划继续考研")
    private String data7;
    @ApiModelProperty("计划继续考公务员")
    private String data8;
    @ApiModelProperty("延期毕业")
    private String data9;
    @ApiModelProperty("公务员复试中")
    private String data10;
    @ApiModelProperty("有offer未签约")
    private String data11;
    @ApiModelProperty("没有明确计划")
    private String data12;
    @ApiModelProperty("定向委培")
    private String data13;
    @ApiModelProperty("计划创业")
    private String data14;



}
