package com.egao.common.module.chsi.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * @Description:
 * @Author: Athrun
 * @Date: 2025/04/27
 * @Version 1.0
 */
@Data
public class DownloadParam extends BaseParam implements Serializable {

    private static final long serialVersionUID = 1L;

    private String startTime;
    private String endTime;

}
