package com.egao.common.module.cooperative.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.cooperative.entity.CooperativeProjectRecord;
import com.egao.common.module.cooperative.entity.vo.CooperativeProjectRecordListVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * mapper
 * @author root
 */
public interface CooperativeProjectRecordMapper extends BaseMapper<CooperativeProjectRecord> {

    /**
     * 查询项目记录集合
     * @param page
     * @return
     */
    List<CooperativeProjectRecordListVO> listPage(@Param("page")PageParam<CooperativeProjectRecord> page);
}
