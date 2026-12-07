package com.egao.common.module.student.controller;

import com.egao.common.core.web.JsonResult;
import com.egao.common.core.web.BaseController;
import com.egao.common.module.student.entity.ChatHistory;
import com.egao.common.module.student.service.ChatHistoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 聊天记录管理
 */
@Api(tags = "聊天记录管理")
@RestController
@RequestMapping("${api}")
public class ChatHistoryController extends BaseController {

    @Autowired
    private ChatHistoryService chatHistoryService;

    @ApiOperation("获取当前用户的聊天历史记录")
    @GetMapping("/chat/history")
    public JsonResult getHistory() {
        Integer userId = getLoginUserId();
        if (userId == null) {
            return JsonResult.error("用户未登录");
        }
        List<ChatHistory> list = chatHistoryService.getMyHistory(userId);
        return JsonResult.ok().setData(list);
    }

    @ApiOperation("保存聊天消息（用户发消息时调用）")
    @PostMapping("/chat/message")
    public JsonResult saveMessage(@RequestBody ChatHistory chat) {
        Integer userId = getLoginUserId();
        if (userId == null) {
            return JsonResult.error("用户未登录");
        }
        chatHistoryService.saveMessage(userId, chat.getRole(), chat.getContent());
        return JsonResult.ok();
    }

    @ApiOperation("清空当前用户的聊天记录")
    @DeleteMapping("/chat/history")
    public JsonResult clearHistory() {
        Integer userId = getLoginUserId();
        if (userId == null) {
            return JsonResult.error("用户未登录");
        }
        chatHistoryService.clearMyHistory(userId);
        return JsonResult.ok("已清空历史记录");
    }
}
