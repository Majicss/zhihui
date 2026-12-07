package com.egao.common.module.marketPush.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.marketPush.entity.MarketPushRecord;
import com.egao.common.module.marketPush.param.MarketPushRecordExport;

import java.util.List;

/**
 * @author lym
 * @date 2024/5/27 14:47
 */
public interface MarketPushRecordService extends IService<MarketPushRecord> {

    List<MarketPushRecord> listPage(PageParam<MarketPushRecord> page);

    /**
     * 根据通知ID查询通知记录
     * 发送时间倒叙
     * @param marketPushId
     * @return
     */
    List<MarketPushRecordExport> exportList(Integer marketPushId);
}
