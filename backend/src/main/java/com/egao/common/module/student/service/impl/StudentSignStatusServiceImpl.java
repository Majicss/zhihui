package com.egao.common.module.student.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.module.student.entity.StudentSignStatus;
import com.egao.common.module.student.mapper.StudentSignStatusMapper;
import com.egao.common.module.student.service.StudentSignStatusService;
import org.springframework.stereotype.Service;

/**
 * 学生就业状态趋势接口实现类
 * @author pyx
 * @Date 2021/6/4
 */
@Service
public class StudentSignStatusServiceImpl extends ServiceImpl<StudentSignStatusMapper, StudentSignStatus> implements StudentSignStatusService {

}
