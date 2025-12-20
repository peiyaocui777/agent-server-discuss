package com.kernel.server.discuss.domain.dto.ws;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * WebSocket状态信息DTO
 * 
 * @author kernel
 */
public class WsStateInfo {

    /** 当前层级 */
    @JsonProperty("currentLevel")
    private Integer currentLevel;

    /** 当前问题序号 */
    @JsonProperty("currentQuestionIndex")
    private Integer currentQuestionIndex;

    /** 是否推进了 */
    @JsonProperty("advanced")
    private Boolean advanced;

    /** 推进类型：stay|next_question|next_level|finish */
    @JsonProperty("advanceType")
    private String advanceType;

    public WsStateInfo() {
    }

    // Getters and Setters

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

    public Boolean getAdvanced() {
        return advanced;
    }

    public void setAdvanced(Boolean advanced) {
        this.advanced = advanced;
    }

    public String getAdvanceType() {
        return advanceType;
    }

    public void setAdvanceType(String advanceType) {
        this.advanceType = advanceType;
    }
}

