package com.kernel.server.discuss.domain.dto.dify;

import java.util.HashMap;
import java.util.Map;

/**
 * 大纲生成工作流入参DTO
 * 
 * @author kernel
 */
public class DifyOutlineRequest {

    /** 主题标题（可选） */
    private String topicTitle;

    /** 题干材料（必填） */
    private String topicText;

    /** 学习目标（可选） */
    private String learningGoal;

    public DifyOutlineRequest() {
    }

    public DifyOutlineRequest(String topicTitle, String topicText, String learningGoal) {
        this.topicTitle = topicTitle;
        this.topicText = topicText;
        this.learningGoal = learningGoal;
    }

    /**
     * 转换为Dify工作流inputs格式
     */
    public Map<String, Object> toInputs() {
        Map<String, Object> inputs = new HashMap<>();
        inputs.put("topic_title", topicTitle != null ? topicTitle : "");
        inputs.put("topic_text", topicText);
        inputs.put("learning_goal", learningGoal != null ? learningGoal : "");
        return inputs;
    }

    // Getters and Setters

    public String getTopicTitle() {
        return topicTitle;
    }

    public void setTopicTitle(String topicTitle) {
        this.topicTitle = topicTitle;
    }

    public String getTopicText() {
        return topicText;
    }

    public void setTopicText(String topicText) {
        this.topicText = topicText;
    }

    public String getLearningGoal() {
        return learningGoal;
    }

    public void setLearningGoal(String learningGoal) {
        this.learningGoal = learningGoal;
    }
}

