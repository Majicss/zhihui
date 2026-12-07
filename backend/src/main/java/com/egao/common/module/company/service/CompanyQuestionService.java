package com.egao.common.module.company.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.module.company.entity.CompanyQuestion;
import com.egao.common.module.company.entity.CompanyQuestionnaire;
import com.egao.common.module.company.entity.vo.CompanyStatisticsVO;

import javax.servlet.http.HttpServletResponse;

/**
 * @author warmwind
 * @since 2024-09-02 下午3:30
 */
public interface CompanyQuestionService extends IService<CompanyQuestion> {

    void exportExcel(HttpServletResponse response);

    CompanyStatisticsVO statistics();
}
