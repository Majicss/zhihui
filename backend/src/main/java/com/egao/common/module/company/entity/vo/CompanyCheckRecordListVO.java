package com.egao.common.module.company.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 单位审核日志列表VO
 * @author dl
 */
@Data
public class CompanyCheckRecordListVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("单位审核状态 0待审核 1通过 2不通过 3锁定")
    private String state;

    @ApiModelProperty("审核说明")
    private String stateContent;

    @ApiModelProperty("添加时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    private Date createTime;

    @ApiModelProperty("审核人")
    private String checkName;

    @ApiModelProperty("单位编号")
    private Integer companyId;

    @ApiModelProperty("业务编号")
    private Integer businessId;

    @ApiModelProperty("业务类型")
    private String type;
}
