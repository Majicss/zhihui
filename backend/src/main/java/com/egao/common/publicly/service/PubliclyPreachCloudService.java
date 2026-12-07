package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.PreachCloud;
import com.egao.common.publicly.entity.PubliclyCareerVO;

import java.util.HashMap;
import java.util.List;

/**
 * 首页空中宣讲会接口
 * @author pyx
 */
public interface PubliclyPreachCloudService extends IService<PreachCloud> {
    /**
     * 分页查询空中宣讲会
     * @param pageParam 分页参数
     * @return
     */
    List<PubliclyCareerVO> listPage(PageParam<PubliclyCareerVO> pageParam);

    /**
     * 根据id查看空中宣讲会详情
     * @param id
     * @return
     */
    PreachCloud getId(Integer id);

    /**
     * 空中宣讲会总点击量
     * @param createTimeMap 创建时间范围
     * @return
     */
    Integer allHists(HashMap<String, String> createTimeMap);
}
