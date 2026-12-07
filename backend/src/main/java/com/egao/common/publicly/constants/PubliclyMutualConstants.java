package com.egao.common.publicly.constants;

/**
 * 双选会报名状态
 * @author  pyx
 */
public class PubliclyMutualConstants {
    /**
     * 报名时间未到达
     */
    public static final Integer APPLY_TIME_WAIT = 0;

    /**
     * 可以报名
     */
    public static final Integer APPLY_SUCCESS = 1;

    /**
     * 报名时间截止
     */
    public static final Integer APPLY_TIME_PASS = 2;

    /**
     * 取消报名
     */
    public static final Integer APPLY_CANCEL = 3;

    /**
     * 报名人数已经满
     */
    public static final Integer APPLY_STUDENT_FULL = 4;

    /**
     * 审核未通过
     */
    public static final Integer AUDIT_RETRACE = 5;

    /**
     * 审核通过
     */
    public static final Integer APPLY_REPETITION = 6;

    /**
     * 待核中
     */
    public static final Integer AUDIT_ING = 7;

    /**
     * 未开放报名
     */
    public static final Integer APPLY_UNOPEN = 8;

}
