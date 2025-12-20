package com.kernel.server.discuss.domain.dto.ws;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WebSocket完成消息DTO
 * 
 * @author kernel
 */
public class WsCompleteMessage {

    /** 消息类型：固定为complete */
    @JsonProperty("type")
    private String type = "complete";

    /** 会话标识 */
    @JsonProperty("sessionKey")
    private String sessionKey;

    /** 完成数据 */
    @JsonProperty("data")
    private WsCompleteData data;

    public WsCompleteMessage() {
    }

    public WsCompleteMessage(String sessionKey, WsCompleteData data) {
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

    public WsCompleteData getData() {
        return data;
    }

    public void setData(WsCompleteData data) {
        this.data = data;
    }
}

