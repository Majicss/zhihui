package com.egao.common.module.student.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 推送学生列表
 * @author dl
 */
@Data
public class StudentPushVO implements Serializable {

    @ApiModelProperty("推送消息编号")
    private Integer id;

    @ApiModelProperty("学生编号")
    private Integer studentId;

    @ApiModelProperty("单位编号")
    private Integer companyId;

    @ApiModelProperty("学号")
    private String xh;

    @ApiModelProperty("匹配度")
    private String matching;

    @ApiModelProperty("是否根据能力邀请1、否；0是")
    private String abilityFlag ;
}
