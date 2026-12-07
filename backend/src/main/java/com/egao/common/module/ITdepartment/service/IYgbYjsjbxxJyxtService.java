package com.egao.common.module.ITdepartment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.ITdepartment.entity.YgbYjsjbxxJyxt;
import com.egao.common.module.system.entity.User;

import java.util.List;

/**
 * 研究生基本信息表 Service 接口
 */
public interface IYgbYjsjbxxJyxtService extends IService<YgbYjsjbxxJyxt> {

    /**
     * 根据学号查询研究生信息
     * @param xh 学号
     * @return 研究生信息
     */
    YgbYjsjbxxJyxt getByXh(String xh);



    String syncData(Integer yearId, User user);
}