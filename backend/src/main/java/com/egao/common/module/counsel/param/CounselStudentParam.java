package com.egao.common.module.counsel.param;

import cn.hutool.core.date.DatePattern;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author warmwind
 * @since 2024-09-26 下午4:23
 */
@Data
public class CounselStudentParam {

    @ApiModelProperty("预约咨询编号")
    private Integer id;

    @ApiModelProperty("预约咨询教师ID")
    private Integer counselTeacherId;

    @ApiModelProperty("咨询类型")
    private Integer counselType;

    @ApiModelProperty("人数")
    private Integer count;

    @ApiModelProperty("备注")
    private String remarks;

    @ApiModelProperty("咨询内容")
    private String content;

    @ApiModelProperty("简历名称")
    private String resumeName;

    @ApiModelProperty("简历地址")
    private String resumeUrl;

    @ApiModelProperty("北森测评记录名称")
    private String bsName;

    @ApiModelProperty("北森测评记录地址")
    private String bsUrl;

}
