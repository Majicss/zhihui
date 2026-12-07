package com.egao.common.module.push.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author qiujunfeng
 * @date 2024-05-15
 */
@ApiModel(description = "学院消息推送统计VO")
@Data
public class CollegeCountVO {

    @ApiModelProperty("学院名")
    private String collegeName;

    @ApiModelProperty("消息总数")
    private Long msgCount;

    @ApiModelProperty("浏览总数")
    private Long readCount;

    @ApiModelProperty("简历发送总数")
    private Long resumeCount;
}
