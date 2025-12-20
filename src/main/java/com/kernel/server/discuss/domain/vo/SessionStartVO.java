package com.kernel.server.discuss.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 会话开始返回（v3）
 *
 * @author kernel
 */
@Schema(description = "会话开始返回（v3）")
public class SessionStartVO {

    @Schema(description = "会话ID")
    private Long sessionId;

    @Schema(description = "会话标识（对外稳定标识）")
    private String sessionKey;

    @Schema(description = "当前层级")
    private Integer currentLevel;

    @Schema(description = "当前问题索引")
    private Integer currentQuestionIndex;

    @Schema(description = "会话状态")
    private String status;

    public SessionStartVO() {
    }

    public SessionStartVO(Long sessionId, String sessionKey, Integer currentLevel, Integer currentQuestionIndex, String status) {
        this.sessionId = sessionId;
        this.sessionKey = sessionKey;
        this.currentLevel = currentLevel;
        this.currentQuestionIndex = currentQuestionIndex;
        this.status = status;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public String getSessionKey() {
        return sessionKey;
    }

    public void setSessionKey(String sessionKey) {
        this.sessionKey = sessionKey;
    }

    public Integer getCurrentLevel() {
        return currentLevel;
    }

    public void setCurrentLevel(Integer currentLevel) {
        this.currentLevel = currentLevel;
    }

    public Integer getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }

    public void setCurrentQuestionIndex(Integer currentQuestionIndex) {
        this.currentQuestionIndex = currentQuestionIndex;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

