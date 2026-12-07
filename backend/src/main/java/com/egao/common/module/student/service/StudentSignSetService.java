package com.egao.common.module.student.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.module.student.entity.StudentSignSet;

/**
 * 学生毕业去向设置服务接口
 * @author lym
 */
public interface StudentSignSetService extends IService<StudentSignSet> {

    /**
     * 查询最新设置
     * @return StudentSignSet
     */
    StudentSignSet get();

    /**
     * 保存最新设置
     * @return JsonResult
     */
    JsonResult saveSet(StudentSignSet studentSignSet);
}
