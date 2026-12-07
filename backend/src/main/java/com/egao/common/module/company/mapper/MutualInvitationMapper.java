package com.egao.common.module.company.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.core.web.PageParam;
import com.egao.common.module.company.entity.MutualInvitation;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author lym
 * @date 2024/1/2 11:41
 */
public interface MutualInvitationMapper extends BaseMapper<MutualInvitation> {

    /**
     * 查询双选会邀请函信息
     * @author
     * @param page 单位分页
     * @return 双选会信息列表
     */
    List<MutualInvitation> listPage(@Param("page") PageParam<MutualInvitation> page);

}
