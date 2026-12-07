package com.egao.common.module.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.system.entity.User;
import io.lettuce.core.dynamic.annotation.Param;

import java.util.List;
import java.util.Map;

/**
 * 校用户管理接口
 * @author pyx
 */
public interface TeacherService extends IService<User> {

    List<String> listMajor(String collegeCode);

    /**
     * 获取当前登录用户及其角色信息
     */
    User getCurrentUserWithRoles();

    /**
     *分页教师用户
     * @param page
     * @return
     */
    List<User> listPage(PageParam<User> page);

    /**
     * 关联查询全部教师
     * @param page
     * @return
     */
    List<User> listAll(Map<String, Object> page);

    /**
     * 添加教师用户
     * @param teacher 教师信息
     * @return
     */
    boolean saveUser(User teacher);

    /**
     * 修改教师用户
     * @param teacher 教师信息
     * @return
     */
    boolean updateUser(User teacher);

    /**
     * 更新教师信息（college_code/major_code/notice_flag）
     * @param teacher 用户对象
     * @return 操作结果
     */
    JsonResult updateTeacher(User teacher);

}
