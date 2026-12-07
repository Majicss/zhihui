package com.egao.common.module.outer.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.outer.entity.OuterMutual;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 校外双选会mapper接口
 * @author pyx
 */
public interface OuterMutualMapper extends BaseMapper<OuterMutual> {
    /**
     * 校外双选会
     * @param page 分页参数
     * @return
     */
    List<OuterMutual> listPage(@Param("page") PageParam<OuterMutual> page);
}
