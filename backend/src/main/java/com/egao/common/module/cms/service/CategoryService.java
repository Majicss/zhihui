package com.egao.common.module.cms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cms.entity.Category;

import java.util.List;

/**
 * 栏目接口
 * @author pyx
 */
public interface CategoryService extends IService<Category> {
    /**
     * 查询树结构栏目
     * @param pageParam 自定义排序参数
     * @return
     */
    JsonResult treeAllList(PageParam<Category> pageParam);

    /**
     * 添加栏目
     * @param category 栏目信息
     * @return JsonResult
     */
    JsonResult insertCategory(Category category);

    /**
     * 修改栏目
     * @param category 栏目信息
     * @return JsonResult
     */
    JsonResult updateCategory(Category category);

    /**
     * 根据id查询栏目全部信息
     * @param id 栏目id
     * @return
     */
    JsonResult getId(Integer id);

    /**
     * 根据id逻辑删除栏目
     * @param id 栏目id
     * @return
     */
    JsonResult deleteById(Integer id);

    /**
     * 查询所有标准级栏目
     * @return
     */
    List<Category> childrenList();

    /**
     * 查询原数据
     * @return
     */
    List<Category> oldCategoryList();
}
