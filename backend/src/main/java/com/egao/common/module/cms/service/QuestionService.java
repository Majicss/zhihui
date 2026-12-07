package com.egao.common.module.cms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cms.entity.Question;

import java.util.List;

/**
 * 常见问题接口
 * @author pyx
 */
public interface QuestionService extends IService<Question> {
    /**
     * 分页查询常见问题
     * @param pageParam
     * @return
     */
    List<Question> listPage(PageParam<Question> pageParam);

    /**
     * 添加常见问题
     * @param question
     * @return
     */
    JsonResult insertQuestion(Question question);

    /**
     * 修改常见问题
     * @param question
     * @return
     */
    JsonResult updateQuestion(Question question);

    /**
     * 删除常见问题
     * @param id
     * @return
     */
    JsonResult deleteQuestion(Integer id);

    /**
     * 查看
     * @param id
     * @return
     */
    JsonResult getId(Integer id);
}
