package com.egao.common.module.careerCounsel.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.careerCounsel.entity.CounselFeedback;
import com.egao.common.core.web.PageParam;


/**
 *  服务接口
 * @author ly
 */
public interface ICounselFeedbackService extends IService<CounselFeedback> {
    /**
     * 添加
     * @param model 信息
     * @return JsonResult
     */
    JsonResult add(CounselFeedback model);

    /**
     * 根据counselRecordId查询单个信息
     * @param counselRecordId counsel_record_id
     * @return JsonResult
     */
    JsonResult read(Integer counselRecordId);

    /**
     * 根据counselRecordIds删除
     * @param counselRecordIds counselRecordIds
     * @return JsonResult
     */
    JsonResult delete(Integer[] counselRecordIds);

}