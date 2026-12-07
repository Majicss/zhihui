package com.egao.common.module.student.entity;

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
 * @author lym
 * @date 2024/4/2 13:56
 */
@ApiModel(description = "学生签约率记录")
@TableName("student_sign_record")
@Data
public class StudentSignRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("毕业年份")
    private Integer year;

    @ApiModelProperty(value = "全部或学院名称")
    private String title;

    @ApiModelProperty("人数")
    private Integer count;

    @ApiModelProperty("学历 全部 本科和第二学位 硕士 博士 研究生")
    private String xl;

    @ApiModelProperty("就业率")
    private String totalRate;

    @ApiModelProperty("就业率人数")
    private Integer totalCount;

    @ApiModelProperty("协议就业率")
    private String xyRate;

    @ApiModelProperty("协议就业率人数")
    private Integer xyCount;

    @ApiModelProperty("灵活就业率")
    private String lhRate;

    @ApiModelProperty("灵活就业率人数")
    private Integer lhCount;

    @ApiModelProperty("升学率")
    private String sxRate;

    @ApiModelProperty("升学人数")
    private Integer sxCount;

    @ApiModelProperty("出国出境率")
    private String cgRate;

    @ApiModelProperty("出国出境人数")
    private Integer cgCount;

    @ApiModelProperty("自主创业率")
    private String zzRate;

    @ApiModelProperty("自主创业人数")
    private Integer zzCount;

    @ApiModelProperty("自由职业率")
    private String zyRate;

    @ApiModelProperty("自由职业人数")
    private Integer zyCount;

    @ApiModelProperty("待就业率")
    private String daiRate;

    @ApiModelProperty("待就业人数")
    private Integer daiCount;

    @ApiModelProperty("排序")
    private Integer sort;

    @ApiModelProperty("添加时间")
    private Date createTime;

    @ApiModelProperty("编辑时间")
    private Date updateTime;

    @ApiModelProperty("逻辑删除 0正常 1删除")
    @TableLogic
    private Integer deleted;


}
