package com.egao.common.module.world.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.world.entity.WorldGameStudent;
import com.egao.common.module.world.vo.WorldGameStudentVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * WorldGameStudent Mapper
 * @author root
 */
public interface WorldGameStudentMapper extends BaseMapper<WorldGameStudent> {

    /**
     * 查询列表
     * @param page
     * @return
     */
    List<WorldGameStudent> listPage(@Param("page") PageParam<WorldGameStudent> page);
}
