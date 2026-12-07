package com.egao.common.module.careerCounsel.entity.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class ReserveParam {
    // 咨询信息id
    private Integer counselInfoId;

    // 咨询内容
    private String counselContent;

    // 附件url
    private String attachmentUrl;
}
