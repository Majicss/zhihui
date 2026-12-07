package com.egao.common.module.guidance.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.guidance.entity.Lecture;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 就业讲座mapper接口
 * @author pyx
 */
public interface LectureMapper extends BaseMapper<Lecture> {
    /**
     * 分页查询就业讲座
     * @param page 分页参数
     * @return
     */
    List<Lecture> listPage(@Param("page") PageParam<Lecture> page,@Param("studentId") Integer studentId);
}
