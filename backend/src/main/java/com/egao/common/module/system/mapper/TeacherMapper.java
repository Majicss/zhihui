package com.egao.common.module.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.system.entity.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 校用户管理mapper接口
 * @author pyx
 */
public interface TeacherMapper extends BaseMapper<User> {
    /**
     * 分页查询教师用户
     * @param page 分页参数
     * @return
     */
    List<User> listPage(@Param("page") PageParam<User> page);

    /**
     * 查询全部教师用户
     * @param page 参数
     * @return
     */
    List<User> listAll(@Param("page") Map<String, Object> page);

    /**
     * 根据ID查询用户及其角色（连表查询）
     */
    User selectUserWithRolesById(@Param("userId") Integer userId);
}
