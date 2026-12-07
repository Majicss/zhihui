package com.egao.common.module.pepesi.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author pyx
 */
@Data
public class ParentPepsiVO implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("id")
    private Integer id;

    @ApiModelProperty("100件事id")
    private Integer PepsiId;

    @ApiModelProperty("parentId")
    private Integer parentId;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("子项集合")
    private List<PepsiStudentVO> listPepsi;
}
