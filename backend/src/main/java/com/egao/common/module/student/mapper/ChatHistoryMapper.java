package com.egao.common.module.student.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.egao.common.module.student.entity.ChatHistory;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 聊天记录Mapper
 */
@Repository
public interface ChatHistoryMapper extends BaseMapper<ChatHistory> {

    /**
     * 查询某用户的所有聊天记录，按时间正序
     */
    List<ChatHistory> listByUserId(@Param("userId") Integer userId);
}
