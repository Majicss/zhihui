package com.egao.common.module.cms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cms.entity.Official;
import com.egao.common.module.company.entity.Preach;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 信息管理接口mapper
 * @author pyx
 */
@Repository
public interface OfficialMapper extends BaseMapper<Official> {
    /**
     * 信息分页查询
     * @param page 分页参数
     * @return
     */
    List<Official> listPage(@Param("page") PageParam<Official> page);

    int insertBatch(@Param("list") List<Official> list);

    /**
     * 查询需要索引数据
     * @param start page
     * @param end limit
     * @return 信息列表
     */
    List<Official> initIndex(@Param("start") Integer start, @Param("end") Integer end);
}
