package com.egao.common.publicly.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.outer.entity.OuterPreach;
import com.egao.common.publicly.entity.PubliclyCareerVO;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;

/**
 * 首页校外宣讲会mapper接口
 * @author pyx
 */
public interface PubliclyOuterPreachMapper extends BaseMapper<OuterPreach> {
    /**
     * 分页查询校外宣讲会
     * @param page 分页参数
     * @return
     */
    List<PubliclyCareerVO> listPage(@Param("page") PageParam<PubliclyCareerVO> page);

    /**
     * 校外宣讲会点击总量
     * @param createTimeMap 创建时间范围
     * @return
     */
    Integer allHists(@Param("createTimeMap") HashMap<String, String> createTimeMap);
}
