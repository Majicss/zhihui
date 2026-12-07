package com.egao.common.module.recommendation.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 学生就业意愿信息
 * 用于岗位推荐匹配
 *
 * @author AI Assistant
 */
@Data
@ApiModel(description = "学生就业意愿信息")
public class StudentWillingness implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("学生ID")
    private Integer studentId;

    @ApiModelProperty("学号")
    private String xh;

    @ApiModelProperty("学生姓名")
    private String studentName;

    @ApiModelProperty("学历 1=本科 2=研究生")
    private String degree;

    @ApiModelProperty("期望职位列表（多个逗号分隔）")
    private String intenNames;

    @ApiModelProperty("期望工作地区列表（多个逗号分隔）")
    private String intenAddresses;

    @ApiModelProperty("最低期望薪资")
    private Integer intenSalaryMin;

    @ApiModelProperty("最高期望薪资")
    private Integer intenSalaryMax;

    @ApiModelProperty("期望单位性质列表（多个逗号分隔）")
    private String intenNatures;

    @ApiModelProperty("期望单位行业列表（多个逗号分隔）")
    private String intenIndustries;

    @ApiModelProperty("期望单位规模列表（多个逗号分隔）")
    private String intenScales;

    @ApiModelProperty("是否接受推送 0=不接受 1=接受")
    private String pushState;

    @ApiModelProperty("所属学年ID")
    private Integer yearId;

    /**
     * 获取期望职位列表
     */
    public String[] getIntenNameArray() {
        if (intenNames == null || intenNames.isEmpty()) {
            return new String[0];
        }
        return intenNames.split("[,，]");
    }

    /**
     * 获取期望工作地区列表
     */
    public String[] getIntenAddressArray() {
        if (intenAddresses == null || intenAddresses.isEmpty()) {
            return new String[0];
        }
        return intenAddresses.split("[,，]");
    }

    /**
     * 获取期望单位性质列表
     */
    public String[] getIntenNatureArray() {
        if (intenNatures == null || intenNatures.isEmpty()) {
            return new String[0];
        }
        return intenNatures.split("[,，]");
    }

    /**
     * 获取期望单位行业列表
     */
    public String[] getIntenIndustryArray() {
        if (intenIndustries == null || intenIndustries.isEmpty()) {
            return new String[0];
        }
        return intenIndustries.split("[,，]");
    }

    /**
     * 获取期望单位规模列表
     */
    public String[] getIntenScaleArray() {
        if (intenScales == null || intenScales.isEmpty()) {
            return new String[0];
        }
        return intenScales.split("[,，]");
    }
}
