package com.egao.common.module.system.constants;

/**
 * 用户常量工具类
 * @author lym
 */
public class UserConstants {

    /** 管理学生范围 全部 */
    public static final String STUDENT_SCOPE_ALL = "0";

    /** 管理学生范围 某个范围 范围条件是学生对象中'辅导员用户ID'属性 */
    public static final String STUDENT_SCOPE_PART = "1";

    /** 用户类型 教师 */
    public static final String USER_TYPE_TEACHER = "1";
    /** 用户类型 学生 */
    public static final String USER_TYPE_STUDENT = "2";
    /** 用户类型 单位 */
    public static final String USER_TYPE_COMPANY = "3";
    /** 用户类型 产教融合单位 */
    public static final String USER_TYPE_COOPERATIVE = "4";
    /** 用户类型 院领导 */
    public static final String USER_TYPE_COLLEGE = "5";

    /** 管理学历类型 全部 */
    public static final String DEGREE_SCOPE_ALL = "0";
    /** 管理学历类型 本科 */
    public static final String DEGREE_SCOPE_BK = "1";
    /** 管理学历类型 研究生 */
    public static final String DEGREE_SCOPE_YJS = "2";

    /** 用户状态 0正常 */
    public static final Integer STATE = 0;
    /** 用户状态 1冻结 */
    public static final Integer STATE_FREEZE = 1;

    /** 是否接收待审核通知 否 */
    public static final Integer NOTICE_FLAG_FALSE = 0;
    /** 是否接收待审核通知 是 */
    public static final Integer NOTICE_FLAG_TRUE = 1;
    /** 管理专业类型 全部 */
    public static final String Major_CODE_ALL = "0";
}
