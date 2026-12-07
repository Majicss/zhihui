package com.egao.common.module.cms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 友情链接
 * @author pyx
 */
@ApiModel(description = "友情链接")
@TableName("cms_link")
@Data
public class Link implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("原id")
    private String oldId;

    @ApiModelProperty("类型  1.文字链接  2.图片链接")
    private String type;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("链接地址")
    private String linkUrl;

    @ApiModelProperty("图片链接")
    private String imgUrl;

    @ApiModelProperty("排序")
    private Integer sort;

    @ApiModelProperty("添加时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date createTime;

    @ApiModelProperty("编辑时间")
    private Date updateTime;

    @ApiModelProperty("是否删除 0否 1是")
    @TableLogic
    private Integer deleted;
}
