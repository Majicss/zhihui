package com.egao.common.module.student.entity.print;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 自主创业打印表VO
 * @author lym
 */
@Data
public class VenturePrintVO {

    @ApiModelProperty("主键")
    private Integer id;
    @ApiModelProperty("用户ID")
    private Integer userId;

    @ApiModelProperty(value = "打印状态 0有效 1无效", notes = "有效：签约审核通过，派遣信息审核通过或改派审核通过。否则无效")
    private String printState;

    @ApiModelProperty("信息状态 0有效 1无效")
    private String state;
    @ApiModelProperty("就业方式 7种")
    private String signCategory;
    @ApiModelProperty("签约审核状态")
    private String signState;
    @ApiModelProperty("派遣信息审核状态")
    private String dispatchState;

    @ApiModelProperty("信息编号")
    private String serialNumber;
    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("情况说明")
    private String ventureExplain;
    @ApiModelProperty("实体名称")
    private String ventureCompanyName;
    @ApiModelProperty("经营范围")
    private String ventureComapnyScope;
    @ApiModelProperty("经营场所")
    private String ventureComapnyPlace;
    @ApiModelProperty("工商登记注册")
    private String ventureBusinessRegistered;
    @ApiModelProperty("营业执照注册号")
    private String dealCompanyOrganizationCode;
    @ApiModelProperty("注册时间")
    private String ventureRegisteredTime;
    @ApiModelProperty("网址")
    private String ventureWebsite;

    @ApiModelProperty("年份")
    private Integer yearId;
    @ApiModelProperty("学生姓名")
    private String xm;
    @ApiModelProperty("性别")
    private String xb;
    @ApiModelProperty("身份证号码")
    private String sfzhm;
    @ApiModelProperty("专业")
    private String majorName;
    @ApiModelProperty("学历")
    private String xl;
    @ApiModelProperty("联系电话")
    private String mobile;

    @ApiModelProperty("逻辑删除 0正常 1删除")
    private Integer deleted;
}
