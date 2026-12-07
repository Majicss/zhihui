package com.egao.common.module.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.core.exception.BusinessException;
import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.system.entity.Major;
import com.egao.common.module.system.entity.Role;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.system.entity.UserRole;
import com.egao.common.module.system.mapper.MajorMapper;
import com.egao.common.module.system.mapper.TeacherMapper;
import com.egao.common.module.system.mapper.UserRoleMapper;
import com.egao.common.module.system.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 校用户管理接口实现类
 * @author pyx
 */
@Service
@RequiredArgsConstructor
public class TeacherServiceImpl extends ServiceImpl<TeacherMapper, User> implements TeacherService {

    private final MajorMapper majorMapper;

    @Autowired(required = false)
    private UserRoleMapper userRoleMapper;

    @Override
    public List<String> listMajor(String collegeCode) {
        if (StringUtils.isBlank(collegeCode)) {
            throw new BusinessException("学院编码不能为空");
        }

        LambdaQueryWrapper<Major> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(Major::getName)
                .eq(Major::getCollegeCode, collegeCode);

        return majorMapper.selectList(wrapper)
                .stream()
                .map(Major::getName)
                .collect(Collectors.toList());
    }

    @Override
    public User getCurrentUserWithRoles() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Integer userId = ((User) authentication.getPrincipal()).getUserId();

        User user = baseMapper.selectUserWithRolesById(userId);
        if (user == null) {
            throw new RuntimeException("当前用户不存在");
        }

        user.setPassword(null);

        return user;
    }

    @Override
    public JsonResult updateTeacher(User teacher) {
        try {
            // 1. 参数校验
            if (teacher.getUserId() == null) {
                return JsonResult.error("用户ID不能为空");
            }

            // 2. 检查用户是否存在（包括逻辑删除状态）
            User existingUser = this.getById(teacher.getUserId());
            if (existingUser == null || (existingUser.getDeleted() != null && existingUser.getDeleted() == 1)) {
                return JsonResult.error("用户不存在或已被删除");
            }

            // 3. 构建动态更新条件
            LambdaUpdateWrapper<User> updateWrapper = new LambdaUpdateWrapper<>();
            updateWrapper.eq(User::getUserId, teacher.getUserId())
                    .eq(User::getDeleted, 0); // 确保只更新未删除记录

            // 4. 动态设置更新字段
            boolean hasUpdates = false;
            if (StringUtils.isNotBlank(teacher.getCollegeCode())) {
                updateWrapper.set(User::getCollegeCode, teacher.getCollegeCode());
                hasUpdates = true;
            }
            if (StringUtils.isNotBlank(teacher.getMajorCode())) {
                updateWrapper.set(User::getMajorCode, teacher.getMajorCode());
                hasUpdates = true;
            }
            if (teacher.getNoticeFlag() != null) {
                updateWrapper.set(User::getNoticeFlag, teacher.getNoticeFlag());
                hasUpdates = true;
            }

            // 5. 如果没有可更新字段，返回错误
            if (!hasUpdates) {
                return JsonResult.error("未提供有效更新字段");
            }

            // 6. 执行更新
            boolean result = this.update(updateWrapper);
            return result ? JsonResult.ok("修改成功") : JsonResult.error("修改失败");

        } catch (Exception e) {
            log.error("修改校用户信息失败", e);
            return JsonResult.error("修改校用户信息失败");
        }
    }


    @Override
    public List<User> listPage(PageParam<User> page) {
        List<User> teachers = baseMapper.listPage(page);
        //查询角色
        selectUserRoles(teachers);
        return teachers;
    }

    @Override
    public List<User> listAll(Map<String, Object> page) {
        List<User> teachers = baseMapper.listAll(page);
        // 查询用户的角色
        selectUserRoles(teachers);
        return teachers;
    }

    @Override
    public boolean saveUser(User teacher) {
        if (teacher.getUsername() != null && baseMapper.selectCount(new QueryWrapper<User>()
                .eq("username", teacher.getUsername())) > 0) {
            throw new BusinessException("账号已存在");
        }
        if (teacher.getEmail() != null && baseMapper.selectCount(new QueryWrapper<User>()
                .eq("email", teacher.getEmail())) > 0) {
            throw new BusinessException("邮箱已存在");
        }
        boolean result = baseMapper.insert(teacher) > 0;
        if (result) {
            addUserRoles(teacher.getUserId(), teacher.getRoleIds(), false);
        }
        return result;
    }

    @Override
    public boolean updateUser(User teacher) {
        if (teacher.getUsername() != null && baseMapper.selectCount(new QueryWrapper<User>()
                .eq("username", teacher.getUsername()).ne("user_id", teacher.getUserId())) > 0) {
            throw new BusinessException("账号已存在");
        }
        if (teacher.getEmail() != null && baseMapper.selectCount(new QueryWrapper<User>()
                .eq("email", teacher.getEmail()).ne("user_id", teacher.getUserId())) > 0) {
            throw new BusinessException("邮箱已存在");
        }
        boolean result = baseMapper.updateById(teacher) > 0;
        if (result) {
            addUserRoles(teacher.getUserId(), teacher.getRoleIds(), true);
        }
        return result;
    }

    private void selectUserRoles(List<User> users) {
        if (users != null && users.size() > 0) {
            List<Integer> userIds = users.stream().map(User::getUserId).collect(Collectors.toList());
            List<Role> userRoles = userRoleMapper.listByUserIds(userIds);
            for (User user : users) {
                List<Role> roles = userRoles.stream().filter(d -> user.getUserId().equals(d.getUserId())).collect(Collectors.toList());
                user.setRoles(roles);
            }
        }
    }

    /**
     * 添加用户角色
     */
    private void addUserRoles(Integer userId, List<Integer> roleIds, boolean deleteOld) {
        if (deleteOld) {
            userRoleMapper.delete(new UpdateWrapper<UserRole>().eq("user_id", userId));
        }
        if (userRoleMapper.insertBatch(userId, roleIds) < roleIds.size()) {
            throw new BusinessException("操作失败");
        }
    }
}
