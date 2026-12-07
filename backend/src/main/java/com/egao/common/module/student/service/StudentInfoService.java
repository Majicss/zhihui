package com.egao.common.module.student.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.module.student.entity.StudentInfo;

/**
 * 学生附加信息服务接口
 * @author lym
 */
public interface StudentInfoService extends IService<StudentInfo> {

    /**
     * 查询学生附件信息 根据学生ID
     * @param studentId 学生ID
     * @return 学生附件信息 StudentInfo
     */
    StudentInfo getByStudentId(Integer studentId);

}
