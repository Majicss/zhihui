package com.egao.common.module.company.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.module.company.entity.CompanyQuestion;
import com.egao.common.module.company.entity.CompanyQuestionnaireExcel;
import com.egao.common.module.company.entity.vo.CompanyStatisticsVO;


import java.util.List;

/**
 * @author warmwind
 * @since 2024-09-02 下午3:31
 */
public interface CompanyQuestionMapper extends BaseMapper<CompanyQuestion> {

    List<CompanyQuestionnaireExcel> listExcel();

    CompanyStatisticsVO statistics();
}
