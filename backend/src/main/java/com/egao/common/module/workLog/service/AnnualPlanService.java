package com.egao.common.module.workLog.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.workLog.entity.AnnualPlan;


/**
 *  服务接口
 * @author shu
 */
public interface AnnualPlanService extends IService<AnnualPlan> {

    /**
     * 查询列表
     *
     * @param page
     * @return PageResult<AnnualPlan>
     */
    PageResult<AnnualPlan> list(PageParam<AnnualPlan> page);

    /**
     * 根据id查询单个信息
     * @param id id
     * @return JsonResult
     */
    JsonResult read(Integer id);

    /**
     * 添加
     * @param model 信息
     * @return JsonResult
     */
    JsonResult add(AnnualPlan model);

    /**
     * 修改信息
     * @param model 信息
     * @return JsonResult
     */
    JsonResult update(AnnualPlan model);

    /**
     * 根据ids删除
     * @param ids ids
     * @return JsonResult
     */
    JsonResult delete(Integer[] ids);

}