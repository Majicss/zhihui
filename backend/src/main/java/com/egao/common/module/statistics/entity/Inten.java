package com.egao.common.module.statistics.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 毕业意向统计模型
 * @author lym
 * @date 2022/9/26 16:51
 */
@Data
public class Inten {

    @ApiModelProperty("类型")
    private String name;

    @ApiModelProperty("人数")
    private long total;

    @ApiModelProperty("比例")
    private String ratio;

    public Inten() {}

    public Inten(String name, long total, String ratio) {
        this.name = name;
        this.total = total;
        this.ratio = ratio;
    }
}
