package com.egao.common.module.push.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 能力参数传输对象
 * @author lym
 */
@Data
public class AbilityFormDTO {

    @ApiModelProperty("职位ID字符串集合")
    private List<String> ids;

    @ApiModelProperty("政治面貌")
    private List<String> zzmm;

    @ApiModelProperty("学历")
    private List<String> xl;

    @ApiModelProperty("实践经历")
    private List<String> practice;

    @ApiModelProperty("校内荣誉")
    private List<String> honor;

    @ApiModelProperty("校内职责")
    private List<String> job;

    @ApiModelProperty("证书")
    private List<String> certificate;
}
