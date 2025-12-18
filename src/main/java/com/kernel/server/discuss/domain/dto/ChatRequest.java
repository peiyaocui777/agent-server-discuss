package com.kernel.server.discuss.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 对话请求
 * 
 * @author kernel
 */
@Schema(description = "对话请求")
public class ChatRequest {

    @Schema(description = "会话ID")
    private Long sessionId;

    @Schema(description = "用户消息")
    private String message;

    // TODO: 补充getter/setter
}
