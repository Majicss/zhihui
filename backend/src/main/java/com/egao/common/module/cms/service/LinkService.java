package com.egao.common.module.cms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.cms.entity.Link;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 友情链接接口
 * @author pyx
 */
public interface LinkService extends IService<Link> {
    /**
     * 分页查询链接
     * @param pageParam 分页参数
     * @return
     */
    List<Link> listPage(PageParam<Link> pageParam);

    /**
     * 根据id查询单个链接
     * @param id 链接id
     * @return
     */
    JsonResult getId(Integer id);

    /**
     * 添加链接
     * @param link 链接信息
     * @return
     */
    JsonResult insertLink(Link link);

    /**
     * 修改链接
     * @param link 链接信息
     * @return
     */
    JsonResult updateLink(Link link);

    /**
     * 根据id删除链接
     * @param id 链接id
     * @return
     */
    JsonResult deleteById(Integer id);
}
