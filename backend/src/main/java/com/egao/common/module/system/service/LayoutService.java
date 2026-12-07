package com.egao.common.module.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.system.entity.Layout;

import java.util.List;

/**
 * 网页管理接口
 * @author pyx
 */
public interface LayoutService extends IService<Layout> {
    /**
     * 分页查询网页
     * @param pageParam 分页参数
     * @return 分页结果
     */
    List<Layout> listPage(PageParam<Layout> pageParam);

    /**
     * 添加网页
     * @param layout 网页信息
     * @return
     */
    JsonResult insertLayout(Layout layout);

    /**
     * 修改网页
     * @param layout 网页信息
     * @return
     */
    JsonResult updateLayout(Layout layout);

    /**
     * 根据id删除单个网页
     * @param id
     * @return
     */
    JsonResult deleteLayout(Integer id);

    /**
     * 根据id查询单个网页的全部信息
     * @param id
     * @return
     */
    JsonResult get(Integer id);
}
