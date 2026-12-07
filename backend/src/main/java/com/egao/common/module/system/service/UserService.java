package com.egao.common.module.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.system.entity.vo.IdNameVO;
import com.egao.common.module.system.entity.vo.UserVO;

import java.util.List;
import java.util.Map;

/**
 * 用户服务类
 * Created by wangfan on 2018-12-24 16:10
 */
public interface UserService extends IService<User> {

    /**
     * 根据账号查询用户
     */
    User getByUsername(String username);

    /**
     * 根据id查询用户(关联查询)
     */
    User getFullById(Integer userId);

    /**
     * 查询用户角色和权限
     */
    User selectRoleAndAuth(User user);

    /**
     * 查询用户权限
     */
    User selectUserAuth(User user);

    /**
     * 关联分页查询用户
     */
    List<User> listPage(PageParam<User> page);

    /**
     * 关联查询全部用户
     */
    List<User> listAll(Map<String, Object> page);

    /**
     * 添加用户(包含角色)
     */
    boolean saveUser(User user);

    /**
     * 添加学生用户
     * @param user 用户对象
     * @return User
     */
    User saveUserStudent(User user);

    /**
     * 添加产教融合单位用户
     * @param user
     * @return
     */
    User saveCooperative(User user);

    /**
     * 修改用户(包含角色)
     */
    boolean updateUser(User user);

    /**
     * 比较用户密码
     *
     * @param dbPsw    数据库存储的密码
     * @param inputPsw 用户输入的密码
     * @return boolean
     */
    boolean comparePsw(String dbPsw, String inputPsw);

    /**
     * md5加密用户密码
     */
    String encodePsw(String psw);

    /**
     * 根据ID查询用户页面对象 包含权限
     * @param userId 用户ID
     * @return 用户页面对象
     */
    UserVO getUserVOById(Integer userId);

    /**
     * 用户是否存在
     * @param userName 用户名
     * @return boolean
     */
    boolean getUserIsExistByUserName(String userName);
    /**
     * 修改用户状态
     * @author
     * @param
     * @param deleted 状态
     * @param userId 用户编号
     * @return
     */
    Integer updateUserDeleted(Integer deleted, Integer userId);

    /**
     * 添加或修改学生用户信息
     * @param xh 学号
     * @param xm 姓名
     * @return
     */
    User saveOrUpdateStudent(String xh, String xm);

    /**
     * 产教融合导师集合
     * @return
     */
    List<IdNameVO> listCooperative();

    /**
     * 记录登录次数
     */
    void saveLoginCount(String username);

    /**
     * 添加教师用户
     * @param user 用户对象
     * @return User
     */
    User saveUserTeacher(User user);


    List<String> getCollegeCodes(User user, Integer xl);


}
