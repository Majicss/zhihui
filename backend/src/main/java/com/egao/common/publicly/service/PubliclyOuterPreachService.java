package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.outer.entity.OuterPreach;
import com.egao.common.publicly.entity.PubliclyCareerVO;

import java.util.HashMap;
import java.util.List;

/**
 * 首页校外宣讲会接口
 * @author pyx
 */
public interface PubliclyOuterPreachService extends IService<OuterPreach> {
    /**
     * 分页查询校外宣讲会
     * @param pageParam
     * @return
     */
    List<PubliclyCareerVO> listPage(PageParam<PubliclyCareerVO> pageParam);

    /**
     * 根据id查找校外宣讲会详情信息
     * @param id
     * @return
     */
    OuterPreach getId(Integer id);

    /**
     * 校外宣讲会点击总量
     * @param createTimeMap
     * @return
     */
    Integer allHists(HashMap<String, String> createTimeMap);


    /**
     * 根据标题查询外部宣讲信息
     *
     * @param title 宣讲标题，用于查询校外宣讲信息
     * @param outerPreachId 宣讲Id，用于查询校外宣讲信息
     * @return JsonResult 包含查询结果的JsonResult对象
     */
    JsonResult queryOuterPreachFromTitle(String title,Integer outerPreachId);
}
