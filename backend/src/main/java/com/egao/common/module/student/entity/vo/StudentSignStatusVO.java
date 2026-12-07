package com.egao.common.module.student.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 学生就业状态VO
 * @author lym
 */
@Data
public class StudentSignStatusVO {

    @ApiModelProperty("ID")
    private Integer id;

    @ApiModelProperty("毕业年份")
    private String yearId;
    @ApiModelProperty("就业类型")
    private String signCategory;
    @ApiModelProperty("学院")
    private String collegeName;
    @ApiModelProperty("专业")
    private String majorName;
    @ApiModelProperty("班级号码")
    private String bjhm;
    @ApiModelProperty(value = "学历 1本科 2研究生", notes = "xl 本科对应本科 硕士博士对应研究生")
    private String degree;
    @ApiModelProperty("学历 本硕博")
    private String xl;
    @ApiModelProperty("学号")
    private String xh;
    @ApiModelProperty("姓名")
    private String xm;
    @ApiModelProperty("就业状态 0不可更改 1可更改")
    private String signStatus;
    @ApiModelProperty("就业状态标签")
    private String signStatusLabel;
    @ApiModelProperty("就业状态备注")
    private String signStatusContent;

    @ApiModelProperty("就业状态 省")
    private String signStatusProvince;
    @ApiModelProperty("就业状态 省二")
    private String signStatusProvinceTwo;
    @ApiModelProperty("就业状态 行业")
    private String signStatusIndustry;
    @ApiModelProperty("就业状态 行业二")
    private String signStatusIndustryTwo;
    @ApiModelProperty("就业状态 洲")
    private String signStatusContinent;
    @ApiModelProperty("就业状态 国家")
    private String signStatusCountry;
    @ApiModelProperty("就业状态 学校")
    private String signStatusSchool;
    @ApiModelProperty("就业状态 洲 编码")
    private Integer signStatusContinentCode;
    @ApiModelProperty("就业状态 国家 编码")
    private Integer signStatusCountryCode;
    @ApiModelProperty("就业状态 学校 编码")
    private Integer signStatusSchoolCode;
    @ApiModelProperty("就业状态 具体信息")
    private String signStatusMsg;

}
