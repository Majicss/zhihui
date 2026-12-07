package com.egao.common.module.company.utils;

import lombok.Data;

import java.util.List;

/**
 * @author warmwind
 * @createTime 2024-05-08 上午11:19
 */
@Data
public class Job {

    private String code;

    private String value;

    private String evalue;

    private List<Job> items;

}
