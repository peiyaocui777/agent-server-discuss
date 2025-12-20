package com.kernel.server.discuss.domain.dto.ws;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.kernel.server.discuss.domain.dto.dify.Assessment;

/**
 * WebSocket完成消息的数据部分
 * 
 * @author kernel
 */
public class WsCompleteData {

    /** AI回复全文 */
    @JsonProperty("content")
    private String content;

    /** 状态信息 */
    @JsonProperty("state")
    private WsStateInfo state;

    /** 评估信息 */
    @JsonProperty("assessment")
    private Assessment assessment;

    public WsCompleteData() {
    }

    // Getters and Setters

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public WsStateInfo getState() {
        return state;
    }

    public void setState(WsStateInfo state) {
        this.state = state;
    }

    public Assessment getAssessment() {
        return assessment;
    }

    public void setAssessment(Assessment assessment) {
        this.assessment = assessment;
    }
}

