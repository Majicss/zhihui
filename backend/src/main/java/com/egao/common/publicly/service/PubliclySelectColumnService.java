package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.module.cms.entity.SelectedColumn;

import java.util.HashMap;

/**
 * 选调专栏接口
 *
 * @author pyx
 * @date 2021/5/13
 */
public interface PubliclySelectColumnService extends IService<SelectedColumn> {

    /**
     * 选调专栏总点击量
     * @param createTimeMap 创建时间范围
     * @return
     */
    Integer allHists(HashMap<String, String> createTimeMap);
}
