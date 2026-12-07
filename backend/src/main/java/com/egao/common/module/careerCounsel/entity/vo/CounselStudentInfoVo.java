package com.egao.common.module.careerCounsel.entity.vo;

import com.baomidou.mybatisplus.annotation.*;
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
 * @since 2025-04-17
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("counsel_student_info")
@ApiModel(value="CounselStudentInfo对象", description="")
public class CounselStudentInfoVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     *model
     */
    private Integer id;

    private Integer userId;

    // 学号
    private String xh;

    // 姓名
    private String xm;

    // 年级
    private String grade;

    // 学院编号
    private String collegeCode;

    // 专业编号
    private String majorCode;


    /**
     * vo字段
     */
    // 性别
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
