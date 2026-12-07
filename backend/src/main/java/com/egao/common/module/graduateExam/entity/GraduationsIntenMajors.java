package com.egao.common.module.graduateExam.entity;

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
 * @since 2025-11-16
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("graduations_inten_majors")
@ApiModel(value="GraduationsIntenMajors对象", description="")
public class GraduationsIntenMajors implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "专业代码")
    @TableField("major_code")
    private String majorCode;

    @ApiModelProperty(value = "专业名称")
    @TableField("major_name")
    private String majorName;

    @ApiModelProperty(value = "专业大类名称")
    @TableField("major_category_name")
    private String majorCategoryName;

    @ApiModelProperty(value = "学科名称")
    @TableField("subject_name")
    private String subjectName;

    @ApiModelProperty(value = "导入年份")
    @TableField("year_id")
    private Integer yearId;

    @TableField("create_time")
    private Date createTime;

    @TableField("update_time")
    private Date updateTime;

    @TableField("deleted")
    @TableLogic
    private Integer deleted;


}
