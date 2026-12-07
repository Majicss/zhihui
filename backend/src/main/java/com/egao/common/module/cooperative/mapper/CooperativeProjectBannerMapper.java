package com.egao.common.module.cooperative.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cooperative.entity.CooperativeProjectBanner;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 产教融合 banner mapper
 * @author root
 */
public interface CooperativeProjectBannerMapper extends BaseMapper<CooperativeProjectBanner> {

    /**
     * 查询列表
     * @param page
     * @return
     */
    List<CooperativeProjectBanner> listPage(@Param("page") PageParam page);
}
