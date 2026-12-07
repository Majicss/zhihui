package com.egao.common.publicly.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 微信企业号推送模板
 * @author lym
 */
@Data
public class WeChatPushDTO {

    @ApiModelProperty(value = "学号", notes = "N个学生逗号隔开")
    private String xh;

    @ApiModelProperty(value = "推送内容")
    private String content;

    @ApiModelProperty(value = "推送KEY", notes = "1DBCDF6D331741288B18DA9A9D9F30D1")
    private String keys;

}
