package com.egao.common.module.notice.utils;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 企业号推送参数
 * @author root
 */
@Data
public class NoticeParams {

    @ApiModelProperty(value = "输入框内的学工号参数")
    private String inputXhs;

    @ApiModelProperty(value = "excel导入的学工号参数")
    private String excelXhs;

    @ApiModelProperty(value = "1教师2学生类型")
    private List<String> userTypes;

    @ApiModelProperty(value = "毕业年份")
    private List<String> yearIds;

    @ApiModelProperty(value = "学历")
    private List<String> xls;

    @ApiModelProperty(value = "学院")
    private List<String> collegeCodes;

    @ApiModelProperty(value = "通知内容")
    private String content;

    @ApiModelProperty("备注")
    private String remark;
}
