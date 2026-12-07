package com.egao.common.module.company.utils.entity;

import lombok.Data;

import java.util.List;

/**
 * 地址JSON对象
 * @author lym
 * @date 2024/8/23 16:11
 */
@Data
public class PositionAddress {

    private String name;

    private List<PositionAddress> children;
}
