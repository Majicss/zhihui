package com.egao.common.module.employRecord.entity;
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
 * 学生就业台账表
 * </p>
 *
 * @author Athrun
 * @since 2025-06-19
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("employment_record")
@ApiModel(value="EmploymentRecord对象", description="学生就业台账表")
public class EmploymentRecord implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "学生ID")
    @TableField("student_id")
    private Integer studentId;

    @ApiModelProperty(value = "用户ID")
    @TableField("user_id")
    private Integer userId;

    @ApiModelProperty(value = "寝室号")
    @TableField("dorm_no")
    private String dormNo;

    @ApiModelProperty(value = "港澳台藏疆,0-一般省份,1-香港,2-澳门,3-台湾,4-西藏,5-新疆")
    @TableField("region_type")
    private Integer regionType;

    @ApiModelProperty(value = "是否就业, 0-未填写, 1-是, 2-否")
    @TableField("employ_flag")
    private Integer employFlag;

    @ApiModelProperty(value = "是否签约, 0-未填写, 1-是, 2-否")
    @TableField("sign_flag")
    private Integer signFlag;

    @ApiModelProperty(value = "就业去向（00:无 10:协议就业 12:灵活就业 70:待就业 75:自主创业 76:自由职业 80:升学(境内) 85:出国出境）")
    @TableField("employment_type")
    private String employmentType;

    @ApiModelProperty(value = "已拿offer情况")
    @TableField("offer_info")
    private String offerInfo;

    @ApiModelProperty(value = "就业目标,0-未填写,1-求职,2-考研,3-考公,4-留学,5-其他")
    @TableField("unemployment_type")
    private Integer unemploymentType;

    @ApiModelProperty(value = "未就业情况说明")
    @TableField("unemployment_note")
    private String unemploymentNote;

    @ApiModelProperty(value = "就业指导情况")
    @TableField("guidance_info")
    private String guidanceInfo;

    @ApiModelProperty(value = "9-10月去向意愿")
    @TableField("track_will")
    private String trackWill;

    @ApiModelProperty(value = "2月跟踪情况")
    @TableField("track2")
    private String track2;

    @ApiModelProperty(value = "3-4月跟踪情况")
    @TableField("track34")
    private String track34;

    @ApiModelProperty(value = "5-6月跟踪情况")
    @TableField("track56")
    private String track56;

    @ApiModelProperty(value = "7-8月跟踪情况")
    @TableField("track78")
    private String track78;

    @ApiModelProperty(value = "升学进度,0-未填写,1-已报名,2-已初试,3-已复试,4-已录取")
    @TableField("postgrad_progress")
    private Integer postgradProgress;

    @ApiModelProperty(value = "升学进度详情")
    @TableField("postgrad_info")
    private String postgradInfo;

    @ApiModelProperty(value = "岗位推荐情况")
    @TableField("job_recmd")
    private String jobRecmd;

    @ApiModelProperty(value = "添加时间")
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @ApiModelProperty(value = "编辑时间")
    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    @ApiModelProperty(value = "逻辑删除 0正常 1删除")
    @TableField("deleted")
    @TableLogic
    private Integer deleted;


}
