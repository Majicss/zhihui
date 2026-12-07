package com.egao.common.module.recommendation.entity.vo;

import com.baomidou.mybatisplus.annotation.*;
import com.egao.common.module.student.entity.StudentInfo;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 
 * </p>
 *
 * @author ly
 * @since 2025-03-28
 */
@Data
public class RecommendationUndergraduateEmploymentVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * model字段
     */
    private Integer id;

    private Integer userId;

    private String collegeCode;

    //学号
    private String xh;

    //姓名
    private String xm;

    //照片
    private String photo;

    //学位
    private String degree;

    //爱好特长
    private String hobbySpecialty;

    //个人技能
    private String skills;

    //社会实践经历及任职情况
    private String socialPracticeAndPosition;

    //获奖及发表作品情况
    private String awardsAndPublications;

    //个人自荐和求职意愿
    private String selfRecommendationAndJobIntention;

    //学院审核状态   0-未提交 1-未审核  2-审核通过  3-审核不通过")
    private Integer status;

    //学院审核人
    private Integer reviewUser;

    //学院审核意见
    private String reviewComment;

    //学院审核时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;

    //学院联系电话
    private String collegePhone;

    //学校盖章时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date schoolRecommendationTime;

    private Integer genFlag;

    private String rptUrl;

    //创建时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    //修改时间
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    /**
     * vo字段
     */
    private String xb;

    private String xl;

    private Integer yearId;

    private String xw;

    @JsonFormat(pattern = "yyyyMM")
    private Date csrq;

    private String zzmm;

    private String mz;

    private String syszd;

    private String fxzy;

    private String fxxw;

    private String collegeName;

    private String majorName;

    //联系电话
    private String mobile;

    //电子信箱
    private String email;

}
