package com.egao.common.publicly.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.module.cms.entity.SelectedColumn;
import com.egao.common.publicly.mapper.PubliclySelectColumnMapper;
import com.egao.common.publicly.service.PubliclySelectColumnService;
import org.springframework.stereotype.Service;

import java.util.HashMap;

/**
 * 选调专栏接口实现类
 *
 * @author pyx
 * @date 2021/5/13
 */
@Service
public class PubliclySelectColumnServiceImpl extends ServiceImpl<PubliclySelectColumnMapper, SelectedColumn> implements PubliclySelectColumnService {
    @Override
    public Integer allHists(HashMap<String, String> createTimeMap) {
        return baseMapper.allHists(createTimeMap);
    }
}
