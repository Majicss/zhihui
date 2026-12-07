package com.egao.common.module.position.constants;

import java.util.HashMap;
import java.util.Map;

public enum visitWayEnum {

    OFFLINE(1, "实地走访"),
    LINE(2, "视频会议"),
    OTHER(3, "其他方式走访");

    private Integer num;
    private String description;

    visitWayEnum(Integer num, String visitWay){
        this.num = num;
        this.description = visitWay;
    }

    public Integer getNum(){
        return num;
    }

    public String getVisitWay(){
        return description;
    }

    public static String fromNum(Integer num){
        for (visitWayEnum model: values()){
            if (model.num == num){
                return model.description;
            }
        }
        return null;
    }

    @Override
    public String toString(){
        return "visitWayConstants{" +
                "num= '" + num + '\'' +
                ", visitWay= '" + description + '\'' +
                "}";
    }
}
