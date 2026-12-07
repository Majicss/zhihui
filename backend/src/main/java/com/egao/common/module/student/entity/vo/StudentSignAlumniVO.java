package com.egao.common.module.student.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 学生签约仅供校友使用模型
 * @author lym
 */
@Data
public class StudentSignAlumniVO {

    @ApiModelProperty("就业方式名称")
    private String signCategoryName;

    @ApiModelProperty("学院名称")
    private String collegeName;

    @ApiModelProperty("学历层次")
    private String xl;

    @ApiModelProperty("姓名")
    private String xm;

    @ApiModelProperty("性别")
    private String xb;

    @ApiModelProperty("专业")
    private String majorName;

    @ApiModelProperty("班级")
    private String className;

    @ApiModelProperty("学号")
    private String xh;

    @ApiModelProperty("手机号")
    private String mobile;

    @ApiModelProperty("E-mail地址")
    private String email;

    @ApiModelProperty("QQ号")
    private String qq;

    @ApiModelProperty("工作单位名称")
    private String companyName;

    @ApiModelProperty("工作单位电话")
    private String companyMobile;

    @ApiModelProperty("工作单位通讯地址")
    private String companyAddress;

    @ApiModelProperty("工作单位所在省市")
    private String companyArea;

    @ApiModelProperty("生源地区")
    private String syszd;

    @ApiModelProperty("生源省份")
    private String province;

    @ApiModelProperty("升学 录取院校名称")
    private String studySchoolName;

    @ApiModelProperty("升学 录取院校所在地")
    private String studySchoolAddress;
}
