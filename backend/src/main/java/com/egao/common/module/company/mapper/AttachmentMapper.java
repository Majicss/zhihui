package com.egao.common.module.company.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.module.company.entity.Attachment;
import org.springframework.stereotype.Repository;

/**
 * 附件表(Attachment)表数据库访问层
 *
 * @author dl
 * @since 2021-02-22 09:07:15
 */
@Repository
public interface AttachmentMapper extends BaseMapper<Attachment> {

}