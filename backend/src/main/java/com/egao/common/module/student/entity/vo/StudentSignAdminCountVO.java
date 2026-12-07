package com.egao.common.module.student.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 管理端 查看毕业去向登记 人数VO
 */
@Data
public class StudentSignAdminCountVO {

    @ApiModelProperty("待审核人数")
    private Integer countWait;

    @ApiModelProperty("未登记人数")
    private Integer countNot;

    @ApiModelProperty("未登记人数")
    private Integer countHas;

    @ApiModelProperty("全部人数")
    private Integer countAll;

    public StudentSignAdminCountVO() {

    }

    public StudentSignAdminCountVO(Integer defaultValue) {
        this.countWait = defaultValue;
        this.countNot = defaultValue;
        this.countHas = defaultValue;
        this.countAll = defaultValue;
    }
}
