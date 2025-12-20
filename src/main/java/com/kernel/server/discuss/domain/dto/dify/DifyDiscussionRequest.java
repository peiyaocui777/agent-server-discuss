package com.kernel.server.discuss.domain.dto.dify;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 引导讨论工作流入参DTO（精简版，不传完整框架）
 * 
 * @author kernel
 */
public class DifyDiscussionRequest {

    /** 当前层级(1-5) */
    private Integer currentLevel;

    /** 当前层级名称 */
    private String levelName;

    /** 当前层级目标 */
    private String levelGoal;

    /** 当前问题序号 */
    private Integer currentQuestionIndex;

    /** 当前问题文本 */
    private String currentQuestionText;

    /** 问题意图 */
    private String questionIntent;

    /** 期望要点列表 */
    private List<String> expectedPoints;

    /** 已覆盖要点列表 */
    private List<String> coveredPoints;

    /** 对话历史 */
    private String conversationHistory;

    /** 学生回答 */
    private String userAnswer;

    /** 当前题尝试次数 */
    private Integer attemptsOnCurrentQuestion;

    /** 当前层级问题总数 */
    private Integer totalQuestionsInLevel;

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    /**
     * 转换为Dify工作流inputs格式
     */
    public Map<String, Object> toInputs() {
        Map<String, Object> inputs = new HashMap<>();
        inputs.put("current_level", String.valueOf(currentLevel));
        inputs.put("level_name", levelName != null ? levelName : "");
        inputs.put("level_goal", levelGoal != null ? levelGoal : "");
        inputs.put("current_question_index", String.valueOf(currentQuestionIndex));
        inputs.put("current_question_text", currentQuestionText != null ? currentQuestionText : "");
        inputs.put("question_intent", questionIntent != null ? questionIntent : "");
        inputs.put("expected_points", toJsonString(expectedPoints));
        inputs.put("covered_points", toJsonString(coveredPoints));
        inputs.put("conversation_history", conversationHistory != null ? conversationHistory : "");
        inputs.put("user_answer", userAnswer != null ? userAnswer : "");
        inputs.put("attempts_on_current_question", String.valueOf(attemptsOnCurrentQuestion != null ? attemptsOnCurrentQuestion : 1));
        inputs.put("total_questions_in_level", String.valueOf(totalQuestionsInLevel != null ? totalQuestionsInLevel : 0));
        return inputs;
    }

    private String toJsonString(Object obj) {
        if (obj == null) {
            return "[]";
        }
        try {
            return OBJECT_MAPPER.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            return "[]";
        }
    }

    // Getters and Setters

    public Integer getCurrentLevel() {
        return currentLevel;
    }

    public void setCurrentLevel(Integer currentLevel) {
        this.currentLevel = currentLevel;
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

    public Integer getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }

    public void setCurrentQuestionIndex(Integer currentQuestionIndex) {
        this.currentQuestionIndex = currentQuestionIndex;
    }

    public String getCurrentQuestionText() {
        return currentQuestionText;
    }

    public void setCurrentQuestionText(String currentQuestionText) {
        this.currentQuestionText = currentQuestionText;
    }

    public String getQuestionIntent() {
        return questionIntent;
    }

    public void setQuestionIntent(String questionIntent) {
        this.questionIntent = questionIntent;
    }

    public List<String> getExpectedPoints() {
        return expectedPoints;
    }

    public void setExpectedPoints(List<String> expectedPoints) {
        this.expectedPoints = expectedPoints;
    }

    public List<String> getCoveredPoints() {
        return coveredPoints;
    }

    public void setCoveredPoints(List<String> coveredPoints) {
        this.coveredPoints = coveredPoints;
    }

    public String getConversationHistory() {
        return conversationHistory;
    }

    public void setConversationHistory(String conversationHistory) {
        this.conversationHistory = conversationHistory;
    }

    public String getUserAnswer() {
        return userAnswer;
    }

    public void setUserAnswer(String userAnswer) {
        this.userAnswer = userAnswer;
    }

    public Integer getAttemptsOnCurrentQuestion() {
        return attemptsOnCurrentQuestion;
    }

    public void setAttemptsOnCurrentQuestion(Integer attemptsOnCurrentQuestion) {
        this.attemptsOnCurrentQuestion = attemptsOnCurrentQuestion;
    }

    public Integer getTotalQuestionsInLevel() {
        return totalQuestionsInLevel;
    }

    public void setTotalQuestionsInLevel(Integer totalQuestionsInLevel) {
        this.totalQuestionsInLevel = totalQuestionsInLevel;
    }
}

