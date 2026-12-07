package com.egao.common.module.company.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 双选会列表VO
 *
 * @author dl
 * @since 2021-02-24 13:52:35
 */
@SuppressWarnings("serial")
@ApiModel(description = "双选会列表VO")
@Data
public class MutualListVO implements Serializable {
    
    private static final long serialVersionUID = 1L;
    
    @ApiModelProperty("主键编号")
    private Integer id;

    @ApiModelProperty("标题")
    private String title;
    
    @ApiModelProperty("举办场地")    
    private String fieldName;
    
    @ApiModelProperty("举办日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date startTime;
    
    @ApiModelProperty("截止报名日期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date endTime;
    
    @ApiModelProperty("举办时间段")    
    private String timeType;
    
    @ApiModelProperty("是否开放报名（1：否，0：是）")    
    private String openFlag;
    
    @ApiModelProperty("参会单位限制数量")    
    private Integer companyNumber;
    
    @ApiModelProperty("添加时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @ApiModelProperty("待审核人数")
    private Integer checkNumber;

    @ApiModelProperty("审核通过人数")
    private Integer passNumber;

    @ApiModelProperty("未审核通过人数")
    private Integer failedNumber;

    @ApiModelProperty("取消人数")
    private Integer cancelNumber;

    @ApiModelProperty("点击量")
    private Integer hits;
}