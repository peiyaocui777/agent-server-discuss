package com.kernel.server.discuss.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

/**
 * 会话开始请求（v3）
 *
 * @author kernel
 */
@Schema(description = "会话开始请求（v3）")
public class SessionStartRequest {

    @Schema(description = "主题ID（必填）")
    @NotNull(message = "topicId 不能为空")
    private Long topicId;

    @Schema(description = "是否恢复已存在的会话（默认 true）")
    private Boolean resumeIfExists = true;

    public Long getTopicId() {
        return topicId;
    }

    public void setTopicId(Long topicId) {
        this.topicId = topicId;
    }

    public Boolean getResumeIfExists() {
        return resumeIfExists;
    }

    public void setResumeIfExists(Boolean resumeIfExists) {
        this.resumeIfExists = resumeIfExists;
    }
}

