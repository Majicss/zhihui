package com.egao.common.module.student.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.egao.common.module.student.entity.ChatHistory;
import com.egao.common.module.student.mapper.ChatHistoryMapper;
import com.egao.common.module.student.service.ChatHistoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

/**
 * 聊天记录服务实现
 */
@Service
public class ChatHistoryServiceImpl extends ServiceImpl<ChatHistoryMapper, ChatHistory> implements ChatHistoryService {

    @Override
    public List<ChatHistory> getMyHistory(Integer userId) {
        return baseMapper.listByUserId(userId);
    }

    @Override
    @Transactional
    public void saveMessage(Integer userId, String role, String content) {
        ChatHistory chat = new ChatHistory();
        chat.setUserId(userId);
        chat.setRole(role);
        chat.setContent(content);
        chat.setCreateTime(new Date());
        baseMapper.insert(chat);
    }

    @Override
    @Transactional
    public void clearMyHistory(Integer userId) {
        baseMapper.delete(new LambdaQueryWrapper<ChatHistory>().eq(ChatHistory::getUserId, userId));
    }
}
