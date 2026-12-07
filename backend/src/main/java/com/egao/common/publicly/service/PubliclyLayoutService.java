package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.module.system.entity.Layout;

/**
 * 网页接口
 * @author pyx
 */
public interface PubliclyLayoutService extends IService<Layout> {
    /**
     * 页脚
     * @return
     */
    Layout footer();
}
