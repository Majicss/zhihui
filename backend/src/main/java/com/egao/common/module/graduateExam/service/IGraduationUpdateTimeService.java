package com.egao.common.module.graduateExam.service;

import com.egao.common.core.web.JsonResult;
import com.egao.common.module.graduateExam.entity.GraduationUpdateTime;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author ld
 * @since 2025-11-11
 */
public interface IGraduationUpdateTimeService extends IService<GraduationUpdateTime> {

    JsonResult delete(Integer[] ids);

    JsonResult listAll();
}
