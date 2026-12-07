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
 * @author 陈龙
 * @since 2024年04月09日 11:30:15
 */
@ApiModel(description = "专业签约率记录")
@TableName("student_sign_major_record")
@Data
public class StudentSignMajorRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("毕业年份")
    private Integer year;

    @ApiModelProperty("学历 全部 本科和第二学位 本科 第二学位 硕士 博士 研究生")
    private String xl;

    @ApiModelProperty("专业")
    private String majorName;

    @ApiModelProperty("学生人数")
    private Integer studentCount;

    @ApiModelProperty("学院")
    private String collegeName;

    @ApiModelProperty("学生就业率")
    private String studentRate;

    @ApiModelProperty("学生完成签约(登记)人数")
    private Integer studentSignCount;

    @ApiModelProperty("协议就业率")
    private String xyjyRate;

    @ApiModelProperty("协议就业率人数")
    private Integer xyjyCount;

    @ApiModelProperty("灵活就业率")
    private String lhjyRate;

    @ApiModelProperty("灵活就业率人数")
    private Integer lhjyCount;

    @ApiModelProperty("升学率")
    private String sxRate;

    @ApiModelProperty("升学人数")
    private Integer sxCount;

    @ApiModelProperty("出国出境率")
    private String cgcjRate;

    @ApiModelProperty("出国出境人数")
    private Integer cgcjCount;

    @ApiModelProperty("自主创业率")
    private String zzcyRate;

    @ApiModelProperty("自主创业人数")
    private Integer zzcyCount;

    @ApiModelProperty("自由职业率")
    private String zyzyRate;

    @ApiModelProperty("自由职业人数")
    private Integer zyzyCount;

    @ApiModelProperty("待就业率")
    private String djyRate;

    @ApiModelProperty("待就业人数")
    private Integer djyCount;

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
