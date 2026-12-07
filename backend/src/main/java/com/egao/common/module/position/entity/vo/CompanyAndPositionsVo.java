package com.egao.common.module.position.entity.vo;

import com.egao.common.module.position.entity.UrgentMajorsItem;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Data
public class CompanyAndPositionsVo {

    private Integer id;

    private Integer userId;

    private String code;

    private Integer createUser;

    private Integer updateUser;

    private String personName;

    private String personPosition;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date visitTime;

    private Integer visitWay;

    private String companyName;

    private String syszd;

    private String companyPersonName;

    private String companyPersonPosition;

    private String companyPersonPhone;

    private String nature;

    private String industry;

    private String scale;

    private String relevantMajors;

    private Integer isEmployedStudents;

    private String beforeEmploymentSituation;

    private String afterEmploymentSituation;

    private String beforeInternshipSituation;

    private String afterInternshipSituation;

    private Integer futureTalentDemandTrend;

    private String cooperationContent;

    private String newsLink;

    private List<UrgentMajorVO> items;

    private List<Integer> deleteItems;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    //创建时间
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    //修改时间
    private Date updateTime;

    /**
     * vo字段
     */

    private String collegeName;

    private String userCode;

    private String createUserCode;

    private String updateUserCode;

    private String userName;

    private String createUserName;

    private String updateUserName;

    private String visitWays;

    private String futureDemand;

    private String isEmployed;
}
