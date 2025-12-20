package com.kernel.server.discuss.domain.entity;

import com.kernel.framework.core.application.domain.BaseEntity;

import java.io.Serial;
import java.time.LocalDateTime;

/**
 * 讨论会话实体（对应 discussion_sessions 表）
 * 
 * @author kernel
 */
public class DiscussSession extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 会话ID（DB: discussion_sessions.id） */
    private Long sessionId;

    /** 会话标识（DB: discussion_sessions.session_id） */
    private String sessionCode;

    /** 对外会话标识（DB: discussion_sessions.session_key） */
    private String sessionKey;

    /** 主题ID（DB: discussion_sessions.topic_id） */
    private Long topicId;

    /** 大纲ID（DB: discussion_sessions.outline_id） */
    private Long outlineId;

    /** 学生ID（DB: discussion_sessions.student_id） */
    private Long studentId;

    /** 当前节点ID（DB: discussion_sessions.current_node_id） */
    private String currentNodeId;

    /** 当前层级（DB: discussion_sessions.current_level） */
    private Integer currentLevel;

    /** 当前问题索引（DB: discussion_sessions.current_question_index） */
    private Integer currentQuestionIndex;

    /** 当前题尝试次数（DB: discussion_sessions.attempts_on_current_question） */
    private Integer attemptsOnCurrentQuestion;

    /** 轮次计数（DB: discussion_sessions.round_count） */
    private Integer roundCount;

    /** 已覆盖要点（DB: discussion_sessions.covered_points） */
    private String coveredPoints;

    /** 层级状态（DB: discussion_sessions.level_status） */
    private String levelStatus;

    /** 会话状态（DB: discussion_sessions.status） */
    private String status;

    /** 开始时间（DB: discussion_sessions.started_at） */
    private LocalDateTime startedAt;

    /** 最后活动时间（DB: discussion_sessions.last_active_at） */
    private LocalDateTime lastActiveAt;

    /** 完成时间（DB: discussion_sessions.completed_at） */
    private LocalDateTime completedAt;

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public String getSessionCode() {
        return sessionCode;
    }

    public void setSessionCode(String sessionCode) {
        this.sessionCode = sessionCode;
    }

    public String getSessionKey() {
        return sessionKey;
    }

    public void setSessionKey(String sessionKey) {
        this.sessionKey = sessionKey;
    }

    public Long getTopicId() {
        return topicId;
    }

    public void setTopicId(Long topicId) {
        this.topicId = topicId;
    }

    public Long getOutlineId() {
        return outlineId;
    }

    public void setOutlineId(Long outlineId) {
        this.outlineId = outlineId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getCurrentNodeId() {
        return currentNodeId;
    }

    public void setCurrentNodeId(String currentNodeId) {
        this.currentNodeId = currentNodeId;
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

    public Integer getAttemptsOnCurrentQuestion() {
        return attemptsOnCurrentQuestion;
    }

    public void setAttemptsOnCurrentQuestion(Integer attemptsOnCurrentQuestion) {
        this.attemptsOnCurrentQuestion = attemptsOnCurrentQuestion;
    }

    public Integer getRoundCount() {
        return roundCount;
    }

    public void setRoundCount(Integer roundCount) {
        this.roundCount = roundCount;
    }

    public String getCoveredPoints() {
        return coveredPoints;
    }

    public void setCoveredPoints(String coveredPoints) {
        this.coveredPoints = coveredPoints;
    }

    public String getLevelStatus() {
        return levelStatus;
    }

    public void setLevelStatus(String levelStatus) {
        this.levelStatus = levelStatus;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(LocalDateTime startedAt) {
        this.startedAt = startedAt;
    }

    public LocalDateTime getLastActiveAt() {
        return lastActiveAt;
    }

    public void setLastActiveAt(LocalDateTime lastActiveAt) {
        this.lastActiveAt = lastActiveAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }
}
