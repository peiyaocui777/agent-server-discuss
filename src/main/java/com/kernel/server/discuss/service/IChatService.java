package com.kernel.server.discuss.service;

import com.kernel.framework.core.application.domain.JsonResult;
import com.kernel.server.discuss.domain.dto.ChatRequest;
import com.kernel.server.discuss.domain.dto.ChatResponse;
import com.kernel.server.discuss.domain.dto.dify.DifyDiscussionResponse;
import com.kernel.server.discuss.domain.entity.ConversationTurn;

import java.util.List;
import java.util.function.Consumer;

/**
 * 对话服务接口
 * 
 * @author kernel
 */
public interface IChatService {

    /**
     * 发送消息（调用 Dify 工作流 B，阻塞模式）
     */
    JsonResult<ChatResponse> sendMessage(ChatRequest request);

    /**
     * 发送消息（流式模式，用于WebSocket）
     * 
     * @param sessionKey 会话标识
     * @param message 用户消息
     * @param chunkCallback 流式文本片段回调
     * @param completeCallback 完成回调
     */
    void sendMessageStreaming(
            String sessionKey,
            String message,
            Consumer<String> chunkCallback,
            Consumer<DifyDiscussionResponse> completeCallback);

    /**
     * 查询对话历史
     */
    List<ConversationTurn> getChatHistory(String sessionKey);
}
