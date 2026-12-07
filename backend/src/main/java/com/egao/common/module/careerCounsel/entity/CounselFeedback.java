package com.egao.common.module.careerCounsel.entity;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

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
@TableName("counsel_feedback")
@ApiModel(value="CounselFeedback对象", description="")
public class CounselFeedback implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "咨询记录id")
    @TableField("counsel_record_id")
    private Integer counselRecordId;

    @ApiModelProperty(value = "预约安排评价（1-非常满意 2-满意 3-一般 4-不满意）")
    @TableField("arrange")
    private Integer arrange;

    @ApiModelProperty(value = "咨询态度评价（1-非常满意 2-满意 3-一般 4-不满意）")
    @TableField("attitude")
    private Integer attitude;

    @ApiModelProperty(value = "咨询时间评价（1-非常满意 2-满意 3-一般 4-不满意）")
    @TableField("time")
    private Integer time;

    @ApiModelProperty(value = "咨询水平评价（1-非常满意 2-满意 3-一般 4-不满意）")
    @TableField("level")
    private Integer level;

    @ApiModelProperty(value = "帮助程度评价（1-非常有帮助 2-比较有帮助 3-一般 4-没有帮助）")
    @TableField("help_degree")
    private Integer helpDegree;

    @ApiModelProperty(value = "是否推荐评价（1-非常愿意 2-愿意 3-一般 4-不愿意）")
    @TableField("recommend")
    private Integer recommend;

    @ApiModelProperty(value = "不满意的原因")
    @TableField("dissatisfaction")
    private String dissatisfaction;

    @ApiModelProperty(value = "建议")
    @TableField("advice")
    private String advice;

    @ApiModelProperty(value = "创建时间")
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @ApiModelProperty(value = "更新时间")
    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    @ApiModelProperty(value = "逻辑删除 0-否 1-是")
    @TableField("deleted")
    @TableLogic
    private Integer deleted;


}
