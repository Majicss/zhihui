package com.egao.common.publicly.entity;

import com.egao.common.module.company.entity.Attachment;
import com.egao.common.module.company.entity.Position;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 推送信息详情VO
 * @author pyx
 */
@Data
public class MatchingVO {

    @ApiModelProperty("主键")
    private Integer id;

    @ApiModelProperty("推送信息id")
    private Integer MatchingId;

    @ApiModelProperty("发布对象 1单位 2学校")
    private String addType;

    @ApiModelProperty("单位编号")
    private Integer companyId;

    @ApiModelProperty("单位名称 学校发布信息时使用")
    private String companyName;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("招聘类型 1在线招聘 2实习信息")
    private String type;

    @ApiModelProperty("职位类别 全职,兼职,实习")
    private String jobCategory;

    @ApiModelProperty("招聘信息有效期")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date validTime;

    @ApiModelProperty("职位名称")
    private String jobName;

    @ApiModelProperty("招聘人数")
    private String number;

    @ApiModelProperty("工作地区")
    private String area;

    @ApiModelProperty("地址")
    private String holdAddress;

    @ApiModelProperty("直播地址")
    private String holdUrl;

    @ApiModelProperty("举办时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date holdTime;

    @ApiModelProperty("相关专业")
    private String majors;

    @ApiModelProperty("学历限制  本科,硕士,博士")
    private String education;

    @ApiModelProperty("接收简历邮箱")
    private String email;

    @ApiModelProperty("招聘电话")
    private String recruitMobile;

    @ApiModelProperty("招聘网址")
    private String recruitWebsite;

    @ApiModelProperty("招聘联系人")
    private String recruitContact;

    @ApiModelProperty("薪资类型  0自定义 1面议")
    private String salaryType;

    @ApiModelProperty("最低薪资")
    private Integer salaryMin;

    @ApiModelProperty("最高薪资")
    private Integer salaryMax;

    @ApiModelProperty("薪资")
    private String Salary;

    @ApiModelProperty("招聘岗位及要求、简历投递方式等")
    private String content;

    @ApiModelProperty("招聘信息状态 0待审核 1审核通过 2审核不通过")
    private String state;

    @ApiModelProperty("审核说明")
    private String stateContent;

    @ApiModelProperty("点击量")
    private Integer hits;

    @ApiModelProperty("职位编号")
    private String positionIds;

    @ApiModelProperty("职位名称")
    private String positionNames;

    @ApiModelProperty("企业是否删除 0: 否 1：是")
    private Integer invalid;

    @ApiModelProperty("推送内容")
    private String pushList;

    @ApiModelProperty("是否推送  0.不推  1.推送")
    private String pushFlag;

    @ApiModelProperty("是否发送邮件 0 发送 1 不发送")
    private String emailFlag;

    @ApiModelProperty("添加时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date createTime;

    @ApiModelProperty("职位")
    private List<Position> listPosition;

    @ApiModelProperty("附件集合")
    private List<Attachment> attachmentList;
}
