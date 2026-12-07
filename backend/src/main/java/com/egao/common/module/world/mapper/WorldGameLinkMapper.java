package com.egao.common.module.world.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.world.entity.WorldGameLink;
import org.apache.ibatis.annotations.Param;
import java.util.List;

/**
 * 友情链接接口mapper
 * @author pyx
 */
public interface WorldGameLinkMapper extends BaseMapper<WorldGameLink> {
    /**
     * 分页查询友情链接
     * @param page 分页参数
     * @return
     */
    List<WorldGameLink> WorldGameListPage(@Param("page") PageParam<WorldGameLink> page);
}
