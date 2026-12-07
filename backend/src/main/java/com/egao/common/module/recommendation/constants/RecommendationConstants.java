package com.egao.common.module.recommendation.constants;

public class RecommendationConstants {
    /** 推荐表 学生提交 待提交  */
    public static final Integer RECOMMENDATION_STATUS_INIT = 0;
    /** 推荐表 学院审核 待审核 */
    public static final Integer RECOMMENDATION_STATUS_SUBMIT = 1;
    /** 推荐表 学院审核 审核通过 */
    public static final Integer RECOMMENDATION_STATUS_PASS = 2;
    /** 推荐表 学院审核 审核不通过 */
    public static final Integer RECOMMENDATION_STATUS_REJECT = 3;

    /** 性别 */
    public static final String XB = "xb";
    /** 学位 */
    public static final String XW = "xw";
    /** 政治面貌 */
    public static final String ZZMM = "zzmm";
    /** 民族 */
    public static final String MZ = "mz";
    /** 生源地 */
    public static final String SYSZD = "syszd";
    /** 学历 */
    public static final String XL = "xl";
    /** 学历 */
    public static final String FXXW = "fxxw";
    /** 婚姻状况*/
    public static final String HYZK = "hyzk";

    /** 普通高校毕业生就业证明 */
    public static final String GRAD_EMPL_CERT = "gradEmplCert";
    /** 本科生就业推荐表 */
    public static final String REC_UNDER_EMPL = "recUnderEmpl";
    /** 研究生就业推荐表 */
    public static final String REC_GRADUATE_EMPL = "recGraduateEmpl";
    /** 中央机关及其直属机构考试录用公务员就业推荐表 */
    public static final String Civil_App_Rec = "civilRec";
    /** 普通高校毕业生自由职业登记表 */
    public static final String FREE_Regis_Form = "freeRegisForm";
    /** 职慧定向（非在职）毕业生网签申请表 */
    public static final String Dir_App_Form = "dirAppForm";


    /** pdf未生成  */
    public static final Integer GEN_FLAG_NO = 0;
    /** pdf已生成 */
    public static final Integer GEN_FLAG_YES = 1;

}
