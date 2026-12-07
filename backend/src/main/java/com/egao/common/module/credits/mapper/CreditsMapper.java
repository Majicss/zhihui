package com.egao.common.module.credits.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.credits.entity.Credits;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author lym
 * @date 2022/1/20 13:42
 */
public interface CreditsMapper extends BaseMapper<Credits> {

    /**
     * 分页查询
     * @param page 分页查询参数
     * @return
     */
    List<Credits> listPage(@Param("page") PageParam<Credits> page);
}
