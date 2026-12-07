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
 * 学生就业状况趋势
 * @author pyx
 * @Date 2021/6/4
 */
@ApiModel(description = "学生就业状况趋势")
@TableName("student_sign_status")
@Data
public class StudentSignStatus implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("类型")
    private String type;

    @ApiModelProperty("周期开始时间")
    private Date startTime;

    @ApiModelProperty("周期结束时间")
    private Date endTime;

    @ApiModelProperty("总人数")
    private Integer sum;

    @ApiModelProperty("人数")
    private Integer num;

    @ApiModelProperty("比率")
    private String ratio;

    @ApiModelProperty("趋势 0上涨 1下降")
    private String tend;

    @ApiModelProperty("增长或下降幅度")
    private String increment;

    @ApiModelProperty("添加时间")
    private Date createTime;

    @ApiModelProperty("编辑时间")
    private Date updateTime;

    @ApiModelProperty("逻辑删除 0正常 1删除")
    @TableLogic
    private Integer deleted;
}
