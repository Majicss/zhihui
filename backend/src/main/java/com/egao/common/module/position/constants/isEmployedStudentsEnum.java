package com.egao.common.module.position.constants;

public enum isEmployedStudentsEnum {

    YES(1, "是"),
    NO(2, "否");

    private Integer num;
    private String description;


    isEmployedStudentsEnum(Integer num, String description) {
        this.num = num;
        this.description = description;
    }

    public static String fromNum(Integer num){
        for (isEmployedStudentsEnum model: values()){
            if (model.num == num){
                return model.description;
            }
        }
        return null;
    }
}
