package com.egao.common.module.counsel.result;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @author warmwind
 * @since 2024-09-29 上午11:52
 */
@Data
@AllArgsConstructor
public class CounselResult {

    @ApiModelProperty("行号")
    private Integer line;


    @ApiModelProperty("错误信息")
    private String message;
}
