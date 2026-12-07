package com.egao.common.module.cooperative.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 产教融合 学生活动报名
 * @author root
 */
@ApiModel(description = "产教融合 学生活动报名")
@Data
@TableName("Cooperative_project_activity_student")
public class CooperativeProjectActivityStudent implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键编号")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("项目ID")
    private Integer cooperativeProjectId;

    @ApiModelProperty("活动ID")
    private Integer cooperativeProjectActivityId;

    @ApiModelProperty("学生ID")
    private Integer studentId;

    @ApiModelProperty("报名状态 0报名 1取消")
    private String state;
    @ApiModelProperty("报名时间")
    private Date stateDate;

    @ApiModelProperty("取消说明")
    private String cancel;
    @ApiModelProperty("取消时间")
    private Date cancelDate;

    @ApiModelProperty("签到状态 0签到 1未签到")
    private String sign;
    @ApiModelProperty("签到时间")
    private Date signDate;

    @ApiModelProperty("添加时间")
    private Date createTime;
    @ApiModelProperty("编辑时间")
    private Date updateTime;
    @ApiModelProperty("逻辑删除 0正常 1删除")
    @TableLogic
    private Integer deleted;





}
