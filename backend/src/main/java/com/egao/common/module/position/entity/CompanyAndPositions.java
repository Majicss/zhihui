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
 * @since 2025-07-02
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("company_and_positions")
@ApiModel(value="CompanyAndPositions对象", description="")
public class CompanyAndPositions implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "用户id")
    @TableField("user_id")
    private Integer userId;

    @ApiModelProperty(value = "学院代码")
    @TableField("code")
    private String code;

    @ApiModelProperty(value = "创建者id")
    @TableField("create_user")
    private Integer createUser;

    @ApiModelProperty(value = "修改者id")
    @TableField("update_user")
    private Integer updateUser;

    @ApiModelProperty(value = "走访领导姓名")
    @TableField("person_name")
    private String personName;

    @ApiModelProperty(value = "走访领导职务")
    @TableField("person_position")
    private String personPosition;

    @ApiModelProperty(value = "走访日期")
    @TableField("visit_time")
    private Date visitTime;

    @ApiModelProperty(value = "走访方式 1-实地走访，2-视频会议，3-其他方式走访")
    @TableField("visit_way")
    private Integer visitWay;

    @ApiModelProperty(value = "单位名称")
    @TableField("company_name")
    private String companyName;

    @ApiModelProperty(value = "单位所在地级别")
    @TableField("syszd")
    private String syszd;

    @ApiModelProperty(value = "单位联系人姓名")
    @TableField("company_person_name")
    private String companyPersonName;

    @ApiModelProperty(value = "单位联系人职务")
    @TableField("company_person_position")
    private String companyPersonPosition;

    @ApiModelProperty(value = "单位联系人电话")
    @TableField("company_person_phone")
    private String companyPersonPhone;

    @ApiModelProperty(value = "单位登记注册类型")
    @TableField("nature")
    private String nature;

    @ApiModelProperty(value = "单位所属行业")
    @TableField("industry")
    private String industry;

    @ApiModelProperty(value = "单位人员规模")
    @TableField("scale")
    private String scale;

    @ApiModelProperty(value = "本校与用人单位相关的学科专业")
    @TableField("relevant_majors")
    private String relevantMajors;

    @ApiModelProperty(value = "被访单位是否招聘过本校毕业生")
    @TableField("is_employed_students")
    private Integer isEmployedStudents;

    @ApiModelProperty(value = "走访前，被访单位来本校开展校园招聘情况（含线上）")
    @TableField("before_employment_situation")
    private String beforeEmploymentSituation;

    @ApiModelProperty(value = "走访后，被访单位来本校开展校园招聘情况（含线上）")
    @TableField("after_employment_situation")
    private String afterEmploymentSituation;

    @ApiModelProperty(value = "走访前，被访单位与本校签订实习实践基地情况")
    @TableField("before_internship_situation")
    private String beforeInternshipSituation;

    @ApiModelProperty(value = "走访后，被访单位与本校签订实习实践基地情况")
    @TableField("after_internship_situation")
    private String afterInternshipSituation;

    @ApiModelProperty(value = "被访单位未来2年校园招聘人才需求形势")
    @TableField("future_talent_demand_trend")
    private Integer futureTalentDemandTrend;

    @ApiModelProperty(value = "达成合作内容")
    @TableField("cooperation_content")
    private String cooperationContent;

    @ApiModelProperty(value = "专项行动新闻链接")
    @TableField("news_link")
    private String newsLink;

    @TableField("create_time")
    private Date createTime;

    @TableField("update_time")
    private Date updateTime;

    @TableField("deleted")
    @TableLogic
    private Integer deleted;


}
