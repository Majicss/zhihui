package com.egao.common.module.marketPush.param;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author lym
 * @date 2024/5/27 14:38
 */
@Data
public class MarketPushParams {

    @ApiModelProperty(value = "学号")
    private String xh;

    @ApiModelProperty(value = "性别")
    private List<String> sex;

    @ApiModelProperty(value = "毕业年份")
    private List<String> yearId;

    @ApiModelProperty(value = "学院")
    private List<String> collegeCode;

    @ApiModelProperty(value = "专业")
    private List<String> majorCode;

    @ApiModelProperty(value = "班级")
    private List<String> bjhm;

    @ApiModelProperty(value = "学历")
    private List<String> xl;

    @ApiModelProperty(value = "学位")
    private List<String> xw;

    @ApiModelProperty(value = "学位类别")
    private List<String> xwlb;

    @ApiModelProperty(value = "政治面貌")
    private List<String> zzmm;

    @ApiModelProperty(value = "民族")
    private List<String> mz;

    @ApiModelProperty(value = "培养方式")
    private List<String> pyfs;

    @ApiModelProperty(value = "城乡生源")
    private List<String> cxsy;

    @ApiModelProperty(value = "学习方式")
    private List<String> xxfs;

    @ApiModelProperty(value = "生源地区")
    private List<String> syszd;

    @ApiModelProperty(value = "专项计划")
    private List<String> zxjh;

    @ApiModelProperty(value = "学籍状态")
    private List<String> xjzt;

    @ApiModelProperty(value = "精准帮扶对象标志")
    private List<String> jzbfdxbz;

    @ApiModelProperty(value = "困难生类别")
    private List<String> knslb;

    @ApiModelProperty(value = "婚姻状况")
    private List<String> hyzk;

    @ApiModelProperty(value = "通知内容")
    private String content;

    @ApiModelProperty("备注")
    private String remark;
}
