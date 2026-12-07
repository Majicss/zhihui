package com.egao.common.module.student.entity.excel;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 就业状态Excel导出模型
 * @author lym
 */
@ApiModel(description = "就业状态Excel导出模型")
@Data
public class StudentStatusExcel {

    @ApiModelProperty("毕业年份")
    public String yearId;
    @ApiModelProperty("学院")
    public String collegeName;
    @ApiModelProperty("专业")
    public String majorName;
    @ApiModelProperty("班级")
    public String bjhm;
    @ApiModelProperty("学号")
    public String xh;
    @ApiModelProperty("姓名")
    public String xm;
    @ApiModelProperty("学历 本科研究生")
    public String degree;
    @ApiModelProperty("就业状态标签")
    private String signStatusLabel;

    @ApiModelProperty("就业状态 意向省")
    private String signStatusProvince;
    @ApiModelProperty("就业状态 意向省二")
    private String signStatusProvinceTwo;
    @ApiModelProperty("就业状态 意向行业")
    private String signStatusIndustry;
    @ApiModelProperty("就业状态 意向行业二")
    private String signStatusIndustryTwo;
    @ApiModelProperty("就业状态 洲")
    private String signStatusContinent;
    @ApiModelProperty("就业状态 国家")
    private String signStatusCountry;
    @ApiModelProperty("就业状态 学校")
    private String signStatusSchool;
    @ApiModelProperty("就业状态 具体信息")
    private String signStatusMsg;

    @ApiModelProperty("就业状态备注")
    private String signStatusContent;

}
