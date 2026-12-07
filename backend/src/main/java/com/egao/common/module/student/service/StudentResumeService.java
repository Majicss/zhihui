package com.egao.common.module.student.service;

import com.egao.common.module.student.entity.StudentResume;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.student.entity.vo.StudentResumeVO;

/**
 * 学生简历(StudentResume)表服务接口
 *
 * @author dl
 * @since 2021-04-29 17:50:02
 */
public interface StudentResumeService extends IService<StudentResume> {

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
    List<StudentResume> listPage(PageParam<StudentResume> pageParam);

    /**
     * 新增数据
     *
     * @param studentResumeVO 实例对象
     * @return 实例对象
     */
    JsonResult insert(StudentResumeVO studentResumeVO);

    /**
     * 修改数据
     *
     * @param studentResumeVO 实例对象
     * @return 实例对象
     */
    JsonResult update(StudentResumeVO studentResumeVO);

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    JsonResult deleteById(Integer id);

    /**
     * 新增数据
     *
     * @param studentResumeVO 实例对象
     * @return 实例对象
     */
    JsonResult saveResume(StudentResumeVO studentResumeVO);

    /**
     * 通过ID查询单条数据
     *
     * @param studentId 主键
     * @return 实例对象
     */
    StudentResume queryByStudentId(Integer studentId);
}
