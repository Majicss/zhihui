package com.egao.common.publicly.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 手机端讲座报名按钮
 * @author pyx
 * @date 2021/5/9
 */
@Data
public class MobileButtonVO {
    @ApiModelProperty("按钮状态 0通过")
    private Integer buttonState;

    @ApiModelProperty("签到按钮 0有按钮")
    private Integer signInButton;

    @ApiModelProperty("报名按钮 0有按钮")
    private Integer applyButton;
}
