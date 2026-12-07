package com.egao.common.module.graduateExam.entity.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class GraduationUpdateTimeVo {

    private Integer id;

    private Integer stage;

    private Date startTime;

    private Date endTime;

    private String stageName;

    private Integer yearId;
}
