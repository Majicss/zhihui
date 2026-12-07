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
public class BizPkg implements Serializable {

    private static final long serialVersionUID = 1L;


    private String custNum;
    private String appName;
    private String timeStamp;
    private Integer mode;
    private String bizSerialNum;
    private String randNum;
    private String errorDesc;
    private Boolean success;
    private String qrySerialNum;
    private String optResult;

//    public String getCustNum() {
//        return custNum;
//    }
//
//    public void setCustNum(String custNum) {
//        this.custNum = custNum;
//    }
//
//    public String getAppName() {
//        return appName;
//    }
//
//    public void setAppName(String appName) {
//        this.appName = appName;
//    }
//
//    public String getTimeStamp() {
//        return timeStamp;
//    }
//
//    public void setTimeStamp(String timeStamp) {
//        this.timeStamp = timeStamp;
//    }
//
//    public Integer getMode() {
//        return mode;
//    }
//
//    public void setMode(Integer mode) {
//        this.mode = mode;
//    }
//
//    public String getBizSerialNum() {
//        return bizSerialNum;
//    }
//
//    public void setBizSerialNum(String bizSerialNum) {
//        this.bizSerialNum = bizSerialNum;
//    }
//
//    public String getRandNum() {
//        return randNum;
//    }
//
//    public void setRandNum(String randNum) {
//        this.randNum = randNum;
//    }
//
//    public String getErrorDesc() {
//        return errorDesc;
//    }
//
//    public void setErrorDesc(String errorDesc) {
//        this.errorDesc = errorDesc;
//    }
//
//    public Boolean getSuccess() {
//        return success;
//    }
//
//    public void setSuccess(Boolean success) {
//        this.success = success;
//    }
//
//    public String getQrySerialNum() {
//        return qrySerialNum;
//    }
//
//    public void setQrySerialNum(String qrySerialNum) {
//        this.qrySerialNum = qrySerialNum;
//    }
}
