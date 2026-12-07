package com.egao.common.module.company.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.Mutual;
import com.egao.common.module.company.entity.vo.MutualApplyListVO;
import com.egao.common.module.company.entity.vo.MutualListVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 双选会(Mutual)表数据库访问层
 *
 * @author dl
 * @since 2021-02-24 13:52:35
 */
@Repository
public interface MutualMapper extends BaseMapper<Mutual> {
    /**
     * 查询双选会信息
     * @author
     * @param page 单位分页
     * @return 双选会信息列表
     */
    List<MutualListVO> listPage(@Param("page") PageParam<MutualListVO> page);
    /**
     * 查询报名信息
     * @param page 单位分页
     * @return 结果对象
     */
    List<MutualApplyListVO> queryApply(@Param("page") PageParam<MutualListVO> page);
    /**
     * 查询报名信息
     * @param page 单位分页
     * @return  结果对象
     */
    List<MutualApplyListVO>  queryCancelApply(@Param("page") PageParam<MutualListVO> page);

    /**
     * 查询需要索引数据
     * @param start page
     * @param end limit
     * @return 双选会信息列表
     */
    List<Mutual> initIndex(@Param("start") Integer start, @Param("end") Integer end);
}