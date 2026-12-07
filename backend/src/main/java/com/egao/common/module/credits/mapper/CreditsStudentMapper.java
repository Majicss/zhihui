package com.egao.common.module.credits.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.credits.entity.CreditsStudent;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author lym
 * @date 2022/1/20 14:57
 */
public interface CreditsStudentMapper extends BaseMapper<CreditsStudent> {

    /**
     * 分页查询
     * @param page 分页查询参数
     * @return List<CreditsStudent>
     */
    List<CreditsStudent> listPage(@Param("page") PageParam<CreditsStudent> page);
}
