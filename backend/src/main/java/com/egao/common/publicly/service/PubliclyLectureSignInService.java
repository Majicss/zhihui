package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.integral.entity.Integral;

/**
 * 讲座签到接口
 * @author pyx
 * @date 2021/4/30
 */
public interface PubliclyLectureSignInService extends IService<Integral> {
    /**
     * 讲座签到
     * @param code 学生code
     * @param lectureId 讲座id
     * @return JsonResult
     */
    JsonResult signIn(String code, Integer lectureId);

    /**
     * 讲座报名
     * @param studentId 学生id
     * @param lectureId 讲座id
     * @return
     */
    JsonResult applyLecture(Integer studentId, Integer lectureId);
}
