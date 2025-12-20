package com.kernel.server.discuss.handler;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kernel.server.discuss.domain.dto.dify.DifyDiscussionResponse;
import com.kernel.server.discuss.domain.dto.ws.*;
import com.kernel.server.discuss.service.IChatService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.WebSocketMessage;
import org.springframework.web.socket.WebSocketSession;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * 讨论WebSocket处理器
 * 处理学生端的实时对话，支持流式输出
 * 
 * @author kernel
 */
@Component
public class DiscussWebSocketHandler implements WebSocketHandler {

    private static final Logger log = LoggerFactory.getLogger(DiscussWebSocketHandler.class);

    /** 活跃的WebSocket会话 */
    private final ConcurrentMap<String, WebSocketSession> sessions = new ConcurrentHashMap<>();

    /** 会话ID到sessionKey的映射 */
    private final ConcurrentMap<String, String> sessionKeyMap = new ConcurrentHashMap<>();

    private final ObjectMapper objectMapper;
    private final IChatService chatService;

    public DiscussWebSocketHandler(IChatService chatService) {
        this.chatService = chatService;
        this.objectMapper = new ObjectMapper();
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        String wsSessionId = session.getId();
        sessions.put(wsSessionId, session);
        log.info("[WebSocket] 连接建立: wsSessionId={}", wsSessionId);
    }

    @Override
    public void handleMessage(WebSocketSession session, WebSocketMessage<?> message) throws Exception {
        String wsSessionId = session.getId();
        String payload = message.getPayload().toString();

        log.debug("[WebSocket] 收到消息: wsSessionId={}, payload={}", wsSessionId, payload);

        try {
            WsClientMessage clientMsg = objectMapper.readValue(payload, WsClientMessage.class);

            if ("chat".equals(clientMsg.getType())) {
                handleChatMessage(session, clientMsg);
            } else {
                sendError(session, null, 40002, "未知消息类型: " + clientMsg.getType());
            }
        } catch (JsonProcessingException e) {
            log.error("[WebSocket] 消息解析失败: {}", payload, e);
            sendError(session, null, 40001, "消息格式错误");
        }
    }

    /**
     * 处理聊天消息
     */
    private void handleChatMessage(WebSocketSession session, WsClientMessage clientMsg) {
        String sessionKey = clientMsg.getSessionKey();
        String userMessage = clientMsg.getMessage();

        if (sessionKey == null || sessionKey.isEmpty()) {
            sendError(session, null, 40001, "缺少sessionKey");
            return;
        }

        // 记录映射
        sessionKeyMap.put(session.getId(), sessionKey);

        log.info("[WebSocket] 处理聊天: sessionKey={}, message={}", sessionKey, 
                userMessage != null && userMessage.length() > 50 ? userMessage.substring(0, 50) + "..." : userMessage);

        try {
            // 调用ChatService进行流式对话
            chatService.sendMessageStreaming(
                    sessionKey,
                    userMessage,
                    // 流式文本片段回调
                    chunk -> sendTextChunk(session, sessionKey, chunk),
                    // 完成回调
                    response -> sendComplete(session, sessionKey, response)
            );
        } catch (Exception e) {
            log.error("[WebSocket] 聊天处理失败: sessionKey={}", sessionKey, e);
            sendError(session, sessionKey, 50001, "处理失败: " + e.getMessage());
        }
    }

    /**
     * 发送流式文本片段
     */
    public void sendTextChunk(WebSocketSession session, String sessionKey, String chunk) {
        if (chunk == null || chunk.isEmpty()) {
            return;
        }

        WsTextChunk msg = new WsTextChunk(sessionKey, chunk);
        sendMessage(session, msg);
    }

    /**
     * 发送完成消息
     */
    public void sendComplete(WebSocketSession session, String sessionKey, DifyDiscussionResponse response) {
        WsCompleteData data = new WsCompleteData();
        data.setContent(response.getAiResponse());
        data.setAssessment(response.getAssessment());

        // 构造状态信息（这里需要从外部传入，暂时使用默认值）
        WsStateInfo state = new WsStateInfo();
        state.setAdvanced(response.getProgressSignal() != null && 
                Boolean.TRUE.equals(response.getProgressSignal().getCanAdvanceQuestion()));
        state.setAdvanceType(state.getAdvanced() ? "next_question" : "stay");
        data.setState(state);

        WsCompleteMessage msg = new WsCompleteMessage(sessionKey, data);
        sendMessage(session, msg);

        log.info("[WebSocket] 发送完成消息: sessionKey={}, advanceType={}", 
                sessionKey, state.getAdvanceType());
    }

    /**
     * 发送带状态的完成消息
     */
    public void sendCompleteWithState(WebSocketSession session, String sessionKey, 
            DifyDiscussionResponse response, int currentLevel, int currentQuestionIndex, 
            boolean advanced, String advanceType) {
        
        WsCompleteData data = new WsCompleteData();
        data.setContent(response.getAiResponse());
        data.setAssessment(response.getAssessment());

        WsStateInfo state = new WsStateInfo();
        state.setCurrentLevel(currentLevel);
        state.setCurrentQuestionIndex(currentQuestionIndex);
        state.setAdvanced(advanced);
        state.setAdvanceType(advanceType);
        data.setState(state);

        WsCompleteMessage msg = new WsCompleteMessage(sessionKey, data);
        sendMessage(session, msg);
    }

    /**
     * 发送错误消息
     */
    public void sendError(WebSocketSession session, String sessionKey, Integer code, String message) {
        WsErrorMessage msg = new WsErrorMessage(sessionKey, code, message);
        sendMessage(session, msg);
        log.warn("[WebSocket] 发送错误: sessionKey={}, code={}, message={}", sessionKey, code, message);
    }

    /**
     * 发送消息（通用方法）
     */
    private void sendMessage(WebSocketSession session, Object msg) {
        if (session == null || !session.isOpen()) {
            log.warn("[WebSocket] 会话已关闭，无法发送消息");
            return;
        }

        try {
            String json = objectMapper.writeValueAsString(msg);
            synchronized (session) {
                session.sendMessage(new TextMessage(json));
            }
        } catch (JsonProcessingException e) {
            log.error("[WebSocket] 消息序列化失败", e);
        } catch (IOException e) {
            log.error("[WebSocket] 消息发送失败", e);
        }
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        String wsSessionId = session.getId();
        log.error("[WebSocket] 传输错误: wsSessionId={}", wsSessionId, exception);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) throws Exception {
        String wsSessionId = session.getId();
        sessions.remove(wsSessionId);
        sessionKeyMap.remove(wsSessionId);
        log.info("[WebSocket] 连接关闭: wsSessionId={}, status={}", wsSessionId, closeStatus);
    }

    @Override
    public boolean supportsPartialMessages() {
        return false;
    }

    /**
     * 根据sessionKey获取WebSocket会话
     */
    public WebSocketSession getSessionByKey(String sessionKey) {
        for (var entry : sessionKeyMap.entrySet()) {
            if (sessionKey.equals(entry.getValue())) {
                return sessions.get(entry.getKey());
            }
        }
        return null;
    }

    /**
     * 获取活跃会话数量
     */
    public int getActiveSessionCount() {
        return sessions.size();
    }
}
