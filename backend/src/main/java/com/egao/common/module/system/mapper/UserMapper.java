package com.egao.common.module.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.system.entity.User;
import com.egao.common.module.system.entity.vo.IdNameVO;
import com.egao.common.module.system.entity.vo.UserVO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

/**
 * 用户Mapper接口
 * Created by wangfan on 2018-12-24 16:10
 */
@Repository
public interface UserMapper extends BaseMapper<User> {

    /**
     * 分页查询
     */
    List<User> listPage(@Param("page") PageParam<User> page);

    /**
     * 查询全部
     */
    List<User> listAll(@Param("page") Map<String, Object> page);

    /**
     * 获取用户页面对象
     * @param id
     * @return
     */
    UserVO getUserVO(@Param("id") Integer id);
    /**
     * 修改用户状态
     * @author
     * @param deleted 状态
     * @return
     */
    Integer updateUserDeleted(@Param("deleted") Integer deleted, @Param("userId") Integer userId);

    /**
     * 查询产教融合导师
     * @return
     */
    List<IdNameVO> listCooperative();

}
