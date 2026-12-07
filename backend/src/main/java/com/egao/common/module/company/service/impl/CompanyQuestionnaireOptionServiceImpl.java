package com.egao.common.module.company.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.module.company.entity.CompanyQuestionnaireOption;
import com.egao.common.module.company.mapper.CompanyQuestionnaireOptionMapper;
import com.egao.common.module.company.service.CompanyQuestionnaireOptionService;
import org.springframework.stereotype.Service;

/**
 * @author lym
 * @date 2023/3/10 10:35
 */
@Service
public class CompanyQuestionnaireOptionServiceImpl extends ServiceImpl<CompanyQuestionnaireOptionMapper, CompanyQuestionnaireOption>
        implements CompanyQuestionnaireOptionService {
}
