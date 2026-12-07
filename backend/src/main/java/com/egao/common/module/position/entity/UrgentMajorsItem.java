package com.egao.common.module.position.entity;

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
 * @author ld
 * @since 2025-07-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("urgent_majors_item")
@ApiModel(value="UrgentMajorsItem对象", description="")
public class UrgentMajorsItem implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @TableField("major_id")
    private Integer majorId;

    @TableField("user_id")
    private Integer userId;

    @ApiModelProperty(value = "学院代码")
    @TableField("code")
    private String code;

    @ApiModelProperty(value = "单位名称")
    @TableField("company_name")
    private String companyName;

    @ApiModelProperty(value = "专业类型，1-高职专业，2-本科专业，3-研究生专业")
    @TableField("major_type")
    private Integer majorType;

    @ApiModelProperty(value = "专业名称")
    @TableField("major_name")
    private String majorName;

    @TableField("create_time")
    private Date createTime;

    @TableField("update_time")
    private Date updateTime;

    @TableField("deleted")
    @TableLogic
    private Integer deleted;


}
