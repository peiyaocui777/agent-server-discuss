package com.kernel.server.discuss.controller;

import com.kernel.framework.core.application.controller.TWTController;
import com.kernel.framework.core.application.domain.JsonResult;
import com.kernel.framework.log.annotation.Log;
import com.kernel.framework.log.enums.BusinessType;
import com.kernel.server.discuss.domain.dto.ChatRequest;
import com.kernel.server.discuss.domain.dto.ChatResponse;
import com.kernel.server.discuss.domain.entity.ConversationTurn;
import com.kernel.server.discuss.service.IChatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 对话接口（v3）
 * 
 * @author kernel
 */
@Tag(description = "ChatController", name = "对话管理")
@RestController
@RequestMapping("/chat")
public class ChatController extends TWTController {

    @Autowired
    private IChatService chatService;

    /**
     * 发送消息
     */
    @Operation(summary = "发送消息（v3）")
    @Log(service = "对话管理", businessType = BusinessType.INSERT)
    // @PreAuthorize("@role.hasPermi('discuss:chat:send')")
    @PostMapping("/send")
    public JsonResult<ChatResponse> send(@Valid @RequestBody ChatRequest request) {
        return chatService.sendMessage(request);
    }

    /**
     * 查询对话历史
     */
    @Operation(summary = "查询对话历史")
    // @PreAuthorize("@role.hasPermi('discuss:chat:history')")
    @GetMapping("/history/{sessionKey}")
    public JsonResult<List<ConversationTurn>> getHistory(@PathVariable String sessionKey) {
        List<ConversationTurn> history = chatService.getChatHistory(sessionKey);
        return JsonResult.success(history);
    }
}
