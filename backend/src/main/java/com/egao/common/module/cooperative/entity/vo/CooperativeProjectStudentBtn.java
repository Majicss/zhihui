package com.egao.common.module.cooperative.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 产教融合 学生报名按钮
 * @author root
 */
@Data
public class CooperativeProjectStudentBtn {

    @ApiModelProperty("报名活动编号")
    private Integer id;

    @ApiModelProperty("描述")
    private String title;

    @ApiModelProperty(value = "按钮失效状态", notes = "true失效 false正常")
    private boolean disabled;

    public CooperativeProjectStudentBtn() {

    }

    public CooperativeProjectStudentBtn(String title) {
        this.title = title;
        this.disabled = true;
    }

    public CooperativeProjectStudentBtn(String title, boolean disabled) {
        this.title = title;
        this.disabled = disabled;
    }

    public CooperativeProjectStudentBtn(String title, boolean disabled, Integer id) {
        this.title = title;
        this.disabled = disabled;
        this.id = id;
    }
}
