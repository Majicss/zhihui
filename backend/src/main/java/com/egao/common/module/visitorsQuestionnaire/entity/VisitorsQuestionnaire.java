package com.egao.common.module.visitorsQuestionnaire.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author lym
 * @date 2024/6/13 11:33
 */
@ApiModel(description = "新生生涯规划情况调查问卷")
@TableName("visitors_questionnaire")
@Data
public class VisitorsQuestionnaire implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("姓名 填空")
    private String xm;

    @ApiModelProperty("证件类型 居民身份证 其他 选择")
    private String zjlx;

    @ApiModelProperty("证件号 填空")
    private String zjh;

    @ApiModelProperty("录取学院 选择 选项参照学校官网院系列表")
    private String lqxy;

    @ApiModelProperty("录取专业 填空")
    private String lqzy;

    @ApiModelProperty("你对自己的大学阶段的规划情况是 选择")
    private String ndzjddxjddghqks;

    @ApiModelProperty("你是否接受过关于职业生涯规划的相关教育 选择")
    private String nsfjsggyzysyghdxgjy;

    @ApiModelProperty("对于大学毕业后的去向你目前的第一意愿选择是 选择或填空")
    private String dydxbyhdqxnmqddyyyxzs;

    @ApiModelProperty("对于大学毕业后的去向你目前的第二意愿选择是 选择或填空")
    private String dydxbyhdqxnmqddeyyxzs;

    @ApiModelProperty("你是否了解过所学专业及未来可能从事的职业 选择")
    private String nsfljgsxzyjwlkncsdzy;

    @ApiModelProperty("校就业中心现有专业老师提供1对1生涯咨询，并开设有职业规划与就业指导课程及其他特色活动，你是否愿意主动参与（） 选择")
    private String syzx;

    @ApiModelProperty("添加时间")
    private Date createTime;

    @ApiModelProperty("逻辑删除 0正常 1删除")
    @TableLogic
    private Integer deleted;

    @ApiModelProperty("验证码")
    @TableField(exist = false)
    private String code;

    @ApiModelProperty("验证码Key")
    @TableField(exist = false)
    private String codeKey;


}
