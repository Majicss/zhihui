package com.egao.common.publicly.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.publicly.entity.PubliclyCareerVO;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 日历mapper接口
 * @author pyx
 */
public interface PubliclyCalendarMapper extends BaseMapper<PubliclyCareerVO> {
    /**
     * 查询一段时间内的数据(月或天)
     * @param begin 开始日期
     * @param begin 结束日期
     * @return
     */
    List<PubliclyCareerVO> listCareer(@Param("begin") Date begin,@Param("end") Date end);
}
