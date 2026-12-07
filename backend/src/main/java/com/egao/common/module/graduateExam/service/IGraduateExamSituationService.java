package com.egao.common.module.graduateExam.service;

import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.graduateExam.entity.GraduateExamSituation;
import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.module.graduateExam.entity.vo.CollegeStatisticsVo;
import com.egao.common.module.graduateExam.entity.vo.GraduateExamSituationVo;
import com.egao.common.module.system.entity.User;

import javax.servlet.http.HttpServletResponse;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author ld
 * @since 2025-11-11
 */
public interface IGraduateExamSituationService extends IService<GraduateExamSituation> {

    PageResult<CollegeStatisticsVo> getCollegeStatistics(PageParam<CollegeStatisticsVo> model);

    PageResult<GraduateExamSituationVo> listPage(PageParam<GraduateExamSituation> param);

    JsonResult read(Integer id);

    JsonResult read();

    JsonResult signAdd(GraduateExamSituation model);

    JsonResult signUpdate(GraduateExamSituation model);

    JsonResult preliminaryUpdate(GraduateExamSituation model);

    JsonResult secondUpdate(GraduateExamSituation model);

    JsonResult delete(Integer[] ids);

    void export(int yearId, HttpServletResponse response);
}
