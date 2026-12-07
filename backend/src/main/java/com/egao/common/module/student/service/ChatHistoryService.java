package com.egao.common.module.student.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.egao.common.module.student.entity.ChatHistory;

import java.util.List;

/**
 * 聊天记录服务接口
 */
public interface ChatHistoryService extends IService<ChatHistory> {

    /**
     * 获取当前登录用户的所有聊天记录
     * @param userId 当前登录用户ID
     * @return 消息列表（按时间正序）
     */
    List<ChatHistory> getMyHistory(Integer userId);

    /**
     * 保存一条聊天记录
     * @param userId 用户ID
     * @param role   角色：user / ai
     * @param content 消息内容
     */
    void saveMessage(Integer userId, String role, String content);

    /**
     * 清空当前用户的所有聊天记录
     * @param userId 用户ID
     */
    void clearMyHistory(Integer userId);
}
