package com.egao.common.module.cms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cms.entity.Question;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 常见问题mapper接口
 * @author pyx
 */
public interface QuestionMapper extends BaseMapper<Question> {
    /**
     * 分页查询常见问题
     * @param page 分页参数
     * @return
     */
    List<Question> listPage(@Param("page") PageParam<Question> page);
}
