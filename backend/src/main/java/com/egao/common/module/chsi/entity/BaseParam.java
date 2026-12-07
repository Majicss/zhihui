package com.egao.common.module.chsi.entity;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * @Description:
 * @Author: Athrun
 * @Date: 2025/04/27
 * @Version 1.0
 */
@Data
@ApiModel(description = "基础参数")
public class BaseParam implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("随机因子")
    private String randNum;

//    public String getRandNum() {
//        return randNum;
//    }
//
//    public void setRandNum(String randNum) {
//        this.randNum = randNum;
//    }
}
