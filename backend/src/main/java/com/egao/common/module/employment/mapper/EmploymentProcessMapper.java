package com.egao.common.module.employment.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.module.employment.entity.EmploymentProcess;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author lym
 * @date 2023/4/26 10:16
 */
public interface EmploymentProcessMapper extends BaseMapper<EmploymentProcess> {

    /**
     * 统计
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return List<EmploymentProcess>
     */
    List<EmploymentProcess> statistics(@Param("startTime") String startTime, @Param("endTime") String endTime);
}
