package com.egao.common.module.company.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.module.company.entity.CompanyQuestionnaire;
import com.egao.common.module.company.mapper.CompanyQuestionnaireMapper;
import com.egao.common.module.company.service.CompanyQuestionnaireService;
import org.springframework.stereotype.Service;

/**
 * @author lym
 * @date 2023/3/10 10:11
 */
@Service
public class CompanyQuestionnaireServiceImpl extends ServiceImpl<CompanyQuestionnaireMapper, CompanyQuestionnaire> implements CompanyQuestionnaireService {
}
