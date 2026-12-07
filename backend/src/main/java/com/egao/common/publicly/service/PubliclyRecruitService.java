package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.Recruit;
import com.egao.common.publicly.entity.PubliclyCareerVO;

import java.util.HashMap;
import java.util.List;

/**
 * 招聘信息接口
 * @author pyx
 */
public interface PubliclyRecruitService extends IService<Recruit> {
    /**
     * 查询招聘信息
     * @param pageParam 分页参数
     * @return
     */
    List<PubliclyCareerVO> listPage(PageParam<PubliclyCareerVO> pageParam);

    /**
     * 招聘信息详情
     * @param id
     * @return
     */
    Recruit getId(Integer id);

    /**
     * 在线招聘总点击量
     * @param createTimeMap 创建时间间隔
     * @param type 类型(1在线招聘，2实习招聘)
     * @return
     */
    Integer allHists(HashMap<String, String> createTimeMap, Integer type);
}
