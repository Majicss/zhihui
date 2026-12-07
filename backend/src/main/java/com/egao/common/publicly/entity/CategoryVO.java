package com.egao.common.publicly.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 首页栏目VO
 * @author pyx
 */
@Data
public class CategoryVO {
    @ApiModelProperty("栏目编号")
    private Integer id;

    @ApiModelProperty("父级编号")
    private Integer parentId;

    @ApiModelProperty("栏目名称")
    private String name;

    @ApiModelProperty("栏目类型  1.标准栏目  2.链接栏目 3详情栏目")
    private String type;

    @ApiModelProperty("链接地址")
    private String linkUrl;

    @ApiModelProperty("首页显示  0.正常状态  1.首页显示")
    private String homeFlag;

    @ApiModelProperty("是否有首页图 0.否  1.是")
    private String homeImg;

    @ApiModelProperty("栏目说明")
    private String content;

    @ApiModelProperty("当前对象栏目下的集合")
    private List<CategoryVO> children;
}
