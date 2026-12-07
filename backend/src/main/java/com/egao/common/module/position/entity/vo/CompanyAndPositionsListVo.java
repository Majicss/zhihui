package com.egao.common.module.position.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;

@Data
public class CompanyAndPositionsListVo {

    private Integer id;

    private String companyName;

    //走访领导姓名
    private String personName;

    //走访领导职务
    private String personPosition;

    private Date visitTime;

    private Integer visitWay;

    private String visitWays;

    private String code;

    private String collegeName;

    //所属行业
    private String industry;

    private String syszd;

    private String companyPersonName;

    private String companyPersonPhone;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
}
