package com.egao.common.module.chsi.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.chsi.entity.ChsiRecord;

import java.util.List;

/**
 * @Description:
 * @Author: Athrun
 * @Date: 2025/04/29
 * @Version 1.0
 */
public interface ChsiRecordService extends IService<ChsiRecord> {

    ChsiRecord getRecord(String jobId);

    JsonResult detail(Integer id);

    List<ChsiRecord> listPage(PageParam<ChsiRecord> page);

    JsonResult getRecordMap();

}
