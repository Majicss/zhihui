package com.egao.common.module.company.constants;

/**
 * 场地常量工具类
 * @author dl
 */
public class FieldConstants {

    /**
     * 查询日期
     */
    public final static String QUERY_DATE = "queryDate";



    /**
     * 一周有7天
     */
    public final static int totalDay = 7;
    /**
     * 时间段
     */
    public final static int TIME_SLOT = 4;
    /**
     * 周中文数组
     */
    public final static String[] weekName = {"周一", "周二", "周三", "周四", "周五", "周六", "周日"};
    /**
     * 获取第几天周名称
     */
    public static String getWeekName(int i) {
        return weekName[i];
    }

    public final static Integer TIME_TYPE = 1;
}
