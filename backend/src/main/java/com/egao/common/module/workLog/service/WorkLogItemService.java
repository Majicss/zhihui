package com.egao.common.module.workLog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.workLog.entity.WorkLogItem;

import java.util.List;

/**
 *  服务接口
 * @author shu
 */
public interface WorkLogItemService extends IService<WorkLogItem> {

    /**
     * 添加
     * @param workLogItem 信息
     * @return JsonResult
     */
    JsonResult add(WorkLogItem workLogItem);

    /**
     * 修改信息
     * @param workLogItem 信息
     * @return JsonResult
     */
    JsonResult update(WorkLogItem workLogItem);

    /**
     * 根据id删除
     * @param ids id
     * @return JsonResult
     */
    JsonResult delete(List<Integer> ids);

    /**
     * 根据id查询单个信息
     * @param id id
     * @return JsonResult
     */
    JsonResult read(Integer id);

}