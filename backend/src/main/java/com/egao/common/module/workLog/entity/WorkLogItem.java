package com.egao.common.module.workLog.entity;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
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
 * @author shu
 * @since 2025-03-09
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("work_log_item")
@ApiModel(value="WorkLogItem对象", description="")
public class WorkLogItem implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @TableField("log_id")
    private Integer logId;

    @TableField("user_id")
    private Integer userId;

    @ApiModelProperty(value = "任务类型 0代表常规工作 1代表创新工作 2代表攻坚工作 3代表额外工作 4代表计划工作 5代表需配合工作")
    @TableField("type")
    private String type;

    @TableField("content")
    private String content;

    @TableField("user_department")
    private Integer userDepartment;

    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    @TableField("annual_plan_id")
    private Integer annualPlanId;

    @TableField("remark")
    private String remark;

    @ApiModelProperty(value = "是否删除,0否,1是")
    @TableField("deleted")
    private Integer deleted;


}
