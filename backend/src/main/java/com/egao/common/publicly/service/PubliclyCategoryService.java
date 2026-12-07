package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.module.cms.entity.Category;
import com.egao.common.publicly.entity.CategoryVO;

import java.util.List;

/**
 * 首页栏目接口
 * @author pyx
 */
public interface PubliclyCategoryService extends IService<CategoryVO> {
    /**
     * 查询文章类型的栏目
     * @return
     */
    List<CategoryVO> tree();

    /**
     * 查询首页导航栏目(最多10个)
     * @return
     */
    List<CategoryVO> headCategory();

    /**
     * 查询文章所属栏目
     * @return
     */
    List<CategoryVO> childrenList();
}
