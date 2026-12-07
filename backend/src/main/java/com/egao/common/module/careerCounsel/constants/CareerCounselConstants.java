package com.egao.common.module.careerCounsel.constants;

public class CareerCounselConstants {
    /** 职业咨询 默认 未取消 */
    public static final Integer COUNSEL_STATUS_INIT = 0;
    /** 职业咨询 学生取消/老师取消 取消 */
    public static final Integer COUNSEL_STATUS_CANCEL = 1;
    /** 职业咨询 学生提交 待审核 */
    public static final Integer COUNSEL_STATUS_SUBMIT = 2;
    /** 职业咨询 老师审核 审核通过 */
    public static final Integer COUNSEL_STATUS_PASS = 3;
    /** 职业咨询 老师审核 审核不通过 */
    public static final Integer COUNSEL_STATUS_REJECT = 4;
    /** 职业咨询 已签到 */
    public static final Integer COUNSEL_STATUS_SIGN = 5;
    /** 职业咨询 未签到 */
    public static final Integer COUNSEL_STATUS_NO_SIGN = 6;
    /** 职业咨询 完成咨询 */
    public static final Integer COUNSEL_STATUS_FINISH = 7;
    /** 职业咨询 已反馈 */
    public static final Integer COUNSEL_STATUS_FEEDBACK = 8;

    /** 职业咨询 未被拉黑 */
    public static final Integer COUNSEL_NOT_BLACKLIST = 0;
    /** 职业咨询 被拉黑 */
    public static final Integer COUNSEL_BLACKLIST = 1;
}