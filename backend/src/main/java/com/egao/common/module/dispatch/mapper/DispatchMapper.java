package com.egao.common.module.dispatch.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.dispatch.entity.Dispatch;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 派遣信息mapper
 * @author pyx
 * @Date 2021/6/25
 */
public interface DispatchMapper extends BaseMapper<Dispatch> {
    /**
     * 分页查询派遣信息
     * @param page 分页参数
     * @return
     */
    List<Dispatch> listPage(@Param("page") PageParam<Dispatch> page);

    /**
     * 获取所有就业状态
     * @param
     * @return
     */
    List<String> selectAllJobStates();

    /**
     * 获取所有就业类别
     * @param
     * @return
     */
    List<String> selectAllJobCategories();
}
