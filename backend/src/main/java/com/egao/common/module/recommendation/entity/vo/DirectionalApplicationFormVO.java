package com.egao.common.module.recommendation.entity.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class DirectionalApplicationFormVO {
    private static final long serialVersionUID = 1L;

    private Integer id;

    private Integer userId;

    private String xh;

    private String xm;

    private String collegeCode;

    private String majorCode;

    private String directionalWorkplace;

    private String proposedSigningWorkplace;

    private Integer status;

    private Integer reviewUser;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date reviewTime;

    private String reviewComment;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    private Integer genFlag;

    private String rptUrl;

    private String degree;

    /**
     * vo
     */

    private String collegeName;

    private String majorName;

    @JsonFormat(pattern = "yyyyMM")
    private Date csrq;

    private String zzmm;

    private String mz;

    private String syszd;

    private String xl;

    private String xb;

    private String mobile;

    private String email;

}
