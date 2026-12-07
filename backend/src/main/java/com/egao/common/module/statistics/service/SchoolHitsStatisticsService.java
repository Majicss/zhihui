package com.egao.common.module.statistics.service;

import com.egao.common.core.web.JsonResult;

/**
 * 网站统计接口
 *
 * @author pyx
 * @date 2021/5/12
 */
public interface SchoolHitsStatisticsService {
    /**
     * 网站统计
     * @param createTimeHorizon 创建时间段
     * @return
     */
    JsonResult HitsStatistics(String createTimeHorizon);
}
