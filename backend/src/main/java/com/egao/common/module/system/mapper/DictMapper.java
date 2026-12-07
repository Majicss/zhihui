package com.egao.common.module.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.system.entity.Dict;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 字典接口mapper
 * @author Administrator
 */
public interface DictMapper extends BaseMapper<Dict> {

    /**
     * 查询分页集合
     * @param page 查询条件、分页条件
     * @return 返回字典表集合
     */
    List<Dict> listPage(@Param("page") PageParam<Dict> page);
}
