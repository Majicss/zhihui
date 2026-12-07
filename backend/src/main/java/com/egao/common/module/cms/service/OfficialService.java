package com.egao.common.module.cms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cms.entity.Official;

import java.util.List;

/**
 * 信息接口
 * @author pyx
 */
public interface OfficialService extends IService<Official> {
    /**
     * 分页查询信息信息
     * @param pageParam 分页对象
     * @return
     */
    List<Official> listPage(PageParam<Official> pageParam);

    /**
     * 添加信息
     * @param official 信息信息
     * @return
     */
    JsonResult insertOfficial(Official official);

    /**
     * 修改信息信息
     * @param official 信息信息
     * @return
     */
    JsonResult updateOfficial(Official official);

    /**
     * 根据id删除信息
     * @param id 信息id
     * @return
     */
    JsonResult deleteOfficial(Integer id);

    /**
     * 根据id查询单个信息信息
     * @param id 信息id
     * @return
     */
    JsonResult getId(Integer id);
}
