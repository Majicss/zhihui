package com.egao.common.module.student.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;

/**
 * 学生浏览记录VO
 * @author dl
 */
@Data
public class StudentOperRecordVO implements Serializable {

    @ApiModelProperty("业务编号")
    private Integer businessId;

    @ApiModelProperty("类型")
    private String type;
}
