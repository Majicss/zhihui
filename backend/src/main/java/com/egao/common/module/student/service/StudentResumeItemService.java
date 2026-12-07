package com.egao.common.module.student.service;

import com.egao.common.module.student.entity.StudentResumeItem;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;

/**
 * (StudentResumeItem)表服务接口
 *
 * @author dl
 * @since 2021-05-27 18:27:16
 */
public interface StudentResumeItemService extends IService<StudentResumeItem> {

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    JsonResult queryById(Integer id);

    /**
     * 查询多条数据
     *
     * @param pageParam 分页对象
     * @return 对象列表
     */
    List<StudentResumeItem> listPage(PageParam<StudentResumeItem> pageParam);

    /**
     * 新增数据
     *
     * @param studentResumeItem 实例对象
     * @return 实例对象
     */
    JsonResult insert(StudentResumeItem studentResumeItem);

    /**
     * 修改数据
     *
     * @param studentResumeItem 实例对象
     * @return 实例对象
     */
    JsonResult update(StudentResumeItem studentResumeItem);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    JsonResult deleteById(Integer id);
    

}
