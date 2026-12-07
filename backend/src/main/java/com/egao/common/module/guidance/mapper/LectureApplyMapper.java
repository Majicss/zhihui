package com.egao.common.module.guidance.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.guidance.entity.Lecture;
import com.egao.common.module.guidance.entity.LectureApply;
import com.egao.common.module.guidance.entity.vo.LectureApplyVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 就业讲座报名mapper接口
 * @author pyx
 */
public interface LectureApplyMapper extends BaseMapper<LectureApply> {
    /**
     * 查询单个讲座报名的所有信息
     * @return
     */
    List<LectureApply> listGetLecture(@Param("id") Integer id,@Param("state") Integer state);

    /**
     * 查询学生报名信息
     * @param page
     * @param studentId
     * @return
     */
    List<LectureApplyVO> listStudentLecture(@Param("page") PageParam<LectureApplyVO> page, @Param("studentId") Integer studentId);

    /**
     * 查询所有讲座信息
     * @return
     */
    List<LectureApplyVO> listLecture(@Param("page") PageParam<LectureApplyVO> page);
}
