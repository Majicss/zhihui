package com.egao.common.module.statistics.utils;

import java.util.HashMap;

/**
 * 创建时间范围处理类
 *
 * @author pyx
 * @date 2021/5/12
 */
public class CreateTimeHorizonUtils {

    /**
     * 将时间段分为开始和结束时间
     * @param CreateTimeHorizon 时间段
     * @return
     */
    public static HashMap<String,String> putTime(String CreateTimeHorizon){
        String [] arr = CreateTimeHorizon.split("~");
        HashMap<String, String> map = new HashMap<>();
        if (arr.length > 0) {
            map.put("createTimeStart", arr[0] + " 00:00:00");
        }
        if (arr.length > 1) {
            map.put("createTimeEnd", arr[1] + " 23:59:59");
        }
        return map;
    }
}
