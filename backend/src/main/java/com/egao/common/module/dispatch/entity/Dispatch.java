package com.egao.common.module.dispatch.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author pyx
 * @Date 2021/6/25
 */
@Data
@ApiModel(description = "派遣信息")
@TableName("dispatch")
public class Dispatch implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("学院id")
    private Integer collegeId;

    @ApiModelProperty("学生id")
    private Integer studentId;

    @ApiModelProperty("毕业去向代码")
    private String byqxdm;

    @ApiModelProperty("报到证签发类别代码")
    private String bdzqflbdm;

    @ApiModelProperty("单位名称")
    private String companyName;

    @ApiModelProperty("单位代码")
    private String companyCode;

    @ApiModelProperty("单位隶属")
    private String companySubjection;

    @ApiModelProperty("单位所在地代码")
    private String companyAddressCode;

    @ApiModelProperty("单位所在地")
    private String xzqh;

    @ApiModelProperty("单位性质")
    private String companyNature;

    @ApiModelProperty("就业类别")
    private String jobCategory;

    @ApiModelProperty("未就业类别")
    private String waitCategory;

    @ApiModelProperty("就业状态")
    private String jobState;

    @ApiModelProperty("扩展1")
    private String k1;

    @ApiModelProperty("扩展2")
    private String k2;

    @ApiModelProperty("扩展3")
    private String k3;

    @ApiModelProperty("扩展4")
    private String k4;

    @ApiModelProperty("扩展5")
    private String k5;

    @ApiModelProperty("单位组织机构")
    private String companyOrganization;

    @ApiModelProperty("单位行业代码")
    private String industry;

    @ApiModelProperty("工作职位")
    private String workJobCategory;

    @ApiModelProperty("湖北重点产业")
    private String hbzdcy;

    @ApiModelProperty("实际所在地代码")
    private String sjszddm;

    @ApiModelProperty("单位联系人")
    private String companyContactName;

    @ApiModelProperty("单位联系方式")
    private String companyContactMobile;

    @ApiModelProperty("档案转递单位名称")
    private String daclqk;

    @ApiModelProperty("档案转递地址")
    private String dazddz;

    @ApiModelProperty("档案转递电话")
    private String dazddh;

    @ApiModelProperty("添加时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date createTime;

    @ApiModelProperty("编辑时间")
    private Date updateTime;

    @ApiModelProperty("是否删除 0否 1是")
    @TableLogic
    private Integer deleted;

    @ApiModelProperty("学院名称")
    @TableField(exist = false)
    private String collegeName;

    @ApiModelProperty("学生姓名")
    @TableField(exist = false)
    private String studentName;

    @ApiModelProperty("学号")
    @TableField(exist = false)
    private String xh;

    @ApiModelProperty("毕业去向")
    @TableField(exist = false)
    private String byqx;

    @ApiModelProperty("报到证签发类别")
    @TableField(exist = false)
    private String bdzqflb;

    @ApiModelProperty("单位隶属部门名")
    @TableField(exist = false)
    private String companySubjectionName;

    @ApiModelProperty
    @TableField(exist = false)
    private String companyOrganizationName;

}
