package com.egao.common.module.company.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 招聘信息列表VO
 * @author dl
 */
@Data
public class PreachListVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("编号")
    private Integer id;

    @ApiModelProperty("标题")
    private String title;

    @ApiModelProperty("发布对象 1单位 2学校")
    private String addType;

    @ApiModelProperty("单位名称 学校发布信息时使用")
    private String companyName;

    @ApiModelProperty("招聘联系人")
    private String recruitContact;

    @ApiModelProperty("招聘电话")
    private String recruitMobile;

    @ApiModelProperty("举办时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date holdTime;

    @ApiModelProperty("举办时间一日期 ")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date holdTimeOneDate;

    @ApiModelProperty("举办时间一时间类型 1：上午 2：下午 3：晚上")
    private Integer holdTimeOneType;

    @ApiModelProperty("举办时间一时刻")
    private String holdTimeOneHour;

    @ApiModelProperty("举办时间二日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date holdTimeTwoDate;

    @ApiModelProperty("举办时间二时间类型 1：上午 2：下午 3：晚上")
    private Integer holdTimeTwoType;

    @ApiModelProperty("举办时间二时刻")
    private String holdTimeTwoHour;

    @ApiModelProperty("举办时间三日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date holdTimeThreeDate;

    @ApiModelProperty("举办时间三时间类型")
    private Integer holdTimeThreeType;

    @ApiModelProperty("举办时间三时刻")
    private String holdTimeThreeHour;

    @ApiModelProperty("招聘信息状态 0待审核 1审核通过 2审核不通过")
    private String state;

    @ApiModelProperty("添加时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date createTime;

    @ApiModelProperty("选择举办时间日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date choiceHoldTimeDate;

    @ApiModelProperty("选择举办时间类型")
    private Integer choiceHoldTimeType;

    @ApiModelProperty("选择举办时间时刻")
    private String choiceHoldTimeHour;

    @ApiModelProperty("举办场地")
    private String fieldName;

    @ApiModelProperty("举办时间类型（1、2、3）")
    private String applyTimeType;

    @ApiModelProperty("希望申请规模")
    private String scale;

    @ApiModelProperty("岗位名称")
    private String jobName;

    @ApiModelProperty("点击量")
    private Integer hits;

    @ApiModelProperty("是否取消 0: 否 1：是")
    private Integer invalid;

    @ApiModelProperty("职位名称")
    private String positionNames;

    @ApiModelProperty("参与人员审核状态 0审核通过 1审核不通过 2待审核 3待完善")
    private String workerState;

    @ApiModelProperty("是否有领导出席宣讲会")
    private String leaderAttend;

    @ApiModelProperty("进校车牌号")
    private String licenseNumber;

    @ApiModelProperty("接洽函")
    private String approachedImg;

    @ApiModelProperty("录入车牌状态 0已录入 1待录入 2无车不需要录入")
    private String carState;

    @ApiModelProperty("预计招聘人数")
    private Integer headCount;
}
