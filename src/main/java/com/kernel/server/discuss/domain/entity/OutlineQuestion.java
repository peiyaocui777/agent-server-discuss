package com.kernel.server.discuss.domain.entity;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 问题展开表实体
 * 
 * @author kernel
 */
public class OutlineQuestion implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 大纲ID */
    private Long outlineId;

    /** 层级(1-5) */
    private Integer level;

    /** 问题序号 */
    private Integer questionIndex;

    /** 层级名称 */
    private String levelName;

    /** 层级目标 */
    private String levelGoal;

    /** 问题文本 */
    private String questionText;

    /** 问题意图 */
    private String questionIntent;

    /** 期望要点（JSON数组） */
    private String expectedPointsJson;

    /** 期望要点（解析后的列表） */
    private List<String> expectedPoints;

    /** 当前层级问题总数 */
    private Integer totalQuestionsInLevel;

    /** 创建时间 */
    private LocalDateTime createdAt;

    public OutlineQuestion() {
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getOutlineId() {
        return outlineId;
    }

    public void setOutlineId(Long outlineId) {
        this.outlineId = outlineId;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public Integer getQuestionIndex() {
        return questionIndex;
    }

    public void setQuestionIndex(Integer questionIndex) {
        this.questionIndex = questionIndex;
    }

    public String getLevelName() {
        return levelName;
    }

    public void setLevelName(String levelName) {
        this.levelName = levelName;
    }

    public String getLevelGoal() {
        return levelGoal;
    }

    public void setLevelGoal(String levelGoal) {
        this.levelGoal = levelGoal;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public String getQuestionIntent() {
        return questionIntent;
    }

    public void setQuestionIntent(String questionIntent) {
        this.questionIntent = questionIntent;
    }

    public String getExpectedPointsJson() {
        return expectedPointsJson;
    }

    public void setExpectedPointsJson(String expectedPointsJson) {
        this.expectedPointsJson = expectedPointsJson;
    }

    public List<String> getExpectedPoints() {
        return expectedPoints;
    }

    public void setExpectedPoints(List<String> expectedPoints) {
        this.expectedPoints = expectedPoints;
    }

    public Integer getTotalQuestionsInLevel() {
        return totalQuestionsInLevel;
    }

    public void setTotalQuestionsInLevel(Integer totalQuestionsInLevel) {
        this.totalQuestionsInLevel = totalQuestionsInLevel;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}

