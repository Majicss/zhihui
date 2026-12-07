package com.egao.common.publicly.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 简历按钮类型
 * @author pyx
 */
@Data
public class ResumeButtonVO {
    @ApiModelProperty("按钮显示")
    private String buttonText;

    @ApiModelProperty("按钮状态 0 可以投递  1 不能投递")
    private Integer buttonState;
}
