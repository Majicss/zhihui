package com.egao.common.module.pushInformation.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.module.company.entity.Company;
import com.egao.common.module.pushInformation.entity.PushInformationPosition;
import com.egao.common.module.pushInformation.entity.PushInformationPositionResult;

import java.util.List;

/**
 * @author lym
 * @date 2024/8/23 11:14
 */
public interface PushInformationPositionResultService extends IService<PushInformationPositionResult> {

    /**
     * 计算职位匹配度及匹配到多少人数
     * @param pushInformationPositionList 推送职位集合
     * @return List<PushInformationPositionResult>
     */
    List<PushInformationPositionResult> computeResult(List<PushInformationPosition> pushInformationPositionList);

}
