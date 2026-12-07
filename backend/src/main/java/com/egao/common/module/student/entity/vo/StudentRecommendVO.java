package com.egao.common.module.student.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 学生推荐VO
 * @author dl
 */
@Data
public class StudentRecommendVO  implements Serializable {


    @ApiModelProperty("编号")
    private String id;

    @ApiModelProperty("举办时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date businessDate;

    @ApiModelProperty("举办时间")
    private Long businessDateLong;

    @ApiModelProperty("业务编号")
    private Integer businessId;


    @ApiModelProperty("单位编号")
    private Integer companyId;

    @ApiModelProperty("单位名称")
    private String companyName;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("类型名称")
    private String typeName;

    @ApiModelProperty("招聘类型 1在线招聘 2实习信息")
    private String recruitType;

    @ApiModelProperty("类型")
    private String type;
}
