package com.egao.common.module.student.entity.vo;

import cn.hutool.core.date.DatePattern;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 学生签约单位管理列表VO
 * @author lym
 */
@Data
public class StudentSignCompanyListVO {

    @ApiModelProperty("签约ID")
    private String id;

    @ApiModelProperty("学生学号")
    private String xh;

    @ApiModelProperty("学生姓名")
    private String xm;

    @ApiModelProperty("学生院系")
    private String collegeName;

    @ApiModelProperty("签约状态")
    private String signState;

    @ApiModelProperty("签约标签")
    private String signStateLabel;

    @ApiModelProperty("邀约时间")
    @JsonFormat(pattern = DatePattern.NORM_DATETIME_MINUTE_PATTERN)
    private Date signInvitedTime;
}
