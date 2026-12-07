package com.egao.common.module.careerCounsel.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.careerCounsel.entity.CounselStudentInfo;
import com.egao.common.core.web.PageParam;


/**
 *  服务接口
 * @author ly
 */
public interface ICounselStudentInfoService extends IService<CounselStudentInfo> {

    /**
     *
     * 展示个人基础信息
     * @return JsonResylt
     */
    JsonResult read();
}