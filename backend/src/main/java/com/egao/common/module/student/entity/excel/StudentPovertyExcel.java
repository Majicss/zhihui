package com.egao.common.module.student.entity.excel;

import cn.hutool.core.date.DatePattern;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 学生贫困信息Excel导出属性
 * @author lym
 */
@ApiModel(description = "学生贫困信息Excel导出属性")
@Data
public class StudentPovertyExcel {

    @ApiModelProperty("学校")
    public String schoolName;

    @ApiModelProperty("学院")
    public String collegeName;

    @ApiModelProperty("专业")
    public String majorName;

    @ApiModelProperty("学号")
    public String xh;

    @ApiModelProperty("姓名")
    public String xm;

    @ApiModelProperty("性别")
    public String xb;

    @ApiModelProperty("学历")
    public String xl;

    @ApiModelProperty("身份证号码")
    public String sfzhm;

    @ApiModelProperty("考生号")
    public String ksh;

    @ApiModelProperty("生源地区")
    public String syszd;

    @ApiModelProperty("联系方式")
    public String mobile;


    @ApiModelProperty("是否填报 0.已填报 1.未填报")
    private String fill;

    @ApiModelProperty("家庭联系人姓名")
    private String homeName;
    @ApiModelProperty("贫困状况 SELECT")
    private String povertyType;
    @ApiModelProperty("帮扶状况 SELECT")
    private String helpType;
    @ApiModelProperty("帮扶措施")
    private String helpMeasures;
    @ApiModelProperty("家庭电话")
    private String homeMobile;
    @ApiModelProperty("学校帮扶责任人")
    private String schoolTeacher;
    @ApiModelProperty("职务")
    private String schoolTeacherPosition;
    @ApiModelProperty("帮扶人电话")
    private String schoolTeacherMobile;

    @ApiModelProperty("意向类别 SELECT")
    private String intenType;
    @ApiModelProperty("意向地区 SELECT")
    private String intenArea;
    @ApiModelProperty("意向单位行业 SELECT")
    private String intenIndustry;
    @ApiModelProperty("意向职位类别 SELECT")
    private String intenJobCategory;

    @ApiModelProperty("学校推荐单位1")
    private String companyOne;
    @ApiModelProperty("学校推荐单位1所在地 SELECT")
    private String companyOneArea;
    @ApiModelProperty("单位1岗位名称")
    private String companyOnePosition;
    @ApiModelProperty("是否在单位1就业 SELECT")
    private String companyOneJoin;
    @ApiModelProperty("推荐单位1时间")
    private String companyOneTime;
    @ApiModelProperty("不去单位1就业原因")
    private String companyOneExit;

    @ApiModelProperty("学校推荐单位2")
    private String companySecond;
    @ApiModelProperty("学校推荐单位2所在地 SELECT syszd")
    private String companySecondArea;
    @ApiModelProperty("单位2岗位名称")
    private String companySecondPosition;
    @ApiModelProperty("是否在单位2就业 SELECT")
    private String companySecondJoin;
    @ApiModelProperty("推荐单位2时间")
    private String companySecondTime;
    @ApiModelProperty("不去单位2就业原因")
    private String companySecondExit;

    @ApiModelProperty("学校推荐单位3")
    private String companyThird;
    @ApiModelProperty("学校推荐单位3所在地 SELECT syszd")
    private String companyThirdArea;
    @ApiModelProperty("单位3岗位名称")
    private String companyThirdPosition;
    @ApiModelProperty("是否在单位3就业 SELECT")
    private String companyThirdJoin;
    @ApiModelProperty("推荐单位3时间")
    private String companyThirdTime;
    @ApiModelProperty("不去单位3就业原因")
    private String companyThirdExit;

    @ApiModelProperty("最终就业类型 SELECT")
    private String finallyJobType;
    @ApiModelProperty("最终确定的就业去向")
    private String finallyJobWhere;
    @ApiModelProperty("暂不就业理由")
    private String noJobReason;
}
