package com.egao.common.module.world.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 济世杯学生报名按钮
 * @author root
 */
@Data
public class WorldGameStudentBtn {

    @ApiModelProperty("报名活动编号")
    private Integer id;

    @ApiModelProperty("描述")
    private String title;

    @ApiModelProperty(value = "按钮失效状态", notes = "true失效 false正常")
    private boolean disabled;

    public WorldGameStudentBtn() {

    }

    public WorldGameStudentBtn(String title) {
        this.title = title;
        this.disabled = true;
    }

    public WorldGameStudentBtn(String title, boolean disabled) {
        this.title = title;
        this.disabled = disabled;
    }

    public WorldGameStudentBtn(String title, boolean disabled, Integer id) {
        this.title = title;
        this.disabled = disabled;
        this.id = id;
    }
}
