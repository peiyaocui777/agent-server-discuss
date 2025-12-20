package com.kernel.server.discuss.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

/**
 * 对话请求（v3）
 * 
 * @author kernel
 */
@Schema(description = "对话请求（v3）")
public class ChatRequest {

    @Schema(description = "会话标识（必填）")
    @NotBlank(message = "sessionKey 不能为空")
    private String sessionKey;

    @Schema(description = "用户消息（必填）")
    @NotBlank(message = "message 不能为空")
    private String message;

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
