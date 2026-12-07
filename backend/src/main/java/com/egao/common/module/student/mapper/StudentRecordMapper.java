package com.egao.common.module.student.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.student.entity.StudentRecord;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 学生记录接口mapper
 * @author lym
 */
public interface StudentRecordMapper extends BaseMapper<StudentRecord> {

    /**
     * 查询分页
     * @param page 参数对象
     * @return List<StudentRecord>
     */
    List<StudentRecord> listPage(@Param("page") PageParam<StudentRecord> page);

}
