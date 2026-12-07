package com.egao.common.module.company.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 空中宣讲会信息列表VO
 * @author dl
 */
@Data
public class PreachCloudListVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("编号")
    private Integer id;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("单位名称 学校发布信息时使用")
    private String companyName;

    @ApiModelProperty("职位名称")
    private String jobName;

    @ApiModelProperty("相关专业")
    private String majors;

    @ApiModelProperty("学历限制  本科,硕士,博士")
    private String education;

    @ApiModelProperty("举办时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date holdTime;

    @ApiModelProperty("直播地址")
    private String holdUrl;

    @ApiModelProperty("是否过期 0: 未过期 1：过期")
    private String expire;

    @ApiModelProperty("招聘信息状态 0待审核 1审核通过 2审核不通过")
    private String state;

    @ApiModelProperty("招聘人数")
    private String number;

    @ApiModelProperty("点击量")
    private Integer hits;

    @ApiModelProperty("添加时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date createTime;

    @ApiModelProperty("是否取消 0: 否 1：是")
    private Integer invalid;

    @ApiModelProperty("职位名称")
    private String positionNames;
}
