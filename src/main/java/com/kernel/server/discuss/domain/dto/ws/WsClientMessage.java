package com.kernel.server.discuss.domain.dto.ws;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WebSocket客户端消息DTO
 * 
 * @author kernel
 */
public class WsClientMessage {

    /** 消息类型：chat */
    @JsonProperty("type")
    private String type;

    /** 会话标识 */
    @JsonProperty("sessionKey")
    private String sessionKey;

    /** 学生消息内容 */
    @JsonProperty("message")
    private String message;

    public WsClientMessage() {
    }

    // Getters and Setters

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSessionKey() {
        return sessionKey;
    }

    public void setSessionKey(String sessionKey) {
        this.sessionKey = sessionKey;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

