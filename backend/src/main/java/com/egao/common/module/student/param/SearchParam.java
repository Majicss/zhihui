package com.egao.common.module.student.param;

import lombok.Data;

@Data
public class SearchParam {

    private String value;
    private String name;

    public SearchParam(){}

    public SearchParam(String value, String name) {
        this.value = value;
        this.name = name;
    }
}
