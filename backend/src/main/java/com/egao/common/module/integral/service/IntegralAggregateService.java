package com.egao.common.module.integral.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.integral.entity.IntegralAggregate;

/**
 * @author pyx
 * @date 2021/5/10
 */
public interface IntegralAggregateService extends IService<IntegralAggregate> {
    /**
     * 判断积分表中是否有学生,若没有则添加学生信息
     * @param studentId 学生id
     * @return IntegralAggregate
     */
    IntegralAggregate studentIntegral(Integer studentId);

    /**
     * 添加积分
     * @param studentId 学生id
     * @param integer 积分
     */
    void updateIntegral(Integer studentId,Integer integer);
}
