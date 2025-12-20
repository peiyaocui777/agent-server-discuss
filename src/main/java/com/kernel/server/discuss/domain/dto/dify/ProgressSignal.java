package com.kernel.server.discuss.domain.dto.dify;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 推进信号DTO
 * 
 * @author kernel
 */
public class ProgressSignal {

    /** 是否可推进到下一问题 */
    @JsonProperty("can_advance_question")
    private Boolean canAdvanceQuestion;

    /** 是否可推进到下一层级 */
    @JsonProperty("can_advance_level")
    private Boolean canAdvanceLevel;

    /** 推进建议的置信度（0.0-1.0） */
    @JsonProperty("confidence")
    private Double confidence;

    public ProgressSignal() {
    }

    // Getters and Setters

    public Boolean getCanAdvanceQuestion() {
        return canAdvanceQuestion;
    }

    public void setCanAdvanceQuestion(Boolean canAdvanceQuestion) {
        this.canAdvanceQuestion = canAdvanceQuestion;
    }

    public Boolean getCanAdvanceLevel() {
        return canAdvanceLevel;
    }

    public void setCanAdvanceLevel(Boolean canAdvanceLevel) {
        this.canAdvanceLevel = canAdvanceLevel;
    }

    public Double getConfidence() {
        return confidence;
    }

    public void setConfidence(Double confidence) {
        this.confidence = confidence;
    }
}

