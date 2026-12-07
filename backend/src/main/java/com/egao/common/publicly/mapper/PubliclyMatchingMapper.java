package com.egao.common.publicly.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.push.entity.PushMsg;
import com.egao.common.publicly.entity.MatchingVO;
import com.egao.common.publicly.entity.PubliclyCareerVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 信息推送
 * @author pyx
 */
public interface PubliclyMatchingMapper extends BaseMapper<PushMsg> {
    /**
     * 查询招聘信息
     * @param page 分页参数
     * @return
     */
    List<PubliclyCareerVO> listRecruit(@Param("page") PageParam<PubliclyCareerVO> page);

    /**
     * 查询宣讲会信息
     * @param page 分页参数
     * @return
     */
    List<PubliclyCareerVO> listPreach(@Param("page") PageParam<PubliclyCareerVO> page);

    /**
     * 查询空中宣讲会信息
     * @param page 分页参数
     * @return
     */
    List<PubliclyCareerVO> listPreachCloud(@Param("page") PageParam<PubliclyCareerVO> page);

    /**
     * 查询招聘信息详情
     * @param businessId
     * @return
     */
    MatchingVO getRecruit(@Param("businessId") Integer businessId);

    /**
     * 查询宣讲会详情
     * @param businessId
     * @return
     */
    MatchingVO getPreach(@Param("businessId") Integer businessId);

    /**
     * 查询空中宣讲会详情
     * @param businessId
     * @return
     */
    MatchingVO getPreachCloud(@Param("businessId") Integer businessId);
}
