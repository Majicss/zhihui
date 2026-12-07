package com.egao.common.module.student.constants;

/**
 * 空白协议常量类
 * @author lym
 */
public class StudentSignBlankConstants {

    /** 审核状态 通过 */
    public static final Integer CHECK_STATE_PASS = 0;
    /** 审核状态 不通过 */
    public static final Integer CHECK_STATE_FAIL = 1;
    /** 审核状态 学生上传待审核 */
    public static final Integer CHECK_STATE_WAIT = 2;
    /** 审核状态 学生待上传 */
    public static final Integer CHECK_STATE_STUDENT_WAIT = 3;
    /** 审核状态 作废 */
    public static final Integer CHECK_STATE_COLLEGE_FAIL = 4;

    /** 签约状态 已签约 */
    public static final Integer SIGN_STATE_PASS = 0;
    /** 签约状态 已解约 */
    public static final Integer SIGN_STATE_TERMINATION = 1;
    /** 签约状态 未签约 */
    public static final Integer SIGN_STATE_WAIT = 2;

    /** 查询类别 全部 */
    public static final String CATEGORY_0 = "0";
    /** 查询类别 (学院)待审核 */
    public static final String CATEGORY_1 = "1";
    /** 查询类别 学生待上传 */
    public static final String CATEGORY_2 = "2";
    /** 查询类别 学院通过待签约 */
    public static final String CATEGORY_3 = "3";
    /** 查询类别 已签约 */
    public static final String CATEGORY_4 = "4";
    /** 查询类别 已解约 */
    public static final String CATEGORY_5 = "5";
    /** 查询类别 作废 */
    public static final String CATEGORY_6 = "6";

    /** 单个学生空白协议最大次数 3次 */
    public static final Integer BLANK_COUNT = 3;
}
