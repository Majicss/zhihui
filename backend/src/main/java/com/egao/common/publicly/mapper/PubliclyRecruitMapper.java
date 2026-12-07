package com.egao.common.publicly.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.Recruit;
import com.egao.common.publicly.entity.PubliclyCareerVO;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;

/**
 * 在线招聘mapper接口
 * @author pyx
 */
public interface PubliclyRecruitMapper extends BaseMapper<Recruit> {
    /**
     * 分页查询招聘信息
     * @param page 分页参数
     * @return
     */
    List<PubliclyCareerVO> listPage(@Param("page") PageParam<PubliclyCareerVO> page);

    /**
     * 招聘信息总点击量
     * @param createTimeMap 创建时间段
     * @param type (类型：1在线招聘，2实习招聘)
     * @return
     */
    Integer allHists(@Param("createTimeMap") HashMap<String, String> createTimeMap, @Param("type") Integer type);
}
