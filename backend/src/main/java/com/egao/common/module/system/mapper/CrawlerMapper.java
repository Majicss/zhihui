package com.egao.common.module.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.module.system.entity.Crawler;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 爬虫设置接口mapper
 * @author pyx
 */
public interface CrawlerMapper extends BaseMapper<Crawler> {
    /**
     * 查询所有数据
     * @param type 数据类型
     * @return
     */
    List<Crawler> selectAll(@Param("type") Integer type);
}
