package com.egao.common.module.student.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.module.student.entity.StudentSignRecord;
import io.lettuce.core.dynamic.annotation.Param;
import io.swagger.models.auth.In;

import java.util.Date;
import java.util.List;

/**
 * 学生就业记录mapper
 *
 * @author 陈龙
 * @since 2024年04月08日 10:13:49
 */
public interface StudentSignRecordMapper extends BaseMapper<StudentSignRecord> {

    List<StudentSignRecord> selectAllRateRecord(@Param("year") Integer year,
                                                @Param("xl") String xl,
                                                @Param("startTime") Date startTime,
                                                @Param("endTime") Date endTime);
}
