package com.egao.common.module.graduateExam.entity.vo;

import lombok.Data;

@Data
public class GraduateExamSituationVo {

    /**
     * model字段
     */
    private Integer id;

    private Integer studentId;

    private Integer yearId;

    private String xm;

    private String xh;

    private String collegeCode;

    private String majorCode;

    private String intendedSchoolCode;

    private String intendedMajorCode;

    private Integer registrationStatus;

    private Integer isParticipateExam;

    private Integer examScore;

    private Integer expectedInterview;

    private Integer planSecondPre;

    private Integer isEnterInterview;

    private Integer isAdmitted;

    private Integer planSecondRe;

    /**
     * vo字段
     */
    private String collegeName;

    private String majorName;

    private String intendedSchoolName;

    private String intendedMajorName;

    private String registrationStatusVal;

    private String isParticipateExamVal;

    private String expectedInterviewVal;

    private String planSecondPreVal;

    private String isEnterInterviewVal;

    private String isAdmittedVal;

    private String planSecondReVal;
}
