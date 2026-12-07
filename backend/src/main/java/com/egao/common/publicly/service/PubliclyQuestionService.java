package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cms.entity.Question;

import java.util.List;

/**
 * 常见问题接口
 * @author pyx
 */
public interface PubliclyQuestionService extends IService<Question> {
    /**
     * 分页查询常见问题
     * @param pageParam
     * @return
     */
    List<Question> listPage(PageParam<Question> pageParam);

    /**
     * 查询常见问题详情
     * @param id
     * @return
     */
    Question getId(Integer id);
}
