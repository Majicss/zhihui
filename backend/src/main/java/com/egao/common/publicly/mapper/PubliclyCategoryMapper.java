package com.egao.common.publicly.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.module.cms.entity.Category;
import com.egao.common.publicly.entity.CategoryVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 首页栏目mapper接口
 * @author pyx
 */
public interface PubliclyCategoryMapper extends BaseMapper<CategoryVO> {
    /**
     * 查询文章类型的栏目
     * @return
     */
    List<CategoryVO> selectTree();

    /**
     * 查询导航栏目
     * @return
     */
    List<CategoryVO> listHead();

    /**
     * 查询所有标准栏目
     * @return
     */
    List<CategoryVO> childrenList();
}
