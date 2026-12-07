package com.egao.common.module.chsi.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * @Description:
 * @Author: Athrun
 * @Date: 2025/04/27
 * @Version 1.0
 */
@Data
public class BizParam implements Serializable {

    private static final long serialVersionUID = 1L;

    private BizPkg bizPackage;
    private String sign;
    private String key;
    private String data;

//    public BizPkg getBizPackage() {
//        return bizPackage;
//    }
//
//    public void setBizPackage(BizPkg bizPackage) {
//        this.bizPackage = bizPackage;
//    }
//
//    public String getSign() {
//        return sign;
//    }
//
//    public void setSign(String sign) {
//        this.sign = sign;
//    }
//
//    public String getKey() {
//        return key;
//    }
//
//    public void setKey(String key) {
//        this.key = key;
//    }
//
//    public String getData() {
//        return data;
//    }
//
//    public void setData(String data) {
//        this.data = data;
//    }
}
