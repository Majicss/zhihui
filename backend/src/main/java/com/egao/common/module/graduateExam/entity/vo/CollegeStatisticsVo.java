package com.egao.common.module.graduateExam.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class CollegeStatisticsVo {

    private List<String> collegeCodes;

    private Integer yearId;

    private String collegeCode;

    private String collegeName;

    //毕业生人数
    private Integer graduateNumber;

    //报名人数
    private Integer signNumber;

    //报名人数占毕业生人数的比例
    private Double proportionOfSignToGraduates;

    //本校本专业报名人数
    private Integer thisSchThisMajNum;

    //本校本专业报名人数占报名人数的比例
    private Double proportionOfThThToSign;

    //本校跨专业报名人数
    private Integer thisSchDifMajNum;

    //本校跨专业报名人数占报名人数的比例
    private Double proportionOfThDifToSign;

    //外校本专业报名人数
    private Integer otherSchThisMajNum;

    //外校本专业报名人数占报名人数的比例
    private Double proportionOfOthThToSign;

    //外校跨专业报名人数
    private Integer otherSchDifMajNum;

    //外校跨专业报名人数占报名人数的比例
    private Double proportionOfOthDifToSign;

    //已参加考研人数
    private Integer participateExamNum;

    //已参加考研人数占毕业生的比例
    private Double proportionOfParToGra;

    //预估进入复试人数
    private Integer expectedInterviewNum;

    //预估进入复试人数占已参加考研人数比例
    private Double proportionOfExpectToPar;

    //计划二次考研人数
    private Integer planSecExamNum;

    //计划二次考研人数占已参加考研人数比例
    private Double proportionOfPlanToPar;

    //进入复试人数
    private Integer enterInterviewNum;

    //进入复试人数占已参加考研人数比例
    private Double proportionOfEnterToPar;

    //录取人数
    private Integer isAdmittedNum;

    //录取人数占已参加考研人数比例
    private Double proportionOfAdmitToPar;

    //决定二次考研人数
    private Integer decideSecExamNum;

    //决定二次考研人数占毕业生人数的比例
    private Double proportionOfDecideToGra;

    private Integer nums;
}
