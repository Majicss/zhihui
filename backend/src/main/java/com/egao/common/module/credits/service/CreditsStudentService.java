package com.egao.common.module.credits.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.credits.entity.CreditsStudent;

import java.util.List;

/**
 * @author lym
 * @date 2022/1/20 14:58
 */
public interface CreditsStudentService extends IService<CreditsStudent> {

    /**
     * 分页查询
     * @param page 分页查询参数
     * @return List<CreditsStudent>
     */
    List<CreditsStudent> listPage(PageParam<CreditsStudent> page);
}
