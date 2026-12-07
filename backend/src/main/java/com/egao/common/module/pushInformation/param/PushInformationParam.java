package com.egao.common.module.pushInformation.param;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author lym
 * @date 2024/8/23 10:34
 */
@ApiModel(description = "推送信息查询参数")
@Data
public class PushInformationParam {

    @ApiModelProperty("推送状态")
    private Integer pushState;

    @ApiModelProperty("信息类型")
    private Integer category;

    @ApiModelProperty(value = "信息ID", notes = "招聘信息、宣讲会、空中宣讲会")
    private Integer businessId;

    @ApiModelProperty("接收学生ID")
    private Integer studentId;

    @ApiModelProperty("发布信息单位ID")
    private Integer companyId;

    @ApiModelProperty("查看状态")
    private Integer readState;

    @ApiModelProperty("发送简历状态")
    private Integer resumeState;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("学生年份")
    private Integer yearId;

    @ApiModelProperty("学号")
    private String xh;

    @ApiModelProperty("姓名")
    private String xm;

    @ApiModelProperty("学院名称")
    private String collegeName;

    @ApiModelProperty("专业名称")
    private String majorName;
}
