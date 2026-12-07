package com.egao.common.core.web;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 排名VO
 * @author lym
 * @date 2024/8/15 18:10
 */
@Data
public class RankingVO {

    @ApiModelProperty("名称")
    private String name;

    @ApiModelProperty("数值")
    private Integer value;

    public RankingVO () {}

    public RankingVO (String name, Integer value) {
        this.name = name;
        this.value = value;
    }
}
