package com.egao.common.module.company.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.CompanyCheckRecord;
import com.egao.common.module.company.entity.vo.CompanyCheckRecordListVO;
import com.egao.common.module.company.mapper.CompanyCheckRecordMapper;
import com.egao.common.module.company.service.CompanyCheckRecordService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用人单位审核记录(CompanyCheckRecord)表服务实现类
 *
 * @author dl
 */
@Service
public class CompanyCheckRecordServiceImpl extends ServiceImpl<CompanyCheckRecordMapper , CompanyCheckRecord> implements CompanyCheckRecordService {

    @Override
    public List<CompanyCheckRecordListVO> listPage(PageParam<CompanyCheckRecordListVO> pageParam) {
        return baseMapper.listPage(pageParam);
    }
}
