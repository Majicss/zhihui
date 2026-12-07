package com.egao.common.module.ITdepartment.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.ITdepartment.entity.JwxtXsjbxxJyxt;
import com.egao.common.module.system.entity.User;

/**
 * 学生基本信息表 Service 接口
 */
public interface IJwxtXsjbxxJyxtService extends IService<JwxtXsjbxxJyxt> {

    // 可以在这里添加自定义的业务方法
    JwxtXsjbxxJyxt getByXh(String xh);


    String syncData(Integer yearId, User user);
}