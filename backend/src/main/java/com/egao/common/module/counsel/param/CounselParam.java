package com.egao.common.module.counsel.param;

import cn.hutool.core.date.DatePattern;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author warmwind
 * @since 2024-09-25 下午3:58
 */
@Data
public class CounselParam {

    @ApiModelProperty("预约咨询教师ID")
    private Integer counselTeacherId;

    @ApiModelProperty("咨询类型")
    private Integer counselType;

    @ApiModelProperty("人数")
    private Integer count;

    @ApiModelProperty("备注")
    private String remarks;

    @ApiModelProperty("周期开始日期")
    @JsonFormat(pattern = DatePattern.NORM_DATE_PATTERN)
    private Date startDate;

    @ApiModelProperty("周期结束日期")
    @JsonFormat(pattern = DatePattern.NORM_DATE_PATTERN)
    private Date endDate;

    @ApiModelProperty("咨询时间")
    private String counselTime;

    @ApiModelProperty("星期")
    private List<Integer> week;
}
