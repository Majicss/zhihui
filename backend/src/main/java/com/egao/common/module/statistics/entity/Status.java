package com.egao.common.module.statistics.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
/**
 * 统计状态
 *
 * @author pyx
 */
@Data
public class Status {

    @ApiModelProperty("状态")
    private String name;

    @ApiModelProperty("人数")
    private Integer num;

    @ApiModelProperty("比例")
    private String ratio;

    public Status() {
    }

    public Status(String name, Integer num, String ratio) {
        this.name = name;
        this.num = num;
        this.ratio = ratio;
    }
}
