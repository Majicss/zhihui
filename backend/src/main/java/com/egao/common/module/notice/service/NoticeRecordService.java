package com.egao.common.module.notice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.module.notice.entity.NoticeRecord;
import com.egao.common.module.notice.utils.NoticeRecordExport;

import java.util.List;

/**
 * NoticeRecord service
 * @author root
 */
public interface NoticeRecordService extends IService<NoticeRecord> {

    /**
     * 根据通知ID查询通知记录
     * 发送时间倒叙
     * @param noticeId
     * @return
     */
    List<NoticeRecordExport> exportList(Integer noticeId);
}
