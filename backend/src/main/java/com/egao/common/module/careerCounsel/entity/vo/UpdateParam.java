package com.egao.common.module.careerCounsel.entity.vo;

import lombok.Data;

@Data
public class UpdateParam {
    // 咨询信息id
    private Integer counselRecordId;

    // 咨询内容
    private String counselContent;

    // 附件url
    private String attachmentUrl;
}
