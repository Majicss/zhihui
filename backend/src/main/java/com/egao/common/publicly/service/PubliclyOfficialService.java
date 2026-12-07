package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cms.entity.Official;
import com.egao.common.publicly.entity.PubliclyCareerVO;
import com.egao.common.publicly.entity.OfficialVO;

import java.util.HashMap;
import java.util.List;

/**
 * 首页公务员管理接口
 * @author pyx
 */
public interface PubliclyOfficialService extends IService<Official> {
    /**
     * 公务员管理按条件分页
     * @param pageParam 分页参数
     * @return
     */
    List<OfficialVO> listPage(PageParam<PubliclyCareerVO> pageParam);

    /**
     * 查询全部公务员类别列表
     * @return
     */
    List<OfficialVO> crawlerList();

    /**
     * 根据id查找公务员信息详情
     * @param id
     * @return
     */
    Official getId(Integer id);

    /**
     * 公考资讯板块总点击量
     * @param createTimeMap 创建时间范围
     * @return
     */
    Integer allHists(HashMap<String, String> createTimeMap);
}
