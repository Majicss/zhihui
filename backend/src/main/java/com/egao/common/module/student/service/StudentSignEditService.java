package com.egao.common.module.student.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.module.student.entity.StudentSignEdit;

public interface StudentSignEditService extends IService<StudentSignEdit> {

    /**
     * 根据毕业去向ID查询修改的毕业去向
     * @param studentSignId
     * @return
     */
    StudentSignEdit getForm(Integer studentSignId);
}
