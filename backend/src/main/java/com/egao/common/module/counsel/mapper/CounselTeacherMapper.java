package com.egao.common.module.counsel.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.counsel.entity.CounselTeacher;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author lym
 * @date 2022/1/24 17:08
 */
public interface CounselTeacherMapper extends BaseMapper<CounselTeacher> {

    /**
     * 分页查询
     * @param page 分页查询参数
     * @return List<CounselTeacher>
     */
    List<CounselTeacher> listPage(@Param("page")PageParam<CounselTeacher> page);
}
