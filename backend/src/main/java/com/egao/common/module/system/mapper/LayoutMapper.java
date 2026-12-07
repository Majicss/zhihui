package com.egao.common.module.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.system.entity.Layout;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 网页管理mapper接口
 * @author pyx
 */
public interface LayoutMapper extends BaseMapper<Layout> {
    /**
     * 分页查询
     *
     */
    List<Layout> listPage(@Param("page") PageParam<Layout> page);
}
