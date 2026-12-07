package com.egao.common.module.company.utils.entity;

import lombok.Data;

import java.util.List;

/**
 * 职位JSON对象
 * @author lym
 * @date 2024/8/23 15:42
 */
@Data
public class PositionJson {

    private String code;

    private String value;

    private List<PositionJson> items;
}
