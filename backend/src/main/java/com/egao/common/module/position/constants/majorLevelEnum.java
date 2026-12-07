package com.egao.common.module.position.constants;

public enum majorLevelEnum {
    SENIORVOCATIONAL(1, "高职专业"),
    UNDERGRADUATE(2, "本科专业"),
    GRADUATE(3,"研究生专业");

    private Integer num;
    private String description;


    majorLevelEnum(Integer num, String description) {
        this.num = num;
        this.description = description;
    }

    public static String fromNum(Integer num){
        for (majorLevelEnum model: values()){
            if (model.num == num){
                return model.description;
            }
        }
        return null;
    }
}
