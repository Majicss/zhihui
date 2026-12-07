package com.egao.common.module.graduateExam.mapper;

import com.egao.common.core.web.PageParam;
import com.egao.common.module.graduateExam.entity.GraduateExamSituation;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.module.graduateExam.entity.vo.CollegeStatisticsVo;
import com.egao.common.module.graduateExam.entity.vo.GraduateExamSituationVo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author ld
 * @since 2025-11-11
 */
public interface GraduateExamSituationMapper extends BaseMapper<GraduateExamSituation> {

    /**
     * 基于学院的考研报名人数
     * @param yearId
     * @return
     */
    List<CollegeStatisticsVo> collegeStudentSignCount(@Param("yearId") Integer yearId, @Param("collegeCodes") List<String> collegeCodes);

    /**
     * 基于学院的本校本专业人数
     * @param yearId
     * @return
     */
    List<CollegeStatisticsVo> collegeThisSchThisMajCount(@Param("yearId") Integer yearId, @Param("collegeCodes") List<String> collegeCodes);

    /**
     * 基于学院的本校跨专业人数
     * @param yearId
     * @return
     */
    List<CollegeStatisticsVo> collegeThisSchDiffMajCount(@Param("yearId") Integer yearId, @Param("collegeCodes") List<String> collegeCodes);

    /**
     * 基于学院的本校跨专业人数
     * @param yearId
     * @return
     */
    List<CollegeStatisticsVo> collegeOtherSchThisMajCount(@Param("yearId") Integer yearId, @Param("collegeCodes") List<String> collegeCodes);

    /**
     * 基于学院的本校跨专业人数
     * @param yearId
     * @return
     */
    List<CollegeStatisticsVo> collegeOtherSchDiffMajCount(@Param("yearId") Integer yearId, @Param("collegeCodes") List<String> collegeCodes);

    /**
     * 基于学院已参加考研人数
     * @param yearId
     * @return
     */
    List<CollegeStatisticsVo> collegeParticipateCount(@Param("yearId") Integer yearId, @Param("collegeCodes") List<String> collegeCodes);

    /**
     * 基于学院的预估进入复试人数
     * @param yearId
     * @return
     */
    List<CollegeStatisticsVo> collegeExpectSecCount(@Param("yearId") Integer yearId, @Param("collegeCodes") List<String> collegeCodes);

    /**
     * 基于学院的计划二战人数（初试）
     * @param yearId
     * @return
     */
    List<CollegeStatisticsVo> collegePlanSecCount(@Param("yearId") Integer yearId, @Param("collegeCodes") List<String> collegeCodes);

    /**
     * 基于学院的进入复试人数
     * @param yearId
     * @return
     */
    List<CollegeStatisticsVo> collegeEnterInterviewCount(@Param("yearId") Integer yearId, @Param("collegeCodes") List<String> collegeCodes);

    /**
     * 基于学院的录取人数
     * @param yearId
     * @return
     */
    List<CollegeStatisticsVo> collegeAdmittedCount(@Param("yearId") Integer yearId, @Param("collegeCodes") List<String> collegeCodes);

    /**
     * 基于学院的决定二战人数（复试）
     * @param yearId
     * @return
     */
    List<CollegeStatisticsVo> collegeDecideSecCount(@Param("yearId") Integer yearId, @Param("collegeCodes") List<String> collegeCodes);


    List<GraduateExamSituation> listPage(@Param("page")PageParam<GraduateExamSituation> page);

}
