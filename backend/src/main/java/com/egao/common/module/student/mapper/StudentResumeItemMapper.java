package com.egao.common.module.student.mapper;

import com.egao.common.module.student.entity.StudentResumeItem;
import org.apache.ibatis.annotations.Param;

import java.util.List;

import org.springframework.stereotype.Repository;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;

/**
 * (StudentResumeItem)表数据库访问层
 *
 * @author dl
 * @since 2021-05-29 09:20:01
 */
@Repository
public interface StudentResumeItemMapper extends BaseMapper<StudentResumeItem> {


    /**
     * 查询
     *
     * @param page 分页
     * @return 列表
     * @author
     */
    List<StudentResumeItem> listPage(@Param("page") PageParam<StudentResumeItem> page);

    /**
     * 根据学生查询
     * @param students 学生ID集合
     * @return
     */
    List<StudentResumeItem> listInStudent(@Param("students") List<Integer> students);
}

