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
@TableName("counsel_info")
@ApiModel(value="CounselInfo对象", description="")
public class CounselInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "咨询类型")
    @TableField("counsel_type")
    private String counselType;

    @ApiModelProperty(value = "咨询师姓名")
    @TableField("teacher_name")
    private String teacherName;

    @ApiModelProperty(value = "学院编码")
    @TableField("college_code")
    private String collegeCode;

    @ApiModelProperty(value = "可预约总数")
    @TableField("count")
    private Integer count;

    @ApiModelProperty(value = "剩余可预约数")
    @TableField("surplus_count")
    private Integer surplusCount;

    @ApiModelProperty(value = "咨询日期")
    @TableField("counsel_date")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date counselDate;

    @ApiModelProperty(value = "咨询时间")
    @TableField("counsel_time")
    private String counselTime;

    @ApiModelProperty(value = "咨询地点")
    @TableField("counsel_place")
    private String counselPlace;

    @ApiModelProperty(value = "状态 0-未取消 1-取消")
    @TableField("status")
    private Integer status;

    @ApiModelProperty(value = "创建时间")
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @ApiModelProperty(value = "创建人")
    @TableField("create_by")
    private Integer createBy;

    @ApiModelProperty(value = "修改时间")
    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

    @ApiModelProperty(value = "修改人")
    @TableField("update_by")
    private Integer updateBy;

    @ApiModelProperty(value = "逻辑删除 0-否 1-是")
    @TableField("deleted")
    @TableLogic
    private Integer deleted;

    @ApiModelProperty(value = "咨询日转为星期")
    @TableField(exist = false)
    private String counselWeek;


}
