package com.egao.common.module.cms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cms.entity.Article;
import com.egao.common.module.cms.entity.Official;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 文章接口mapper
 * @author pyx
 */
@Repository
public interface ArticleMapper extends BaseMapper<Article> {
    /**
     *  文章分页查询
     * @param page 分页参数
     * @return
     */
    List<Article> listPage(@Param("page") PageParam<Article> page);
    /**
     * 查询需要索引数据
     * @param start page
     * @param end limit
     * @return 信息列表
     */
    List<Article> initIndex(@Param("start") Integer start, @Param("end") Integer end);
}
