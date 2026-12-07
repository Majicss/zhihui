package com.egao.common.module.symposium.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.symposium.entity.Symposium;
import com.egao.common.core.web.PageParam;


/**
 * 座谈会记录表 服务接口
 * @author ly
 */
public interface ISymposiumService extends IService<Symposium> {

    /**
     * 查询座谈会记录表列表
     * @param page
     * @return PageResult<Symposium>
     */
    PageResult<Symposium> list(PageParam<Symposium> page);

    /**
     * 根据id查询单个座谈会记录表信息
     * @param id 座谈会记录表id
     * @return JsonResult
     */
    JsonResult read(Integer id);

    /**
     * 添加座谈会记录表
     * @param model 座谈会记录表信息
     * @return JsonResult
     */
    JsonResult add(Symposium model);

    /**
     * 修改座谈会记录表信息
     * @param model 座谈会记录表信息
     * @return JsonResult
     */
    JsonResult update(Symposium model);

    /**
     * 根据ids删除座谈会记录表
     * @param ids 座谈会记录表ids
     * @return JsonResult
     */
    JsonResult delete(Integer[] ids);

}