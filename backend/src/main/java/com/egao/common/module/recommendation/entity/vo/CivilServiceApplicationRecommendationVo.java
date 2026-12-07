package com.egao.common.module.recommendation.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serializable;
import java.util.Date;

@Data
public class CivilServiceApplicationRecommendationVo implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;

    private Integer userId;

    private String xh;

    private String xm;

    private String collegeCode;

    private String nativePlace;

    private String majorDegree;

    private String hobbiesAndSkills;

    private String positionsHeld;

    private String photoUrl;

    private String awardsAndPunishments;

    private String resume;

    private String familyMembers;

    private String reviewComment;

    private Integer reviewUser;

    private Integer status;

    private String studentAchievementUrl;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date schoolRecommendationTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    private String rptUrl;

    private Integer genFlag;
    /**
     * vo
     */
    private String sfzhm;//身份证号码

    private String collegeName;

    private String majorName;

    private String xb;//性别

    private String xl;

    private String mz;//名字

    private Date csrq;//出生日期

    private String sysf;//生源省份

    private String syszd;

    private String hyzk;//婚姻状况

    private String zzmm;//政治面貌
    //联系电话
    private String mobile;

    //电子信箱
    private String email;

    private String degree;
}
