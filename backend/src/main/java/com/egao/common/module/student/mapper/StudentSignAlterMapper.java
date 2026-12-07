package com.egao.common.module.student.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.module.student.entity.StudentSignAlter;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author lym
 * @date 2023/7/6 9:57
 */
public interface StudentSignAlterMapper extends BaseMapper<StudentSignAlter> {

    /**
     * 根据毕业去向查询记录
     * @param studentSignId 毕业去向ID
     * @return List<StudentSignAlter>
     */
    List<StudentSignAlter> listByStudentSignId(@Param("studentSignId") Integer studentSignId);
}
