package com.egao.common.module.careerCounsel.entity.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class CounselRecordVo {
    private static final long serialVersionUID = 1L;

    private Integer id;

    private Integer userId;

    private Integer counselInfoId;

    private String counselType;

    private String teacherName;

    private String counselContent;

    private String attachmentUrl;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date counselDate;

    private String counselTime;

    private String counselPlace;

    private Integer status;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    private Integer deleted;

    private Integer reviewUser;

    private String reviewComment;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date signTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date finishTime;

    /**
     * vo
     */

    private String xh;

    private String xm;

    // 年级
    private String grade;

    private String xb;

    // 学历
    private String xl;

    private String mobile;

    private String email;

    // 学院
    private String collegeName;

    // 专业
    private String majorName;

}