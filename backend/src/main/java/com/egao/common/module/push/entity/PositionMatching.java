package com.egao.common.module.push.entity;

import java.util.Date;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import lombok.Data;
import io.swagger.annotations.ApiModelProperty;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * 职位匹配详情表(PositionMatching)表实体类
 *
 * @author dl
 * @since 2021-03-03 16:31:22
 */
@SuppressWarnings("serial")
@ApiModel(description = "职位匹配详情表")
@Data
@TableName("position_matching")
public class PositionMatching implements Serializable {
    
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;
    
    @ApiModelProperty("职位编号")    
    private Integer positionId;
    
    @ApiModelProperty("职位名称")    
    private String positionName;

    @ApiModelProperty("匹配结果一")
    private String matchingOne;

    @ApiModelProperty("匹配结果一数量")
    private Long matchingOneValue;

    @ApiModelProperty("匹配结果二")
    private String matchingTwo;

    @ApiModelProperty("匹配结果二数量")
    private Long matchingTwoValue;

    @ApiModelProperty("匹配结果三")
    private String matchingThree;

    @ApiModelProperty("匹配结果三数量")
    private Long matchingThreeValue;
    
    @ApiModelProperty("匹配结果数量（1、2、3）")    
    private Integer number;
    
    @ApiModelProperty("业务类型（1：招聘；2：宣讲会；3：空中宣讲会）")    
    private String type;
    
    @ApiModelProperty("业务编号（招聘编号、宣讲会编号、空中宣讲会编号）")    
    private Integer businessId;

    @ApiModelProperty("能力 是否选择了能力匹配 0是 1否")
    private String ability;
    @ApiModelProperty("能力 政治面貌")
    private String zzmm;
    @ApiModelProperty("能力 学历")
    private String xl;
    @ApiModelProperty("能力 实践经历")
    private String practice;
    @ApiModelProperty("能力 校内荣誉")
    private String honor;
    @ApiModelProperty("能力 校内职责")
    private String job;
    @ApiModelProperty("能力 证书")
    private String certificate;
    
    @ApiModelProperty("添加时间")    
    private Date createTime;
    
    @ApiModelProperty("编辑时间")    
    private Date updateTime;
    
    @ApiModelProperty("逻辑删除 0正常 1删除")
    @TableLogic
    private Integer deleted;

}