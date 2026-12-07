package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.publicly.entity.PubliclyCareerVO;

/**
 * 门户日历接口
 * @author pyx
 */
public interface PubliclyCalendarService extends IService<PubliclyCareerVO> {
    /**
     * 根据时间查询日历
     * @param date 查询数据范围(月份)
     * @return
     */
    JsonResult listCareerCalendarMonth(String date);

    JsonResult listCareerCalendarDay(String date);
}
