package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.outer.entity.OuterMutual;
import com.egao.common.publicly.entity.PubliclyCareerVO;

import java.util.HashMap;
import java.util.List;

/**
 * 首页校外双选会接口
 * @author pyx
 */
public interface PubliclyOuterMutualService extends IService<OuterMutual>  {
    /**
     * 分页查询校外双选会
     * @param pageParam 分页参数
     * @return
     */
    List<PubliclyCareerVO> listPage(PageParam<PubliclyCareerVO> pageParam);

    /**
     * 根据id查询校外双选会
     * @param id
     * @return
     */
    OuterMutual getId(Integer id);

    /**
     * 校外双选会总点击量
     * @param createTimeMap 创建时间范围
     * @return
     */
    Integer allHists(HashMap<String, String> createTimeMap);


    /**
     * 根据标题查询校外双选会信息
     * 该方法用于通过标题来查询校外双选会信息，
     *
     * @param title 标题字符串，用于查询校外双选会信息
     * @param outerMutualId 双选会Id，用于查询校外双选会信息
     * @return 返回一个包含查询结果的JsonResult对象，其中包含校外双选会或者相应的错误信息
     */
    JsonResult queryOuterMutualFromTitle(String title,Integer outerMutualId);
}
