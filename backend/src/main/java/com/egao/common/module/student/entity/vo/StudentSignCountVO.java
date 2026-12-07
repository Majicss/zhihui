package com.egao.common.module.student.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * 学生签约统计模型
 * @author lym
 */
@Data
public class StudentSignCountVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("用户角色")
    private String userRole;

    @ApiModelProperty("年份")
    private String yearId;

    @ApiModelProperty("学历范围")
    private String degree;

    @ApiModelProperty("学院编码")
    private String collegeCode;

    @ApiModelProperty("副学院编码")
    private String secCollegeCode;

    @ApiModelProperty("确认状态")
    private String confirmState;

    //前端传的1、2、3、4、5、6、7、8……
    @ApiModelProperty("状态参数")
    private String category;

    //前端传的实际对应的签约状态
    @ApiModelProperty("签约状态")
    private String categoryCode;

    @ApiModelProperty("就业方式")
    private String signCategory;
}
