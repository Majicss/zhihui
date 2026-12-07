package com.egao.common.module.statistics.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 学院后期促进就业过程管理统计VO
 * @author lym
 * @date 2023/5/4 14:29
 */
@Data
public class EmploymentProcessStatisticsVO {

    @ApiModelProperty("序号")
    private Integer sort;

    @ApiModelProperty("事项")
    private String matter;

    @ApiModelProperty("对应工作举措")
    private String measures;

    @ApiModelProperty("进度要求")
    private String requirement;

    @ApiModelProperty("马克思主义学院小计")
    private Integer mkszyxyJi = 0;

    @ApiModelProperty("哲学院研")
    private Integer zxyYan = 0;
    @ApiModelProperty("哲学院")
    private Integer zxyBen = 0;
    @ApiModelProperty("哲学院小计")
    private Integer zxyJi = 0;

    @ApiModelProperty("经济学院研")
    private Integer jjxyYan = 0;
    @ApiModelProperty("经济学院")
    private Integer jjxyBen = 0;
    @ApiModelProperty("经济学院小计")
    private Integer jjxyJi = 0;

    @ApiModelProperty("财政税务学院研")
    private Integer czswxyYan = 0;
    @ApiModelProperty("财政税务学院")
    private Integer czswxyBen = 0;
    @ApiModelProperty("财政税务学院小计")
    private Integer czswxyJi = 0;

    @ApiModelProperty("金融学院研")
    private Integer jrxyYan = 0;
    @ApiModelProperty("金融学院")
    private Integer jrxyBen = 0;
    @ApiModelProperty("金融学院小计")
    private Integer jrxyJi = 0;

    @ApiModelProperty("法学院研")
    private Integer fxyYan = 0;
    @ApiModelProperty("法学院")
    private Integer fxyBen = 0;
    @ApiModelProperty("法学院小计")
    private Integer fxyJi = 0;

    @ApiModelProperty("刑事司法学院研")
    private Integer xssfxyYan = 0;
    @ApiModelProperty("刑事司法学院")
    private Integer xssfxyBen = 0;
    @ApiModelProperty("刑事司法学院小计")
    private Integer xssfxyJi = 0;

    @ApiModelProperty("外国语学院研")
    private Integer wgyxyYan = 0;
    @ApiModelProperty("外国语学院")
    private Integer wgyxyBen = 0;
    @ApiModelProperty("外国语学院小计")
    private Integer wgyxyJi = 0;

    @ApiModelProperty("新闻与文化传播学院研")
    private Integer xwywhcbxyYan = 0;
    @ApiModelProperty("新闻与文化传播学院")
    private Integer xwywhcbxyBen = 0;
    @ApiModelProperty("新闻与文化传播学院小计")
    private Integer xwywhcbxyJi = 0;

    @ApiModelProperty("工商管理学院研")
    private Integer gsglxyYan = 0;
    @ApiModelProperty("工商管理学院")
    private Integer gsglxyBen = 0;
    @ApiModelProperty("工商管理学院小计")
    private Integer gsglxyJi = 0;

    @ApiModelProperty("会计学院研")
    private Integer kjxyYan = 0;
    @ApiModelProperty("会计学院")
    private Integer kjxyBen = 0;
    @ApiModelProperty("会计学院小计")
    private Integer kjxyJi = 0;

    @ApiModelProperty("公共管理学院研")
    private Integer ggglxyYan = 0;
    @ApiModelProperty("公共管理学院")
    private Integer ggglxyBen = 0;
    @ApiModelProperty("公共管理学院小计")
    private Integer ggglxyJi = 0;

    @ApiModelProperty("统计与数学学院研")
    private Integer tjysxxyYan = 0;
    @ApiModelProperty("统计与数学学院")
    private Integer tjysxxyBen = 0;
    @ApiModelProperty("统计与数学学院小计")
    private Integer tjysxxyJi = 0;

    @ApiModelProperty("信息与安全工程学院研")
    private Integer xxyaqgcxyYan = 0;
    @ApiModelProperty("信息与安全工程学院")
    private Integer xxyaqgcxyBen = 0;
    @ApiModelProperty("信息与安全工程学院小计")
    private Integer xxyaqgcxyJi = 0;

    @ApiModelProperty("文澜学院研")
    private Integer wlxyYan = 0;
    @ApiModelProperty("文澜学院")
    private Integer wlxyBen = 0;
    @ApiModelProperty("文澜学院小计")
    private Integer wlxyJi = 0;

    @ApiModelProperty("法硕中心小计")
    private Integer fszxJi = 0;

    @ApiModelProperty("知识产权学院小计")
    private Integer zscqxyJi = 0;

    @ApiModelProperty("中韩新媒体学院小计")
    private Integer zhxmtxyJi = 0;

    @ApiModelProperty("总计")
    private Integer total;
}
