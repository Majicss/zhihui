package com.egao.common.module.employRecord.mapper;

import com.egao.common.core.web.PageParam;
import com.egao.common.module.employRecord.entity.EmployRecordParam;
import com.egao.common.module.employRecord.entity.EmployRecordVO;
import com.egao.common.module.employRecord.entity.EmploymentRecord;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 学生就业台账表 Mapper 接口
 * </p>
 *
 * @author Athrun
 * @since 2025-06-18
 */
public interface EmploymentRecordMapper extends BaseMapper<EmploymentRecord> {

    List<EmployRecordVO> export(@Param("param") EmployRecordParam param);

    List<EmployRecordVO> listAdmin(@Param("page") PageParam<EmployRecordVO> page);

    EmployRecordVO readByUser(@Param("userId") Integer userId);

    EmployRecordVO readById(@Param("id") Integer id);
}
