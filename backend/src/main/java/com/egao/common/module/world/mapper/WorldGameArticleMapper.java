package com.egao.common.module.world.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.world.entity.WorldGameArticle;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 文章接口mapper
 * @author lsj
 */
@Repository
public interface WorldGameArticleMapper extends BaseMapper<WorldGameArticle> {
    /**
     *  文章分页查询
     * @param page 分页参数
     * @return
     */
    List<WorldGameArticle> listPage(@Param("page") PageParam<WorldGameArticle> page);
    /**
     * 查询需要索引数据
     * @param start page
     * @param end limit
     * @return 信息列表
     */
    List<WorldGameArticle> initIndex(@Param("start") Integer start, @Param("end") Integer end);
}
