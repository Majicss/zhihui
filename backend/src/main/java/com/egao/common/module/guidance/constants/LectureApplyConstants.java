package com.egao.common.module.guidance.constants;

/**
 * 报名讲座常量工具类
 * @author pyx
 */
public class LectureApplyConstants {
    /**
     * 报名时间未到达
     */
    public static final Integer APPLY_TIME_WAIT = 0;

    /**
     * 在报名时间内
     */
    public static final Integer APPLY_SUCCESS = 1;

    /**
     * 报名时间已过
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
     * 已经报名通过(重复报名)
     */
    public static final Integer APPLY_REPETITION = 6;

    /**
     * 审核中(重复报名)
     */
    public static final Integer AUDIT_ING = 7;
}
