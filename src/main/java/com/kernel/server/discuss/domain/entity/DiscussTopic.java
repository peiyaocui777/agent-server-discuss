package com.kernel.server.discuss.domain.entity;

import com.kernel.framework.core.application.domain.BaseEntity;

import java.io.Serial;

/**
 * 讨论主题实体
 * 
 * @author kernel
 */
public class DiscussTopic extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主题ID（DB: topics.id） */
    private Long topicId;

    /** 主题名称（DB: topics.topic_name） */
    private String topicName;

    /** 学习目标（DB: topics.learning_goal） */
    private String learningGoal;

    /** 教师ID（DB: topics.teacher_id） */
    private Long teacherId;

    /** 状态（DB: topics.status；draft/published） */
    private String status;

    /** 题干/材料正文（DB: topics.topic_text；v3 必填） */
    private String topicText;

    /** 来源类型（DB: topics.source_type；默认 doc_text） */
    private String sourceType;

    /** 框架版本（DB: topics.framework_version；默认 v3） */
    private String frameworkVersion;

    public Long getTopicId() {
        return topicId;
    }

    public void setTopicId(Long topicId) {
        this.topicId = topicId;
    }

    public String getTopicName() {
        return topicName;
    }

    public void setTopicName(String topicName) {
        this.topicName = topicName;
    }

    public String getLearningGoal() {
        return learningGoal;
    }

    public void setLearningGoal(String learningGoal) {
        this.learningGoal = learningGoal;
    }

    public Long getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Long teacherId) {
        this.teacherId = teacherId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTopicText() {
        return topicText;
    }

    public void setTopicText(String topicText) {
        this.topicText = topicText;
    }

    public String getSourceType() {
        return sourceType;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType;
    }

    public String getFrameworkVersion() {
        return frameworkVersion;
    }

    public void setFrameworkVersion(String frameworkVersion) {
        this.frameworkVersion = frameworkVersion;
    }
}
