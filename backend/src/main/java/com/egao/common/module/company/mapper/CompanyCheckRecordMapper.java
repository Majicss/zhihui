package com.egao.common.module.company.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.CompanyCheckRecord;
import com.egao.common.module.company.entity.vo.CompanyCheckRecordListVO;
import com.egao.common.module.company.entity.vo.CompanyListVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 单位审核日志接口mapper
 * @author dl
 */
@Repository
public interface CompanyCheckRecordMapper extends BaseMapper<CompanyCheckRecord> {
    /**
     * 查询单位
     * @author
     * @param page 单位分页
     * @return 单位列表
     */
    List<CompanyCheckRecordListVO> listPage(@Param("page") PageParam<CompanyCheckRecordListVO> page);
}
