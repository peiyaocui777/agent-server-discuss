package com.kernel.server.discuss.domain.dto.ws;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WebSocket流式文本片段DTO
 * 
 * @author kernel
 */
public class WsTextChunk {

    /** 消息类型：固定为text_chunk */
    @JsonProperty("type")
    private String type = "text_chunk";

    /** 会话标识 */
    @JsonProperty("sessionKey")
    private String sessionKey;

    /** 文本片段 */
    @JsonProperty("data")
    private String data;

    public WsTextChunk() {
    }

    public WsTextChunk(String sessionKey, String data) {
        this.sessionKey = sessionKey;
        this.data = data;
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

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
}

