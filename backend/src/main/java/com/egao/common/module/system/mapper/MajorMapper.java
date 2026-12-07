package com.egao.common.module.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.system.entity.Major;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author pyx
 */
public interface MajorMapper extends BaseMapper<Major> {
    /**
     * 分页查询专业
     * @param page
     * @return
     */
    List<Major> listPage(@Param("page") PageParam<Major> page);
}
