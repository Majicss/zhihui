package com.egao.common.module.counsel.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.counsel.entity.CounselStudentFeedback;

/**
 * @author lym
 * @date 2022/1/24 17:12
 */
public interface CounselStudentFeedbackService extends IService<CounselStudentFeedback> {

    /**
     * 咨询反馈统计
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @return JsonResult
     */
    JsonResult feedbackStatistics(String startDate, String endDate);
}
