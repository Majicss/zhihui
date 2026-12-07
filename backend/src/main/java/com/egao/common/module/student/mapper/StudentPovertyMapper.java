package com.egao.common.module.student.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.student.entity.StudentPoverty;
import com.egao.common.module.student.entity.excel.StudentPovertyExcel;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 学生贫困信息mapper
 *
 * @author lym
 */
public interface StudentPovertyMapper extends BaseMapper<StudentPoverty> {

    /**
     * 查询分页
     *
     * @param page 分页参数
     * @return List<StudentPoverty>
     */
    List<StudentPoverty> listPage(@Param("page") PageParam<StudentPoverty> page);

    /**
     * 查询详情
     *
     * @param id 主键ID
     * @return StudentPoverty
     */
    StudentPoverty detail(@Param("id") Integer id);

    /**
     * 查询导出数据源
     * @param page 查询条件参数
     * @return List<StudentPovertyExcel>
     */
    List<StudentPovertyExcel> listExcel(@Param("page") Map<String, Object> page);
}
