package com.egao.common.publicly.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.module.cms.entity.SelectedColumn;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;

/**
 * 选调专栏mapper接口
 *
 * @author pyx
 * @date 2021/5/13
 */
public interface PubliclySelectColumnMapper extends BaseMapper<SelectedColumn> {
    /**
     * 选调专栏总点击量
     * @param createTimeMap 创建时间范围
     * @return
     */
    Integer allHists(@Param("createTimeMap") HashMap<String, String> createTimeMap);
}
