package com.egao.common.module.recommendation.entity.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class GraduateEmploymentCertificationVo {
    private static final long serialVersionUID = 1L;

    private Integer id;

    private Integer userId;

    private String xh;

    private String xm;

    private String degree;

    private String collegeCode;

    private String companyName;

    private String companyAddress;

    private String companyContactPhone;

    private String companyContactPerson;

    private String companyCode;

    private String companyEmail;

    private String companyNature;

    private String companyIndustry;

    private String signGzzwlb;

    private BigDecimal salary;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date startDate;

    private Integer postGraduationEmploymentTerm;

    private Integer status;

    private Integer reviewUser;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;

    private String reviewComment;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date schoolRecommendationTime;

    private Integer genFlag;

    private String rptUrl;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /**
     * vo
     */

    private String xb;

    private String collegeName;

    private String majorName;

    private String xl;

    private String companyNatureLabel;

    private String companyIndustryLabel;

    private String signGzzwlbLabel;

    @JsonFormat(pattern = "yyyyMM")
    private Date csrq;

    private String zzmm;

    private String mz;

    private String syszd;

    private String mobile;

    private String email;

}
