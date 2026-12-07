package com.egao.common.module.dispatch.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author pyx
 * @Date 2021/6/25
 */
@Data
public class DispatchExcel {

    @ApiModelProperty("主键")
    private Integer id;

//    @ApiModelProperty("学院id")
//    private Integer collegeId;

    @ApiModelProperty("学院名称")
    private String collegeName;

//    @ApiModelProperty("学生id")
//    private Integer studentId;

    @ApiModelProperty("学生姓名")
    private String studentName;

    @ApiModelProperty("学号")
    private String xh;

    @ApiModelProperty("毕业去向")
    private String byqx;

    @ApiModelProperty("报到证签发类别")
    private String bdzqflb;

    @ApiModelProperty("单位名称")
    private String companyName;

    @ApiModelProperty("单位代码")
    private String companyCode;

    @ApiModelProperty("单位隶属")
    private String companySubjection;

    @ApiModelProperty("单位所在地代码")
    private String companyAddress;

    @ApiModelProperty("地区")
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
    private String companyOrganizationName;

    @ApiModelProperty("单位行业")
    private String industryName;

    @ApiModelProperty("工作职位")
    private String workJobCategory;

    @ApiModelProperty("湖北重点产业")
    private String hbzdcy;

    @ApiModelProperty("实际所在地代码")
    private String sjszd;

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
}
