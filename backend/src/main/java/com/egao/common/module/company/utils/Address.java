package com.egao.common.module.company.utils;

import lombok.Data;

import java.util.List;

/**
 * @author warmwind
 * @createTime 2024-05-07 下午2:58
 */
@Data
public class Address {

    private String name;

    private String value;

    private String id;

    private List<Address> children;


}
