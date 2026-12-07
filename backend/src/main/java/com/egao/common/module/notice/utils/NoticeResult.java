package com.egao.common.module.notice.utils;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 企业号推送通知结果
 * @author root
 */
@Data
public class NoticeResult {

    @ApiModelProperty(value = "返回码", notes = "0成功，其他为异常")
    private String e;

    @ApiModelProperty(value = "返回描述")
    private String m;

//    @ApiModelProperty(value = "返回内容")
//    private NoticeResultDetail d;
}
