package com.egao.common.module.company.entity.vo;

import com.egao.common.module.company.entity.Preach;
import com.egao.common.module.company.entity.PreachWorker;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author lym
 * @date 2022/10/8 16:32
 */
@Data
@ApiModel(description = "宣讲会参与人员保存对象")
public class PreachWorkerForm implements Serializable {

    private static final long serialVersionUID = 1L;

    private Preach preach;

    private List<PreachWorker> preachWorkerList;


}
