package com.egao.common.module.company.entity.vo;

import com.egao.common.module.system.entity.Dict;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 单位忘记密码表单VO
 * @author dl
 */
@Data
public class CompanyForgotFormVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("社会统一信用代码 9或18位")
    @NotBlank(message = "社会统一信用代码不能为空")
    private String organizationCode;

    @ApiModelProperty("单位邮箱")
    @NotBlank(message = "单位邮箱不能为空")
    private String email;

    @ApiModelProperty("验证码")
    private String code;

    @ApiModelProperty("验证码KEY")
    private String codeKey;

}
