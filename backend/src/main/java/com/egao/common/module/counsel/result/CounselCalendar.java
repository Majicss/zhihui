package com.egao.common.module.counsel.result;

import com.egao.common.module.counsel.entity.Counsel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 预约咨询周日历
 * @author lym
 * @date 2022/1/24 17:32
 */
@Data
public class CounselCalendar {

    @ApiModelProperty("日历列头")
    private List<CounselCalendarColumns> columns;

    @ApiModelProperty("数据行")
    private List<List<Counsel>> rows;
}
