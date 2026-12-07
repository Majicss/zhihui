package com.egao.common.module.cooperative.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cooperative.entity.CooperativeProjectActivityStudent;
import com.egao.common.module.cooperative.entity.vo.CooperativeProjectActivityStudentListVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 产教融合 学生活动mapper
 * @author root
 */
public interface CooperativeProjectActivityStudentMapper extends BaseMapper<CooperativeProjectActivityStudent> {

    /**
     * 查询列表
     * @param page
     * @return
     */
    List<CooperativeProjectActivityStudentListVO> listPage(@Param("page") PageParam<CooperativeProjectActivityStudent> page);

    /**
     * 查询活动列表
     * @param page
     * @return
     */
    List<CooperativeProjectActivityStudentListVO> listActivityPage(@Param("page") PageParam<CooperativeProjectActivityStudent> page);

}
