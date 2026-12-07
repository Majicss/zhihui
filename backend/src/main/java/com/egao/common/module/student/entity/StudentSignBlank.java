package com.egao.common.module.student.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 学生签约空白协议
 * @author lym
 */
@ApiModel(description = "学生签约空白协议")
@TableName("student_sign_blank")
@Data
public class StudentSignBlank implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("学生ID")
    private Integer studentId;

    @ApiModelProperty("签约单位名称")
    private String companyName;

    @ApiModelProperty(value = "审核状态", notes = "审核状态 0通过 1不通过 2学生上传待审核 3学生待上传 4作废 默认3")
    private Integer checkState;

    @ApiModelProperty("审核说明")
    private String checkContent;

    @ApiModelProperty("审核人")
    private Integer checkUserId;

    @ApiModelProperty(value = "签约状态", notes = "签约状态 0签约 1已解约 2未签约 默认2")
    private Integer signState;

    @ApiModelProperty("打印表图")
    private String imgUrl;

    @ApiModelProperty("添加时间")
    private Date createTime;

    @ApiModelProperty("添加人")
    private Integer createBy;

    @ApiModelProperty("编辑时间")
    private Date updateTime;

    @ApiModelProperty("逻辑删除 0正常 1删除")
    @TableLogic
    private Integer deleted;

    @ApiModelProperty("打印表预览图")
    @TableField(exist = false)
    private String imgUrlPreview;
}
