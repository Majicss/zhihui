package com.egao.common.component.elasticsearch.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * ElasticSearch 数据容器
 * @author lym
 */
@Data
public class ElasticPositionData {

    @ApiModelProperty("id")
    private Integer id;

    @ApiModelProperty("分组编号")
    private String pId;

    @ApiModelProperty("职位名称")
    private String name;

    @ApiModelProperty("职位人数 验证非空和长度")
    private long number;
}
