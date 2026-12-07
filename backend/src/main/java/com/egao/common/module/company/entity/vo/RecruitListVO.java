package com.egao.common.module.company.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;
import java.util.Date;

/**
 * 招聘信息列表VO
 * @author dl
 */
@Data
public class RecruitListVO  implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("编号")
    private Integer id;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("发布对象 1单位 2学校")
    private String addType;

    @ApiModelProperty("单位名称 学校发布信息时使用")
    private String companyName;

    @ApiModelProperty("职位名称")
    private String jobName;

    @ApiModelProperty("职位类别 全职,兼职,实习")
    private String jobCategory;

    @ApiModelProperty("招聘信息有效期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date validTime;

    @ApiModelProperty("企业是否删除 0: 否 1：是")
    private Integer invalid;

    @ApiModelProperty("是否过期 0: 未过期 1：过期")
    private String expire;

    @ApiModelProperty("招聘信息状态 0待审核 1审核通过 2审核不通过")
    private String state;

    @ApiModelProperty("职位名称")
    private String positionNames;

    @ApiModelProperty("招聘类型 1在线招聘 2实习信息")
    private String type;

    @ApiModelProperty("学历限制  本科,硕士,博士")
    private String education;

    @ApiModelProperty("审核人")
    private String checkName;

    @ApiModelProperty("添加时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date createTime;
}
