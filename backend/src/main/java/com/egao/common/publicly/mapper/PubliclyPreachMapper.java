package com.egao.common.publicly.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.Preach;
import com.egao.common.publicly.entity.PubliclyCareerVO;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;

/**
 * 首页校内宣讲会mapper接口
 * @author pyx
 */
public interface PubliclyPreachMapper extends BaseMapper<Preach> {
    /**
     * 分页查询校内宣讲会信息
     * @param page
     * @return
     */
    List<PubliclyCareerVO> listPage(@Param("page") PageParam<PubliclyCareerVO> page);

    /**
     * 根据id查找校内宣讲会详情信息
     * @param id
     * @return
     */
    Preach getId(@Param("id") Integer id);

    /**
     * 校内宣讲会的总点击量
     * @param createTimeMap 创建时间区间
     * @return
     */
    Integer allHists(@Param("createTimeMap") HashMap<String,String> createTimeMap);
}
