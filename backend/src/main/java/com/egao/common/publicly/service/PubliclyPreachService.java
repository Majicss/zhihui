package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.Preach;
import com.egao.common.publicly.entity.PubliclyCareerVO;

import java.util.HashMap;
import java.util.List;

/**
 * 校内宣讲会信息接口
 * @author pyx
 */
public interface PubliclyPreachService extends IService<Preach> {
    /**
     * 分页查询校内宣讲会信息
     * @param pageParam
     * @return
     */
    List<PubliclyCareerVO> listPage(PageParam<PubliclyCareerVO> pageParam);

    /**
     * 根据id查看详情
     * @param id
     * @return
     */
    Preach getId(Integer id);

    /**
     * 校内宣讲会总点击量
     * @param createTimeMap
     * @return
     */
    Integer allHists(HashMap<String, String> createTimeMap);
}
