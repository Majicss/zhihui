package com.egao.common.module.company.entity.vo;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

/**
 * 单位列表VO
 * @author dl
 */
@Data
public class CompanyListVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("编号")
    private Integer id;

    @ApiModelProperty("单位名称")
    private String name;

    @ApiModelProperty("社会统一信用代码 9或18位")
    private String organizationCode;

    @ApiModelProperty("单位性质")
    private String nature;

    @ApiModelProperty("单位行业")
    private String industry;

    @ApiModelProperty("单位区县级地区")
    private String syszd;

    @ApiModelProperty("所在省份")
    private String province;

    @ApiModelProperty("所在城市")
    private String city;

    @ApiModelProperty("联系人")
    private String contactName;

    @ApiModelProperty("联系电话")
    private String contactMobile;

    @ApiModelProperty("接收简历邮箱")
    private String contactEmail;

    @ApiModelProperty("单篇状态 0 是 1 否")
    private String recruitFlag;

    @ApiModelProperty("单位审核状态 0待审核 1通过 2不通过 3锁定")
    private String state;

    @ApiModelProperty("添加时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date createTime;

    @ApiModelProperty("逻辑删除 0正常 1删除")
    private Integer deleted;

    @ApiModelProperty("用户ID")
    private Integer userId;

    @ApiModelProperty("用户名")
    private String userName;

    @ApiModelProperty("用户状态 0正常 1冻结")
    private Integer userState;

    @ApiModelProperty("单位规模")
    private String scale;
}
