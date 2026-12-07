package com.egao.common.publicly.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.publicly.entity.LinkVO;
import com.egao.common.publicly.mapper.PubliclyLinkMapper;
import com.egao.common.publicly.service.PubliclyLinkService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 首页链接接口实现类
 * @author pyx
 */
@Service
public class PubliclyLinkServiceImpl extends ServiceImpl<PubliclyLinkMapper, LinkVO> implements PubliclyLinkService {
    @Override
    public List<LinkVO> listType(String type) {
        return baseMapper.listType(type);
    }
}
