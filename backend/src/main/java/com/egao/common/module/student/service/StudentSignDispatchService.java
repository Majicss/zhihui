package com.egao.common.module.student.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.module.student.entity.StudentSign;
import com.egao.common.module.student.entity.StudentSignDispatch;

/**
 * 学生毕业去向派遣信息接口
 * @author lym
 */
public interface StudentSignDispatchService extends IService<StudentSignDispatch> {

    /**
     * 登记学生毕业去向时录入
     * @param studentSign studentSign
     */
    void saveByStudentSign(StudentSign studentSign);

    /**
     * 由于申请改派不通过
     * 恢复申请之前的派遣数据
     * @param studentSign studentSign
     */
    StudentSign rollBack(StudentSign studentSign);

}
