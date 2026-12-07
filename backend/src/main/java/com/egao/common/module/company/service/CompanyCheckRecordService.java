package com.egao.common.module.company.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.CompanyCheckRecord;
import com.egao.common.module.company.entity.vo.CompanyCheckRecordListVO;

import java.util.List;

/**
 * 用人单位审核日志(CompanyCheckRecord)表服务接口
 * @author dl
 */
public interface CompanyCheckRecordService extends IService<CompanyCheckRecord> {
    /**
     * 单位审核日志列表查询
     * @param pageParam 分页对象
     * @return CompanyListVO 单位列表VO
     */
    List<CompanyCheckRecordListVO> listPage(PageParam<CompanyCheckRecordListVO> pageParam);
}
