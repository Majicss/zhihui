package com.egao.common.module.outer.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class OuterPreachQueryVO {

    @ApiModelProperty("校外宣讲会")
    private Integer id;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("主办方")
    private String organizer;

    @ApiModelProperty("所办学校名称")
    private String schoolName;

    @ApiModelProperty("举办时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date holdTime;

    @ApiModelProperty("举办地点")
    private String holdAddress;

}
