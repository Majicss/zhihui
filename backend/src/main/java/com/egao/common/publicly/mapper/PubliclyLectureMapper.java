package com.egao.common.publicly.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.guidance.entity.Lecture;
import com.egao.common.publicly.entity.LectureVO;
import org.apache.ibatis.annotations.Param;

import java.util.HashMap;
import java.util.List;

/**
 * 首页讲座mapper接口
 * @author pyx
 */
public interface PubliclyLectureMapper extends BaseMapper<Lecture> {
    /**
     * 分页查询讲座信息
     * @param page 分页参数
     * @return
     */
    List<LectureVO> listPage(@Param("page") PageParam<LectureVO> page);

    /**
     * 查询讲座详情
     * @param id 讲座id
     * @return
     */
    Lecture getId(@Param("id") Integer id);

    /**
     * 讲座总点击量
     * @param createTimeMap 创建时间范围
     * @return
     */
    Integer allHists(HashMap<String, String> createTimeMap);
}
