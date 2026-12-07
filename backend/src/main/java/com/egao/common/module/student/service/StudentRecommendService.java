package com.egao.common.module.student.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.PageParam;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.push.entity.PushMsg;
import com.egao.common.module.student.entity.vo.StudentRecommendVO;

import java.util.List;


/**
 * 学生推荐服务接口
 * @author dl
 */
public interface StudentRecommendService extends IService<PushMsg> {


    /**
     * 分页查询
     * @param page 查询条件、分页参数
     * @return List<StudentRecommendVO>
     */
    PageResult<StudentRecommendVO> listPage(PageParam<StudentRecommendVO> page);
    /**
     * 分页查询
     * @param page 查询条件、分页参数
     * @return List<StudentRecommendVO>
     */
    List<StudentRecommendVO> getStudentRecommend(PageParam<StudentRecommendVO> page);
}
