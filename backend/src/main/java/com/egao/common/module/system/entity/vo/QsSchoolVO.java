package com.egao.common.module.system.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * QS洲国家学校VO
 * @author lym
 */
@Data
public class QsSchoolVO {

    @ApiModelProperty("值id")
    private Integer value;

    @ApiModelProperty("名称name")
    private String label;

    @ApiModelProperty("子集对象")
    private List<QsSchoolVO> children;

    public QsSchoolVO() {

    }

    public QsSchoolVO(Integer value, String label) {
        this.value = value;
        this.label = label;
    }
}
