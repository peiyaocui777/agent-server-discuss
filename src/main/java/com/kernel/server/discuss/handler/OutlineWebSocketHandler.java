package com.kernel.server.discuss.handler;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.WebSocketMessage;
import org.springframework.web.socket.WebSocketSession;

/**
 * 大纲生成WebSocket处理器
 * 
 * @author kernel
 */
@Component
public class OutlineWebSocketHandler implements WebSocketHandler {

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        // TODO: 连接建立处理
    }

    @Override
    public void handleMessage(WebSocketSession session, WebSocketMessage<?> message) throws Exception {
        // TODO: 消息处理
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
        // TODO: 错误处理
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, org.springframework.web.socket.CloseStatus closeStatus)
            throws Exception {
        // TODO: 连接关闭处理
    }

    @Override
    public boolean supportsPartialMessages() {
        return false;
    }
}
