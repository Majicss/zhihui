package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cms.entity.Article;
import com.egao.common.publicly.entity.ArticleVO;

import java.util.HashMap;
import java.util.List;

/**
 * 首页文章接口
 * @author pyx
 */
public interface PubliclyArticleService extends IService<ArticleVO> {
    /**
     * 根据条件查询文章
     * @param pageParam 分页参数
     * @return
     */
    List<ArticleVO> listPage(PageParam<ArticleVO> pageParam);

    /**
     * 根据id查询文章详情
     * @param id 文章id
     * @return
     */
    ArticleVO getId(Integer id);

    /**
     * 查询详情栏目文章
     * @param categoryId
     * @return
     */
    ArticleVO particular(Integer categoryId);

    /**
     * 公告栏列表
     * @param pageParam
     * @return
     */
    List<ArticleVO> listNotice(PageParam<ArticleVO> pageParam);

    /**
     * 公告栏轮播图列表
     * @param pageParam
     * @return
     */
    List<ArticleVO> listImg(PageParam<ArticleVO> pageParam);

    /**
     * 文章总游览量
     * @param createTimeMap 创建时间范围
     * @param listCategoryId 栏目id集合
     * @return Integer
     */
    Integer allHists(HashMap<String,String> createTimeMap,List<Integer> listCategoryId);
}
