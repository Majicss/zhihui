package com.egao.common.module.pepesi.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @author pyx
 */
@Data
@ApiModel(description = "100件事实体类")
@TableName("pepsi_issues")
public class PepsiIssues implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("父类id")
    private Integer parentId;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("排序")
    private Integer sort;

    @ApiModelProperty("是否需要上传")
    private Integer uploadState;

    @ApiModelProperty("添加时间")
    private Date createTime;

    @ApiModelProperty("编辑时间")
    private Date updateTime;

    @ApiModelProperty("逻辑删除 0正常 1删除")
    @TableLogic
    private Integer deleted;

    @ApiModelProperty("字段是否有效 0无效 1有效")
    private Integer valid;


}
