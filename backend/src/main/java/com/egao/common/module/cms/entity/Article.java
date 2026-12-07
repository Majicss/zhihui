package com.egao.common.module.cms.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 文章
 * @author pyx
 */
@ApiModel(description = "文章")
@TableName("cms_article")
@Data
public class Article implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("原id")
    private String oldId;

    @ApiModelProperty("栏目编号")
    private Integer categoryId;

    @ApiModelProperty("原栏目")
    private String oldCategoryId;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("点击量")
    private Integer hits;

    @ApiModelProperty("置顶  0.正常  1.置顶")
    private String topFlag;

    @ApiModelProperty("排序")
    private Integer sort;

    @ApiModelProperty("封面图")
    private String imgUrl;

    @ApiModelProperty("内容")
    private String content;

    @ApiModelProperty("添加时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date createTime;

    @ApiModelProperty("编辑时间")
    private Date updateTime;

    @ApiModelProperty("是否删除 0否 1是")
    @TableLogic
    private Integer deleted;

    @ApiModelProperty(value = "栏目名称")
    @TableField(exist = false)
    private String categoryName;
}
