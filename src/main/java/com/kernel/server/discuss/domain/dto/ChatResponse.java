package com.kernel.server.discuss.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 对话响应
 * 
 * @author kernel
 */
@Schema(description = "对话响应")
public class ChatResponse {

    @Schema(description = "AI回复内容")
    private String content;

    @Schema(description = "是否需要引导")
    private Boolean needGuide;

    @Schema(description = "当前理解程度(0-100)")
    private Integer comprehension;

    // TODO: 补充getter/setter
}
