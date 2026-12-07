package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.publicly.entity.LinkVO;
import java.util.List;

/**
 * 首页链接接口
 * @author pyx
 */
public interface PubliclyLinkService extends IService<LinkVO> {
    /**
     * 根据类型查询链接
     * @param type
     * @return
     */
    List<LinkVO> listType(String type);
}
