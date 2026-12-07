package com.egao.common.module.recommendation.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class RecommendationListVo {

    private Integer id;

    //学号
    private String xh;
    //姓名
    private String xm;

    private String collegeCode;

    private String collegeName;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    private Integer status;

    private Integer genFlag;

    private String rptUrl;
}
