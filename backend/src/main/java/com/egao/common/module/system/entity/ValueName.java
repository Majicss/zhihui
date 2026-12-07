package com.egao.common.module.system.entity;

import lombok.Data;

/**
 * 键值对
 * @author lym
 */
@Data
public class ValueName {

    private Object value;
    private String name;

    public ValueName() {

    }

    public ValueName(Object value, String name) {
        this.value = value;
        this.name = name;
    }
}
