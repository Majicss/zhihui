package com.egao.common.module.employRecord.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @Description:
 * @Author: Athrun
 * @Date: 2025/06/18
 * @Version 1.0
 */
@Data
public class EmployRecordVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键ID")
    private Integer id;

    @ApiModelProperty(value = "学生ID")
    private Integer studentId;

    @ApiModelProperty(value = "用户ID")
    private Integer userId;

    @ApiModelProperty(value = "寝室号")
    private String dormNo;

    @ApiModelProperty(value = "港澳台藏疆,0-一般省份,1-香港,2-澳门,3-台湾,4-西藏,5-新疆")
    private Integer regionType;

    @ApiModelProperty(value = "是否就业, 0-未填写, 1-是, 2-否")
    private Integer employFlag;

    @ApiModelProperty(value = "是否签约, 0-未填写, 1-是, 2-否")
    private Integer signFlag;

    @ApiModelProperty(value = "就业去向（00:无 10:协议就业 12:灵活就业 70:待就业 75:自主创业 76:自由职业 80:升学(境内) 85:出国出境）")
    private String employmentType;

    @ApiModelProperty(value = "已拿offer情况")
    private String offerInfo;

    @ApiModelProperty(value = "就业目标,0-未填写,1-求职,2-考研,3-考公,4-留学,5-其他")
    private Integer unemploymentType;

    @ApiModelProperty(value = "未就业情况说明")
    private String unemploymentNote;

    @ApiModelProperty(value = "就业指导情况")
    private String guidanceInfo;

    @ApiModelProperty(value = "9-10月去向意愿")
    private String trackWill;

    @ApiModelProperty(value = "2月跟踪情况")
    private String track2;

    @ApiModelProperty(value = "3-4月跟踪情况")
    private String track34;

    @ApiModelProperty(value = "5-6月跟踪情况")
    private String track56;

    @ApiModelProperty(value = "7-8月跟踪情况")
    private String track78;

    @ApiModelProperty(value = "升学进度,0-未填写,1-已报名,2-已初试,3-已复试,4-已录取")
    private Integer postgradProgress;

    @ApiModelProperty(value = "升学进度详情")
    private String postgradInfo;

    @ApiModelProperty(value = "岗位推荐情况")
    private String jobRecmd;

    @ApiModelProperty(value = "添加时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @ApiModelProperty(value = "编辑时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /**
     * vo字段
     */

    @ApiModelProperty(value = "毕业年份")
    private Integer yearId;

    @ApiModelProperty(value = "学院编号")
    private String collegeCode;

    @ApiModelProperty(value = "学院名称")
    private String collegeName;

    @ApiModelProperty(value = "学号")
    private String xh;

    @ApiModelProperty(value = "姓名")
    private String xm;

    @ApiModelProperty(value = "性别,1-男,2-女")
    private Integer xb;

    @ApiModelProperty(value = "辅导员id")
    private String collegeUserId;

    @ApiModelProperty(value = "辅导员姓名")
    private String collegeUserName;

    @ApiModelProperty(value = "班级")
    private String bjhm;

    @ApiModelProperty(value = "电话")
    private String mobile;

    @ApiModelProperty(value = "专业编号")
    private String majorCode;

    @ApiModelProperty(value = "专业名称")
    private String majorName;

    @ApiModelProperty(value = "民族编码")
    private String mz;

    @ApiModelProperty(value = "民族名称")
    private String mzLabel;

    @ApiModelProperty(value = "生源地编码")
    private String syszd;

    @ApiModelProperty(value = "生源地名称")
    private String syszdLabel;

    @ApiModelProperty(value = "困难生编码")
    private String knslb;

    @ApiModelProperty(value = "困难生类别")
    private String knslbLabel;

    @ApiModelProperty(value = "就业困难, 0-否, 1-是")
    private Integer troubleFlag;


}
