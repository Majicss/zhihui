package com.egao.common.module.notice.utils;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 企业号推送结果明细
 * @author root
 */
@Data
public class NoticeResultDetail {

    @ApiModelProperty(value = "消息推送ID")
    private String ucsId;

    @ApiModelProperty(value = "消息推送ID")
    private List<String> errorData;
}
