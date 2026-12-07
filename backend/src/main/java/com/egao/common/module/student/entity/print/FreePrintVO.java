package com.egao.common.module.student.entity.print;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 自由职业打印表VO
 * @author lym
 */
@Data
public class FreePrintVO {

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

    @ApiModelProperty("工作内容（或行业）")
    private String freeWorkContent;
    @ApiModelProperty("工作地点")
    private String  freeWorkAddress;

    @ApiModelProperty("年份")
    private Integer yearId;
    @ApiModelProperty("学生姓名")
    private String xm;
    @ApiModelProperty("性别")
    private String xb;
    @ApiModelProperty("学号")
    private String xh;
    @ApiModelProperty("专业")
    private String majorName;
    @ApiModelProperty("学历")
    private String xl;
    @ApiModelProperty("入学前户口所在地")
    private String syszd;
    @ApiModelProperty("联系电话")
    private String mobile;

    @ApiModelProperty("删除标记")
    private Integer deleted;

}
