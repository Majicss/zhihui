package com.egao.common.module.notice.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.module.notice.entity.NoticeRecord;
import com.egao.common.module.notice.utils.NoticeRecordExport;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * NoticeRecord mapper
 * @author root
 */
public interface NoticeRecordMapper extends BaseMapper<NoticeRecord> {

    /**
     * 查询记录
     * @param noticeId
     * @return
     */
    List<NoticeRecordExport> exportList(@Param("noticeId") Integer noticeId);
}
