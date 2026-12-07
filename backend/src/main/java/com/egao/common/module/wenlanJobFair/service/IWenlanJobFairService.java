package com.egao.common.module.wenlanJobFair.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.wenlanJobFair.entity.WenlanJobFair;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.wenlanJobFair.entity.WenlanJobFairVo;


/**
 * 文澜职汇活动信息表 服务接口
 * @author ly
 */
public interface IWenlanJobFairService extends IService<WenlanJobFair> {

    /**
     * 学院端
     */

    /**
     * 学院查询文澜职汇活动信息表列表
     *
     * @param page
     * @return PageResult<WenlanJobFair>
     */
    PageResult<WenlanJobFairVo> collegeList(PageParam<WenlanJobFair> page);

    /**
     * 根据id查询单个文澜职汇活动信息表信息
     * @param id 文澜职汇活动信息表id
     * @return JsonResult
     */
    JsonResult read(Integer id);

    /**
     * 添加文澜职汇活动信息表
     * @param model 文澜职汇活动信息表信息
     * @return JsonResult
     */
    JsonResult add(WenlanJobFair model);

    /**
     * 修改文澜职汇活动信息表信息
     * @param model 文澜职汇活动信息表信息
     * @return JsonResult
     */
    JsonResult update(WenlanJobFair model);

    /**
     * 根据ids删除文澜职汇活动信息表
     * @param ids 文澜职汇活动信息表ids
     * @return JsonResult
     */
    JsonResult delete(Integer[] ids);

    /**
     * 就业中心端
     */

    /**
     * 就业中心查询文澜职汇活动信息表列表
     *
     * @param page
     * @return PageResult<WenlanJobFair>
     */
    PageResult<WenlanJobFairVo> list(PageParam<WenlanJobFair> page);

}