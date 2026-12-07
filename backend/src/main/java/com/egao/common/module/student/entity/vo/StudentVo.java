package com.egao.common.module.student.entity.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class StudentVo {
    private static final long serialVersionUID = 1L;

    private Integer id;

    private Integer userId;

    private Integer yearId;

    private String signCategory;

    private String xh;

    private String mobile;

    private String email;

    private String collegeCode;

    private String majorCode;

    private String bjhm;

    private String xm;

    private String xb;

    private String pushState;

    private String xl;

    private String degree;

    private Integer xz;

    private String xw;

    private String xwlb;

    private String grade;

    private String pyfs;

    private String directionalState;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date csrq;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date rxsj;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date bysj;

    private String sysf;

    private String syszd;

    private String sfzhm;

    private String ksh;

    private String zzmm;

    private String mz;

    private String knslb;

    private String jzbfdxbz;

    private String hksfzrxx;

    private String xjzt;

    private String xxfs;

    private String cxsydm;

    private String questionnaireState;

    private String studentState;

    private String collegeState;

    private String collegeContent;

    private String schoolState;

    private String schoolContent;

    private String delayState;

    private String jyztState;

    private String jyzt;

    private String inten;

    private String intenName;

    private String intenAddress;

    private String salary;

    private String intenSalary;

    private String intenNature;

    private String intenIndustry;

    private String intenScale;

    private Integer collegeUserId;

    private String resumeType;

    private String resumeUrl;

    private String resumeName;

    private Integer termination;

    private String signStatus;

    private String signStatusLabel;

    private String signStatusContent;

    private String signStatusProvince;

    private String signStatusProvinceTwo;

    private String signStatusIndustry;

    private String signStatusIndustryTwo;

    private String signStatusContinent;

    private String signStatusCountry;

    private String signStatusSchool;

    private Integer signStatusContinentCode;

    private Integer signStatusCountryCode;

    private Integer signStatusSchoolCode;

    private String signStatusMsg;

    private String freeTermination;

    private String tks;

    private Date createTime;

    private Date updateTime;

    private String oldId;

    private String signEntry;

    private String collegeName;

    private String majorName;
}
