package com.kernel.server.discuss.domain.dto.ws;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WebSocket错误消息DTO
 * 
 * @author kernel
 */
public class WsErrorMessage {

    /** 消息类型：固定为error */
    @JsonProperty("type")
    private String type = "error";

    /** 会话标识 */
    @JsonProperty("sessionKey")
    private String sessionKey;

    /** 错误码 */
    @JsonProperty("code")
    private Integer code;

    /** 错误信息 */
    @JsonProperty("message")
    private String message;

    public WsErrorMessage() {
    }

    public WsErrorMessage(String sessionKey, Integer code, String message) {
        this.sessionKey = sessionKey;
        this.code = code;
        this.message = message;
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

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}

