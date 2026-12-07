package com.egao.common.module.counsel;

/**
 * 预约咨询常量
 * @author lym
 * @date 2022/2/10 15:07
 */
public class CounselConstants {

    /** 预约咨询状态 正常 */
    public static final String COUNSEL_STATE = "0";
    /** 预约咨询状态 取消 */
    public static final String COUNSEL_STATE_CANCEL = "1";

    /** 日历类型 时间段 */
    public static final String CALENDAR_TYPE_TIME = "1";
    /** 日历类型 无预约 */
    public static final String CALENDAR_TYPE_NON = "2";
    /** 日历类型 开放预约 */
    public static final String CALENDAR_TYPE_COUNSEL = "3";

    /** 咨询反馈 已反馈 */
    public static final String FEEDBACK_STATE = "0";
    /** 咨询反馈 未反馈 */
    public static final String FEEDBACK_STATE_NON = "1";

    /** 学生预约状态 预约 */
    public static final String STUDENT_STATE = "0";
    /** 学生预约状态 赴约 */
    public static final String STUDENT_STATE_PROMISE= "1";
    /** 学生预约状态 取消 */
    public static final String STUDENT_STATE_CANCEL = "2";

    public static final String[] FEEDBACK_TYPE = new String[]{"预约安排", "咨询态度", "咨询时间", "咨询水平", "帮助程度", "推荐CAC"};
}
