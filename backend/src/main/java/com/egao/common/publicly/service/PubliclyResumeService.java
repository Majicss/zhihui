package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.push.entity.PushMsg;

import javax.mail.MessagingException;
import java.net.URISyntaxException;

/**
 * 推送简历接口
 * @author pyx
 */
public interface PubliclyResumeService extends IService<PushMsg> {
    /**
     * 推送简历
     * @param id 推送信息id
     * @return
     */
    JsonResult pushResume(Integer id) throws MessagingException;
}
