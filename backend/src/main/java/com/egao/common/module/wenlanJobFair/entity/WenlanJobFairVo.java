package com.egao.common.module.wenlanJobFair.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 文澜职汇活动信息表
 * </p>
 *
 * @author ly
 * @since 2025-06-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("wenlan_job_fair")
@ApiModel(value="WenlanJobFair", description="文澜职汇活动信息表")
public class WenlanJobFairVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * model
     */
    private Integer id;

    private String collegeCode;

    //活动名称
    private String activityName;

    //举办时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date eventTime;

    //参加活动用人单位名称
    private String companyName;

    //是否联办(0-否,1-是)
    private Integer isJoint;

    //联办学院代码
    private String jointCollegeCode;

    //新闻稿链接
    private String newsLink;

    private Date createTime;

    private Date updateTime;

    private Integer deleted;

    /**
     * vo
     */
    //学院名称
    private String collegeName;

    //联办学院名称
    private String jointCollegeName;


}
