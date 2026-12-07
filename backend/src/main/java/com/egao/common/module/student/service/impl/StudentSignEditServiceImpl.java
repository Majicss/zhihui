package com.egao.common.module.student.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.module.student.entity.StudentSignEdit;
import com.egao.common.module.student.mapper.StudentSignEditMapper;
import com.egao.common.module.student.service.StudentSignEditService;
import org.springframework.stereotype.Service;

@Service
public class StudentSignEditServiceImpl extends ServiceImpl<StudentSignEditMapper, StudentSignEdit> implements StudentSignEditService {

    @Override
    public StudentSignEdit getForm(Integer studentSignId) {
        return baseMapper.getForm(studentSignId);
    }
}
