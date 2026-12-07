package com.egao.common.publicly.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.publicly.entity.ArticleVO;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;

/**
 * 首页文章信息mapper接口
 * @author pyx
 */
public interface PubliclyArticleMapper extends BaseMapper<ArticleVO> {
    /**
     * 根据条件查询文章
     * @param page 分页参数
     * @return
     */
    List<ArticleVO> listPage(@Param("page") PageParam<ArticleVO> page);

    /**
     * 根据id查询文章详情
     * @param id 文章id
     * @return
     */
    ArticleVO getId(@Param("id") Integer id);

    /**
     * 查询所有详情栏目文章
     * @param categoryId
     * @return
     */
    List<ArticleVO> listParticular(@Param("categoryId") Integer categoryId);

    /**
     * 根据条件查询公告文章列表
     * @param page
     * @return
     */
    List<ArticleVO> listNotice(@Param("page") PageParam<ArticleVO> page);

    /**
     * 获取含有图片的公告列表
     * @param page
     * @return
     */
    List<ArticleVO> listImg(@Param("page") PageParam<ArticleVO> page);

    /**
     * 文章的总点击量
     * @param createTimeMap 创建时间区间
     * @param listCategoryId 所属栏目id集合
     * @return
     */
    Integer allHists(@Param("createTimeMap") HashMap<String,String> createTimeMap,@Param("listCategoryId") List<Integer> listCategoryId);
}
