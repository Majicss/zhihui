package com.egao.common.module.world.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.world.entity.WorldGameLink;

import java.util.List;

/**
 * 友情链接接口
 * @author pyx
 */
public interface WorldGameLinkService extends IService<WorldGameLink> {
    /**
     * 分页查询链接
     * @param pageParam 分页参数
     * @return
     */
    List<WorldGameLink> WorldGameListPage(PageParam<WorldGameLink> pageParam);

    /**
     * 根据id查询单个链接
     * @param id 链接id
     * @return
     */
    JsonResult getId(Integer id);

    /**
     * 添加链接
     * @param worldGameLink 链接信息
     * @return
     */
    JsonResult insertWorldGameLink(WorldGameLink worldGameLink);

    /**
     * 修改链接
     * @param worldGameLink 链接信息
     * @return
     */
    JsonResult updateWorldGameLink(WorldGameLink worldGameLink);

    /**
     * 根据id删除链接
     * @param id 链接id
     * @return
     */
    JsonResult deleteById(Integer id);
}
