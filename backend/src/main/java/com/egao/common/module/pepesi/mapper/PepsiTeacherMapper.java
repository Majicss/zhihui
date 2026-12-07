package com.egao.common.module.pepesi.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.pepesi.entity.PepsiStudentExcel;
import com.egao.common.module.pepesi.entity.vo.PepsiTeacherVO;
import com.egao.common.module.student.entity.Student;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 管理端学生的一百件事mapper接口
 *
 * @author pyx
 * @date 2021/5/13
 */
public interface PepsiTeacherMapper extends BaseMapper<Student> {
    /**
     * 分页查询一百件事学生信息
     * @param page
     * @return
     */
    List<PepsiTeacherVO> listPage(@Param("page") PageParam<Student> page);

    /**
     * 导出excel
     * @param page
     * @return
     */
    List<PepsiStudentExcel> listExcel(@Param("page") Map<String, Object> page);

    /**
     * 统计完成25%,50%,75%以上的人
     * @param page
     * @return
     */
    List<PepsiTeacherVO> pepsiStatistics(@Param("page") Map<String, Object> page);
}
