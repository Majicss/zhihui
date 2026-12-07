package com.egao.common.module.student.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 学生毕业去向 学院审核VO
 * @author lym
 */
@Data
public class StudentSignCollegeSubmitVO {

    @ApiModelProperty("提交按钮是否禁用 true打开 false禁用")
    private Boolean collegeBtn;

    @ApiModelProperty("提交按钮文字")
    private String collegeBtnText;

    @ApiModelProperty("审核状态显示维度 1显示提交审核状态 2显示解约申请或改派申请状态")
    private String collegeState;

    @ApiModelProperty("签约状态 true显示checkbox选项 false显示文字不能选择")
    private Boolean signStateShow;

    @ApiModelProperty("派遣状态 true显示checkbox选项 false显示文字不能选择")
    private Boolean dispatchStateShow;



    public static final String BTN_TEXT_SUBMIT = "提交审核";
    public static final String BTN_TEXT_HAS = "已审核";
}
