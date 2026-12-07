package com.egao.common.publicly.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cms.entity.Official;
import com.egao.common.publicly.entity.PubliclyCareerVO;
import com.egao.common.publicly.entity.OfficialVO;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;

/**
 * 公务员信息mapper接口
 * @author pyx
 */
public interface PubliclyOfficialMapper extends BaseMapper<Official> {
    /**
     * 分页查询公务员信息
     * @param page 分页参数
     * @return
     */
    List<OfficialVO> listPage(@Param("page") PageParam<PubliclyCareerVO> page);

    /**
     * 查询全屋公务员类别信息列表
     * @return
     */
    List<OfficialVO> crawlerList();

    /**
     * 公考资讯板块总点击量
     * @param createTimeMap 创建时间范围
     * @return
     */
    Integer allHists(@Param("createTimeMap") HashMap<String, String> createTimeMap);
}
