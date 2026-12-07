package com.egao.common.module.student.entity.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
 * (StudentResumeItem)实体类
 *
 * @author dl
 * @since 2021-05-27 18:27:17
 */
@Data
public class StudentResumeItemVO implements Serializable {
    private static final long serialVersionUID = 665882698745578707L;

    @ApiModelProperty("简历编号")
    private Integer resumeId;

    @ApiModelProperty("类型：1：校外实践 2：校内实践  3：教育背景 4：校内荣誉 5 校内职务 6 技能语音 7证书")
    private String type;

    @ApiModelProperty("时间/技能/语言")
    private String a1;

    @ApiModelProperty("公司/学校/奖项/职务/掌握程度/证书")
    private String a2;

    @ApiModelProperty("职能/学历/级别/成绩")
    private String a3;

    @ApiModelProperty("专业")
    private String a4;

    @ApiModelProperty("GPA")
    private String a5;

    @ApiModelProperty("是否显示GPA")
    private String a6;

    @ApiModelProperty("专业排名")
    private String a7;

    @ApiModelProperty("是否显示专业排名")
    private String a8;

    @ApiModelProperty("描述")
    private String content;

}
