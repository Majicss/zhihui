package com.egao.common.publicly.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.guidance.entity.Lecture;
import com.egao.common.publicly.entity.LectureVO;

import java.util.HashMap;
import java.util.List;

/**
 * 首页讲座管理接口
 * @author pyx
 */
public interface PubliclyLectureService extends IService<Lecture> {
    /**
     * 分页查询讲座信息
     * @param pageParam 分页参数
     * @return
     */
    List<LectureVO> listPage(PageParam<LectureVO> pageParam);

    /**
     * 根据id查询讲座详情
     * @param loginUserId 用户登录id
     * @param id 讲座id
     * @return
     */
    JsonResult getId(Integer loginUserId, Integer id);

    /**
     * 就业讲座总点击量
     * @param createTimeMap 创建时间范围
     * @return
     */
    Integer allHists(HashMap<String, String> createTimeMap);
}
