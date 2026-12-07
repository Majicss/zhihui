package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.Mutual;
import com.egao.common.publicly.entity.PubliclyCareerVO;
import com.egao.common.publicly.entity.PubliclyMutualCompanyVO;

import java.util.HashMap;
import java.util.List;

/**
 * 首页校内双选会接口
 * @author pyx
 */
public interface PubliclyMutualService extends IService<Mutual> {
    /**
     * 分页查询校内双选会
     * @param pageParam 分页参数
     * @return
     */
    List<PubliclyCareerVO> listPage(PageParam<PubliclyCareerVO> pageParam);

    /**
     * 根据id查询校内双选会
     * @param userId
     * @param id
     * @return
     */
    JsonResult getId(Integer userId, Integer id);

    /**
     * 根据id查询双选会招聘信息详情
     * @param mutualId
     * @return
     */
    JsonResult getApply(Integer mutualId,Integer companyId);

    /**
     * 校内双选会点击总量
     * @param createTimeMap
     * @return
     */
    Integer allHists(HashMap<String, String> createTimeMap);
}
