package com.egao.common.module.employRecord.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @Description:
 * @Author: Athrun
 * @Date: 2025/06/21
 * @Version 1.0
 */
@Data
public class EmployRecordParam {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "毕业年份")
    private Integer yearId;

    @ApiModelProperty(value = "学院编号")
    private String collegeCode;

    @ApiModelProperty(value = "副学院编号")
    private String secCollegeCode;

    @ApiModelProperty(value = "学号-姓名")
    private String con;

    @ApiModelProperty(value = "专业编号")
    private String majorCode;

    @ApiModelProperty(value = "是否就业, 0-未填写, 1-是, 2-否")
    private Integer employFlag;

    @ApiModelProperty(value = "是否签约, 0-未填写, 1-是, 2-否")
    private Integer signFlag;

    @ApiModelProperty(value = "就业去向（00:无 10:协议就业 12:灵活就业 70:待就业 75:自主创业 76:自由职业 80:升学(境内) 85:出国出境）")
    private String employmentType;

    @ApiModelProperty(value = "就业目标,0-未填写,1-求职,2-考研,3-考公,4-留学,5-其他")
    private Integer unemploymentType;

    @ApiModelProperty(value = "起始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTimeStart;

    @ApiModelProperty(value = "结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTimeEnd;

    @ApiModelProperty(value = "学历")
    private String degree;

    @ApiModelProperty(value = "辅导员id")
    private Integer collegeUserId;

    @ApiModelProperty(value = "就业困难, 0-否, 1-是")
    private Integer troubleFlag;
}
