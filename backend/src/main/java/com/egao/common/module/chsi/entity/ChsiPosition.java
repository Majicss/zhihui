package com.egao.common.module.chsi.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description:
 * @Author: Athrun
 * @Date: 2025/04/27
 * @Version 1.0
 */
@ApiModel(description = "教育部职位")
@Data
public class ChsiPosition extends BaseParam implements Serializable {

    private static final long serialVersionUID = 1L;

//    @TableId(value = "id", type = IdType.AUTO)
//    @ApiModelProperty("主键ID")
//    Position

    @ApiModelProperty("报送类型 0：职位，1：公告；默认 0")
    private String recruitType;

    @ApiModelProperty("职位ID 标示职位的唯一字符串")
    private String jobId;

    @ApiModelProperty("职位名称")
    private String jobName;

    // 在Position里有
    @ApiModelProperty("职位标题")
    private String jobTitle;

    // 在Position里有
    @ApiModelProperty("职位性质 字典表：职位性质")
    private String jobType;

    // 在Position里有
    @ApiModelProperty("工作地点代码 字典表：地区")
    private String areaCode;

    // 在Position里有
    @ApiModelProperty("最低要求学历代码 字典表：学历")
    private String degreeCode;

    // 在Position里有
    @ApiModelProperty("专业，多个专业用英文逗号隔开")
    private String major;

    @ApiModelProperty("招聘人数")
    private String headCnt;

    // 在Position里有
    @ApiModelProperty("职位类别代码 字典表：职位类别；多个类别用逗号分隔")
    private String categoryCode;

    @ApiModelProperty("最低月薪 0-99.9k，保留小数点后一位")
    private String lowMonthPay;

    @ApiModelProperty("最高月薪 0-99.9k，保留小数点后一位")
    private String highMonthPay;

    // 在Position里有
    @ApiModelProperty("职位详情")
    private String description;

    // 在Position里有
    @ApiModelProperty("职位访问链接")
    private String sourcesUrl;

    // 在Position里有
    @ApiModelProperty("公司名称")
    private String recName;

    // 在Position里有
    @ApiModelProperty("企业简称")
    private String recSName;

    // 在Position里有
    @ApiModelProperty("企业福利标签 多个福利用逗号分隔")
    private String recTags;

    // 在Position里有
    @ApiModelProperty("企业所属领域 字典表：所属领域")
    private String industry;

    // 在Position里有
    @ApiModelProperty("公司性质 字典表：公司性质；类型'公告'时必填")
    private String property;

    // 在Position里有
    @ApiModelProperty("公司规模 字典表：公司规模")
    private String scale;

    // 在Position里有
    @ApiModelProperty("公司网址")
    private String website;

    // 在Position里有
    @ApiModelProperty("公司地区代码 字典表：地区")
    private String divisionCode;

    // 在Position里有
    @ApiModelProperty("公司地址")
    private String address;

    // 在Position里有
    @ApiModelProperty("下线时间 yyyyMMddHHmmss")
    private String offlineDate;

//    @ApiModelProperty("公司ID")
//    private Integer companyId;
//
//    @ApiModelProperty("是否上报 0否 1是")
//    private Integer chsiFlag;
//
//    @ApiModelProperty("职位状态 0：正常 1：失效")
//    private Integer state;

//    @ApiModelProperty("逻辑删除标志（0未删除，1已删除）")
//    @TableLogic
//    private Integer deleted;
//
//    @ApiModelProperty("创建时间")
//    private Date createTime;
//
//    @ApiModelProperty("更新时间")
//    private Date updateTime;
//
//    @ApiModelProperty("起始创建时间")
//    @TableField(exist = false)
//    private Date createTimeStart;
//
//    @TableField(exist = false)
//    @ApiModelProperty("截止创建时间")
//    private Date createTimeEnd;
}
