package com.egao.common.module.student.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.module.student.entity.StudentSignEdit;
import org.apache.ibatis.annotations.Param;

public interface StudentSignEditMapper extends BaseMapper<StudentSignEdit> {

    StudentSignEdit getForm(@Param("studentSignId") Integer studentSignId);
}
