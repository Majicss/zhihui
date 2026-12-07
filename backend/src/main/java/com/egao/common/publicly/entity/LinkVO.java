package com.egao.common.publicly.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 首页链接VO
 * @author pyx
 */
@Data
public class LinkVO {
    @ApiModelProperty("链接id")
    private Integer id;

    @ApiModelProperty("类型  1.文字链接  2.图片链接  3.轮播图  4人才网  5兄弟高校  6各地教育局  7百强及重点中学")
    private String type;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("链接地址")
    private String linkUrl;

    @ApiModelProperty("图片链接")
    private String imgUrl;
}
