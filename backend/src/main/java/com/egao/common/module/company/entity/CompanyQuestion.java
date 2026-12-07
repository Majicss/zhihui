package com.egao.common.module.company.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author warmwind
 * @since 2024-09-02 下午2:19
 */
@Data
@ApiModel(description = "企业问题实体类")
@TableName("company_question")
public class CompanyQuestion implements Serializable {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键编号")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty("企业 id")
    private Integer companyId;

    @ApiModelProperty("企业名")
    private String companyName;

    @ApiModelProperty("应届本科毕业生月薪（税前）")
    private String yjbkbysSalary;

    @ApiModelProperty("应届硕士毕业生月薪（税前）")
    private String yjssbysSalary;

    @ApiModelProperty("应届博士毕业生月薪（税前）")
    private String yjbsbysSalary;

    @ApiModelProperty("本科学历需求")
    private String bkDegreesRequire;

    @ApiModelProperty("硕士学历要求")
    private String ssDegreesRequire;

    @ApiModelProperty("博士学历要求")
    private String bsDegreesRequire;

    @ApiModelProperty("专业需求")
    private String majorRequire;

    @ApiModelProperty("专业知识和技能掌握")
    private String zyzsAbility;

    @ApiModelProperty("沟通表达和写作能力")
    private String gtbdAbility;

    @ApiModelProperty("团队协作能力")
    private String tdxzAbility;

    @ApiModelProperty("创新能力")
    private String cxnlAbility;

    @ApiModelProperty("抗压能力")
    private String kynlAbility;

    @ApiModelProperty("实习经历")
    private String sxjlAbility;

    @ApiModelProperty("应届毕业生初次入职时容易出现的问题")
    private String empolyIssue;

    @ApiModelProperty("贵单位认为我校在人才培养工作改进的方向有")
    private String talentDirection;

    @ApiModelProperty("贵单位认为我校可以通过哪些方式帮助学生提高工作能力")
    private String promoteWorkAbility;

    @ApiModelProperty("贵单位是否有意向与我校共同构建新的学生培养模式")
    private String isBuilder;

    @ApiModelProperty("贵单位希望采用以下哪种模式")
    private String builderMode;

    @ApiModelProperty("贵单位对我校人才培养和就业指导方面有哪些意见建议")
    private String opinion;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("更新时间")
    private Date updateTime;

    @ApiModelProperty("删除标记")
    @TableLogic
    private Integer deleted;
}
