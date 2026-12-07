package com.egao.common.module.student.mapper;

import com.egao.common.module.student.entity.StudentResume;
import org.apache.ibatis.annotations.Param;

import java.util.List;

import org.springframework.stereotype.Repository;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;

/**
 * 学生简历(StudentResume)表数据库访问层
 *
 * @author dl
 * @since 2021-04-29 17:50:02
 */
@Repository
public interface StudentResumeMapper extends BaseMapper<StudentResume> {


    /**
     * 查询学生简历
     *
     * @param page 学生简历分页
     * @return 学生简历列表
     * @author
     */
    List<StudentResume> listPage(@Param("page") PageParam<StudentResume> page);
}

