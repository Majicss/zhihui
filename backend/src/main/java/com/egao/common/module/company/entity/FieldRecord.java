package com.egao.common.module.company.entity;

import java.util.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 场地预约记录(FieldRecord)表实体类
 *
 * @author dl
 * @since 2021-01-25 10:36:51
 */
@Data
@ApiModel(description = "场地预约记录")
@TableName("field_record")
public class FieldRecord implements Serializable  {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("记录编号")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("场地编号")
    private Integer fieldId;

    @ApiModelProperty("业务类型：0：锁定、1：宣讲会")
    private Integer type;

    @ApiModelProperty("单位ID")
    private Integer companyId;

    @ApiModelProperty("业务编号（招聘编号、宣讲会编号等）")
    private Integer businessId;

    @ApiModelProperty("预约完整时间")
    private Date startTime;

    @ApiModelProperty("预约结束时间")
    private Date endTime;

    @ApiModelProperty("预约日期")
    private Date startDate;

    @ApiModelProperty("时间类型（上午 1 下午 2 晚上 3）")
    private String timeType;

    @ApiModelProperty("添加时间")
    private Date createTime;

    @ApiModelProperty("编辑时间")
    private Date updateTime;

    @ApiModelProperty("逻辑删除 0正常 1删除")
    @TableLogic
    private Integer deleted;
}