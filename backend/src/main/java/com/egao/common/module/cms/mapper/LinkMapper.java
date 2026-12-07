package com.egao.common.module.cms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cms.entity.Link;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 友情链接接口mapper
 * @author pyx
 */
public interface LinkMapper extends BaseMapper<Link> {
    /**
     * 分页查询友情链接
     * @param page 分页参数
     * @return
     */
    List<Link> listPage(@Param("page") PageParam<Link> page);
}
