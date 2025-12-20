package com.kernel.server.discuss.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

/**
 * 大纲生成请求（v3）
 *
 * @author kernel
 */
@Schema(description = "大纲生成请求（v3）")
public class OutlineGenerateRequest {

    @Schema(description = "主题ID（必填）")
    @NotNull(message = "topicId 不能为空")
    private Long topicId;

    @Schema(description = "框架版本（固定 v3）")
    private String frameworkVersion = "v3";

    @Schema(description = "每级最少问题数（固定 3）")
    private Integer questionsPerLevelMin = 3;

    @Schema(description = "每级最多问题数（固定 6）")
    private Integer questionsPerLevelMax = 6;

    public Long getTopicId() {
        return topicId;
    }

    public void setTopicId(Long topicId) {
        this.topicId = topicId;
    }

    public String getFrameworkVersion() {
        return frameworkVersion;
    }

    public void setFrameworkVersion(String frameworkVersion) {
        this.frameworkVersion = frameworkVersion;
    }

    public Integer getQuestionsPerLevelMin() {
        return questionsPerLevelMin;
    }

    public void setQuestionsPerLevelMin(Integer questionsPerLevelMin) {
        this.questionsPerLevelMin = questionsPerLevelMin;
    }

    public Integer getQuestionsPerLevelMax() {
        return questionsPerLevelMax;
    }

    public void setQuestionsPerLevelMax(Integer questionsPerLevelMax) {
        this.questionsPerLevelMax = questionsPerLevelMax;
    }
}

