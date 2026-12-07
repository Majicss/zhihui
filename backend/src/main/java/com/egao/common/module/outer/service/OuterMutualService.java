package com.egao.common.module.outer.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.outer.entity.OuterMutual;
import java.util.List;

/**
 * 校外双选会接口
 * @author pyx
 */
public interface OuterMutualService extends IService<OuterMutual> {
    /**
     * 分页查询校外双选会信息
     * @param pageParam 分页对象
     * @return
     */
    List<OuterMutual> listPage(PageParam<OuterMutual> pageParam);

    /**
     * 添加信息
     * @param outerMutual 校外双选会信息
     * @return
     */
    JsonResult insertOuterMutual(OuterMutual outerMutual);

    /**
     * 修改信息信息
     * @param outerMutual 校外双选会信息
     * @return
     */
    JsonResult updateOuterMutual(OuterMutual outerMutual);

    /**
     * 根据id删除信息
     * @param id 信息id
     * @return
     */
    JsonResult deleteOuterMutual(Integer id);

    /**
     * 根据id查询单个校外双选会信息
     * @param id 信息id
     * @return
     */
    JsonResult getId(Integer id);
}
