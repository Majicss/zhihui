package com.egao.common.module.student.entity.vo;

import com.egao.common.module.system.entity.ValueName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 学生签约统计模型
 * @author lym
 */
@Data
public class StudentSignCountStatistics implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("学院名称")
    private String collegeName;

    @ApiModelProperty("学院代码")
    private String collegeCode;

    @ApiModelProperty("该状态总人数")
    private Integer studentCount;
}
