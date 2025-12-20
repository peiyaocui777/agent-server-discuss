package com.kernel.server.discuss.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 主题修改请求（v3）
 *
 * @author kernel
 */
@Schema(description = "主题修改请求（v3）")
public class TopicUpdateRequest {

    @Schema(description = "主题ID（必填）")
    @NotNull(message = "topicId 不能为空")
    private Long topicId;

    @Schema(description = "主题名称")
    @Size(max = 200, message = "topicName 长度不能超过 200")
    private String topicName;

    @Schema(description = "学习目标")
    private String learningGoal;

    @Schema(description = "题干/材料正文")
    private String topicText;

    @Schema(description = "状态（draft/published）")
    private String status;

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

    public String getTopicText() {
        return topicText;
    }

    public void setTopicText(String topicText) {
        this.topicText = topicText;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

