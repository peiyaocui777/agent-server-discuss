package com.kernel.server.discuss.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

/**
 * 报告生成请求（v3）
 *
 * @author kernel
 */
@Schema(description = "报告生成请求（v3）")
public class ReportGenerateRequest {

    @Schema(description = "会话标识（必填）")
    @NotBlank(message = "sessionKey 不能为空")
    private String sessionKey;

    @Schema(description = "报告格式（markdown/text）")
    private String format = "markdown";

    public String getSessionKey() {
        return sessionKey;
    }

    public void setSessionKey(String sessionKey) {
        this.sessionKey = sessionKey;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }
}

