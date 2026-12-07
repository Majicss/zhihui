package com.egao.common.module.cms.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cms.entity.Category;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 栏目接口mapper
 * @author pyx
 */
public interface CategoryMapper extends BaseMapper<Category> {
    /**
     * 查询树结构栏目
     * @param page 自定义排序参数
     * @return
     */
    List<Category> selectTree(@Param("page") PageParam<Category> page);

    /**
     * 查找所有原数据
     * @return
     */
    List<Category> selectOld();
}
