package com.egao.common.module.push.param;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author qiujunfeng
 * @date 2024-05-15
 */
@ApiModel(description = "查询推送消息统计参数")
@Data
public class PushMsgParam {

    @ApiModelProperty("学历")
    private String degree;

    @ApiModelProperty("是否已读")
    private String readFlag;

    @ApiModelProperty("是否发送简历")
    private String resumeFlag;
}
