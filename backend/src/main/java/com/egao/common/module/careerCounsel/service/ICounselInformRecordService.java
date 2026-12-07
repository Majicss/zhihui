package com.egao.common.module.careerCounsel.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.careerCounsel.entity.CounselInformRecord;


/**
 *  服务接口
 * @author ly
 */
public interface ICounselInformRecordService extends IService<CounselInformRecord> {
    /**
     * 发送通知
     * @param  xh
     * @return JsonResult
     */
    JsonResult send(String[] xh, String content);

}