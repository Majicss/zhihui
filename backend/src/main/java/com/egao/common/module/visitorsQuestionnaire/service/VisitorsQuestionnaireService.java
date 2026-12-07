package com.egao.common.module.visitorsQuestionnaire.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.module.visitorsQuestionnaire.entity.VisitorsQuestionnaire;

/**
 * @author lym
 * @date 2024/6/13 17:19
 */
public interface VisitorsQuestionnaireService extends IService<VisitorsQuestionnaire> {

    /**
     * 保存
     * @param visitorsQuestionnaire visitorsQuestionnaire
     */
    void saveVq(VisitorsQuestionnaire visitorsQuestionnaire);
}
