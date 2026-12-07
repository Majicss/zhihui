package com.egao.common.module.cooperative.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cooperative.entity.CooperativeProjectRecord;
import com.egao.common.module.cooperative.entity.vo.CooperativeProjectRecordListVO;

import java.util.List;

/**
 * 产教融合项目记录接口
 * @author root
 */
public interface CooperativeProjectRecordService extends IService<CooperativeProjectRecord> {

    /**
     * 添加记录
     * @param cooperativeProjectRecord
     */
    void add(CooperativeProjectRecord cooperativeProjectRecord);

    /**
     * 项目记录分页列表
     * @param page
     * @return
     */
    List<CooperativeProjectRecordListVO> listPage(PageParam<CooperativeProjectRecord> page);
}
