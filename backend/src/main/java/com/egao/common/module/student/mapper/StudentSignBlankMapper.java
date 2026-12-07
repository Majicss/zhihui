package com.egao.common.module.student.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.student.entity.StudentSignBlank;
import com.egao.common.module.student.entity.vo.StudentSignBlankCountStatistics;
import com.egao.common.module.student.entity.vo.StudentSignBlankCountVO;
import com.egao.common.module.student.entity.vo.StudentSignBlankListVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 学生签约空白协议接口Mapper
 * @author lym
 */
public interface StudentSignBlankMapper extends BaseMapper<StudentSignBlank> {

    List<StudentSignBlankListVO> listPage(@Param("page") PageParam<StudentSignBlankListVO> page);

    List<StudentSignBlankCountStatistics> countSignBlank(@Param("params") StudentSignBlankCountVO params);
}
