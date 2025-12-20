package com.kernel.server.discuss.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 主题创建请求（v3）
 *
 * @author kernel
 */
@Schema(description = "主题创建请求（v3）")
public class TopicCreateRequest {

    @Schema(description = "主题名称")
    @NotBlank(message = "topicName 不能为空")
    @Size(max = 200, message = "topicName 长度不能超过 200")
    private String topicName;

    @Schema(description = "学习目标（数据库为 NOT NULL，未传则按空串处理）")
    private String learningGoal;

    @Schema(description = "题干/材料正文（v3 必填）")
    @NotBlank(message = "topicText 不能为空")
    private String topicText;

    @Schema(description = "状态（draft/published，可选，默认 draft）")
    private String status;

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


