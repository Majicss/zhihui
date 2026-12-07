package com.egao.common.module.chsi.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("chsi_record")
@ApiModel(value = "教育部上报记录")
public class ChsiRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    @ApiModelProperty("主键ID")
    private Integer id;

    @ApiModelProperty("职位ID")
    private String jobId;

    @ApiModelProperty("记录状态(0=待报,1=成功,2=失败)")
    private Integer state = 0;

    @ApiModelProperty("上报教育部返回信息")
    private String infoReturn;

    @TableLogic
    @ApiModelProperty("软删除标记(0=正常,1=已删除)")
    private Integer deleted = 0;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("更新时间")
    private Date updateTime;

    @ApiModelProperty("记录类型(0=添加,1=修改,2=删除)")
    private Integer type;

    @ApiModelProperty("公司id")
    private Integer companyId;

    @ApiModelProperty
    @TableField(exist = false)
    private Date updateTimeStart;

    @ApiModelProperty
    @TableField(exist = false)
    private Date updateTimeEnd;

    @ApiModelProperty
    @TableField(exist = false)
    private String companyName;

    @ApiModelProperty
    @TableField(exist = false)
    private String positionName;
}