package com.egao.common.publicly.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 双选会报名信息情况VO
 * @author pyx
 */
@Data
public class PubliclyMutualApplyVO {

    @ApiModelProperty("报名限制数量")
    private Integer applyAllNum;

    @ApiModelProperty("报名数量")
    private Integer applyNum;

    @ApiModelProperty("审核通过人数")
    private Integer auditApproveNum;

    @ApiModelProperty("取消人数")
    private Integer cancelNumber;

    @ApiModelProperty("剩余能报名人数")
    private Integer mayApplyNum;

    @ApiModelProperty("公司列表")
    private List<PubliclyMutualCompanyVO> listCompany;
}
