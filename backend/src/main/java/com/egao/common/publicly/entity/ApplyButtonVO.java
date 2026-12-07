package com.egao.common.publicly.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 按钮类型
 * @author pyx
 */
@Data
public class ApplyButtonVO {

    @ApiModelProperty("按钮类型")
    private String buttonText;

    @ApiModelProperty("(报名时的状态)按钮状态 0 可以报名  1 不能报名  2 去登录/(取消时的状态) 0 可以取消 1不能取消 2不显示")
    private Integer buttonState;

    @ApiModelProperty("申请编号")
    private Integer mutualApplyId;
}
