package com.egao.common.module.position.constants;


public enum futureDemandEnum {

    DECREASELARGELY(1, "大幅减少"),
    DECREASEMODERATELY(2, "适度减少"),
    REMAINUNCHANGED(3, "保持现状"),
    INCREASEMODERATELY(4, "适度增加"),
    INCREASELARGELY(5, "大幅增加");

    private Integer num;
    private String description;

    futureDemandEnum(Integer num, String demand) {
        this.num = num;
        this.description= demand;
    }

    public static String fromNum(Integer num){
        for (futureDemandEnum model: values()){
            if (model.num == num){
                return model.description;
            }
        }
        return null;
    }
}
