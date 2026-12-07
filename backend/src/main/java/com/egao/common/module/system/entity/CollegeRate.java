package com.egao.common.module.system.entity;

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
 * @date 2022/3/31 9:19
 */
@ApiModel(description = "学院就业率目标")
@TableName("sys_college_rate")
@Data
public class CollegeRate implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("学院ID")
    private Integer collegeId;

    @ApiModelProperty("年份ID")
    private Integer yearId;

    @ApiModelProperty("就业率5月31日目标")
    private Integer rate5;

    @ApiModelProperty("就业率8月31日目标")
    private Integer rate8;

    @ApiModelProperty("添加时间")
    private Date createTime;

    @ApiModelProperty("编辑时间")
    private Date updateTime;

    @ApiModelProperty("是否删除 0否 1是")
    @TableLogic
    private Integer deleted;
}
