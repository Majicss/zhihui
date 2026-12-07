package com.egao.common.module.student.entity.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 学生推送统计
 * @author lym
 */
@Data
public class StudentPushStatisticsVO {

    @ApiModelProperty("学院代码")
    private String collegeCode;
    @ApiModelProperty("学院名称")
    private String collegeName;

    @ApiModelProperty("精准匹配推送信息量")
    private Long countPush;
    @ApiModelProperty("精准匹配浏览量")
    private Long countHits;
    @ApiModelProperty("精准匹配投递简历量")
    private Long countResume;

    public StudentPushStatisticsVO() {

    }

    public StudentPushStatisticsVO(String collegeCode, String collegeName) {
        this.collegeCode = collegeCode;
        this.collegeName = collegeName;
        this.countPush = 0L;
        this.countHits = 0L;
        this.countResume = 0L;
    }
}
