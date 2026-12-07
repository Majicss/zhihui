package com.egao.common.module.marketPush.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.module.marketPush.entity.MarketPushRecord;
import com.egao.common.module.marketPush.param.MarketPushRecordExport;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author lym
 * @date 2024/5/27 14:47
 */
public interface MarketPushRecordMapper extends BaseMapper<MarketPushRecord> {

    /**
     * 查询记录
     * @param marketPushId
     * @return
     */
    List<MarketPushRecordExport> exportList(@Param("marketPushId") Integer marketPushId);
}
