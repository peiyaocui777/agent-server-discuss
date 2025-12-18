package com.kernel.server.discuss.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 大纲生成请求
 * 
 * @author kernel
 */
@Schema(description = "大纲生成请求")
public class OutlineRequest {

    @Schema(description = "学习主题")
    private String topic;

    @Schema(description = "学习目标")
    private String goal;

    @Schema(description = "用户ID")
    private String userId;

    // TODO: 补充getter/setter
}
