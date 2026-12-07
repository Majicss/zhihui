package com.egao.common.module.company.entity.vo;

import com.egao.common.core.utils.DataMaskUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 单位列表VO（脱敏版）
 * 用于对外展示企业信息时进行数据脱敏
 * @author system
 */
@Data
@ApiModel(description = "单位列表VO（脱敏版）")
public class CompanyListMaskVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("编号")
    private Integer id;

    @ApiModelProperty("单位名称")
    private String name;

    @ApiModelProperty("社会统一信用代码")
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

    /**
     * 获取脱敏后的单位名称
     * 示例：阿里巴巴（中国）有限公司 → 阿里巴***）有限公司
     */
    public String getName() {
        return DataMaskUtil.maskCompanyName(this.name);
    }

    /**
     * 获取脱��后的社会统一信用代码
     * 示例：91110000MA00ABCD12 → 91110000****BD12
     */
    public String getOrganizationCode() {
        return DataMaskUtil.maskOrganizationCode(this.organizationCode);
    }

    /**
     * 获取脱敏后的联系人姓名
     * 示例：张三 → 张*
     */
    public String getContactName() {
        return DataMaskUtil.maskName(this.contactName);
    }

    /**
     * 获取脱敏后的联系电话
     * 示例：13812345678 → 138****5678
     */
    public String getContactMobile() {
        return DataMaskUtil.maskMobile(this.contactMobile);
    }

    /**
     * 获取脱敏后的邮箱
     * 示例：test@163.com → t***t@163.com
     */
    public String getContactEmail() {
        return DataMaskUtil.maskEmail(this.contactEmail);
    }
}
