package com.egao.common.module.pepesi.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageResult;
import com.egao.common.module.pepesi.entity.PepsiStudentProgress;
import com.egao.common.core.web.PageParam;


/**
 *  服务接口
 * @author sneepy
 */
public interface PepsiStudentProgressService extends IService<PepsiStudentProgress> {

    /**
     * 查询列表
     * @param page
     * @return PageResult<PepsiStudentProgress>
     */
    PageResult<PepsiStudentProgress> list(PageParam<PepsiStudentProgress> page);

    /**
     * 根据id查询单个信息
     * @param id id
     * @return JsonResult
     */
    JsonResult read(Integer id);

    /**
     * 添加
     * @param model 信息
     * @return JsonResult
     */
    JsonResult add(PepsiStudentProgress model);

    /**
     * 修改信息
     * @param model 信息
     * @return JsonResult
     */
    JsonResult update(PepsiStudentProgress model);

    /**
     * 根据ids删除
     * @param ids ids
     * @return JsonResult
     */
    JsonResult delete(Integer[] ids);

    /**
     * 更新学生的100件事进度
     * 此方法主要用于更新数据库中学生的任务完成数量
     *
     * @param studentId 学生的唯一标识符，用于确定数据库中的学生记录
     * @param finishCount 学生已完成的任务数量，用于更新学生的进度
     */
    void updateProgress(Integer studentId, Integer finishCount);

}