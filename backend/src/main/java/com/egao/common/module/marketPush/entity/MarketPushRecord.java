package com.egao.common.module.marketPush.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 就业市场推送消息记录
 * @author lym
 * @date 2024/5/27 14:47
 */
@ApiModel(description = "就业市场推送消息记录")
@TableName("market_push_record")
@Data
public class MarketPushRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("通知ID")
    private Integer marketPushId;

    @ApiModelProperty("学号")
    private String xh;

    @ApiModelProperty(value = "是否成功", notes = "0成功 1失败")
    private String state;

    @ApiModelProperty("返回描述")
    private String description;

    @ApiModelProperty("企业号推送ID")
    private String ucsId;

    @ApiModelProperty("查看状态 1未查看 0已查看")
    private String readState;

    @ApiModelProperty("查看时间")
    private Date readTime;

    @ApiModelProperty("添加时间")
    private Date createTime;

    @ApiModelProperty("逻辑删除 0正常 1删除")
    @TableLogic
    private Integer deleted;
}
