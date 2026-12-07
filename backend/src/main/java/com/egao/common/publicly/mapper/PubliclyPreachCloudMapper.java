package com.egao.common.publicly.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.PreachCloud;
import com.egao.common.publicly.entity.PubliclyCareerVO;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;

/**
 * 首页空中宣讲会
 * @author pyx
 */
public interface PubliclyPreachCloudMapper extends BaseMapper<PreachCloud> {
    /**
     * 分页查询空中宣讲会
     * @param page 分页参数
     * @return
     */
    List<PubliclyCareerVO> listPage(@Param("page") PageParam<PubliclyCareerVO> page);

    /**
     * 空中宣讲会总点击量
     * @param createTimeMap 创建时间范围
     * @return
     */
    Integer allHists(@Param("createTimeMap") HashMap<String, String> createTimeMap);
}
