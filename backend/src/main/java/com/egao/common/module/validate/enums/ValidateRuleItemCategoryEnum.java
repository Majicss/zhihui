package com.egao.common.module.validate.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.egao.common.core.exception.BusinessException;
import com.fasterxml.jackson.annotation.JsonValue;
import io.swagger.annotations.ApiModel;

import java.util.Arrays;

@ApiModel(description = "验证规则项类型枚举")
public enum ValidateRuleItemCategoryEnum {

    RESULT(0, "结果"),
    CONDITION(1, "条件");

    @EnumValue
    private final Integer value;

    @JsonValue
    private final String label;

    public Integer getValue() {
        return value;
    }

    public String getLabel() {
        return label;
    }

    ValidateRuleItemCategoryEnum(Integer value, String label) {
        this.value = value;
        this.label = label;
    }

    public static ValidateRuleItemCategoryEnum getByValue(Integer value) {
        return Arrays.stream(ValidateRuleItemCategoryEnum.values())
                .filter(item -> item.getValue().equals(value))
                .findFirst()
                .orElseThrow(() -> new BusinessException("枚举值不存在"));
    }

    public static ValidateRuleItemCategoryEnum getByLabel(String label) {
        return Arrays.stream(ValidateRuleItemCategoryEnum.values())
                .filter(item -> item.getLabel().equals(label))
                .findFirst()
                .orElseThrow(() -> new BusinessException("枚举标签不存在"));
    }
}
