package com.kernel.server.discuss.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * 会话进度视图对象（v3）
 * 
 * @author kernel
 */
@Schema(description = "会话进度视图对象（v3）")
public class SessionProgressVO {

    @Schema(description = "当前层级")
    private Integer currentLevel;

    @Schema(description = "当前问题索引")
    private Integer currentQuestionIndex;

    @Schema(description = "层级状态（JSON）")
    private String levelStatus;

    @Schema(description = "已覆盖要点（JSON）")
    private String coveredPoints;

    @Schema(description = "最后活动时间")
    private LocalDateTime lastActiveAt;

    @Schema(description = "会话状态")
    private String status;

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

    public String getLevelStatus() {
        return levelStatus;
    }

    public void setLevelStatus(String levelStatus) {
        this.levelStatus = levelStatus;
    }

    public String getCoveredPoints() {
        return coveredPoints;
    }

    public void setCoveredPoints(String coveredPoints) {
        this.coveredPoints = coveredPoints;
    }

    public LocalDateTime getLastActiveAt() {
        return lastActiveAt;
    }

    public void setLastActiveAt(LocalDateTime lastActiveAt) {
        this.lastActiveAt = lastActiveAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
