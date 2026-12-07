package com.egao.common.module.student.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 学生推荐单位VO
 * @author dl
 */
@Data
public class StudentRecommendCompanyVO implements Serializable {


    @ApiModelProperty("单位编号")
    private Integer companyId;

    @ApiModelProperty("类型")
    private String type;
}
