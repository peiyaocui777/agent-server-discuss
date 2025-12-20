package com.kernel.server.discuss.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 对话响应（v3）
 * 
 * @author kernel
 */
@Schema(description = "对话响应（v3）")
public class ChatResponse {

    @Schema(description = "AI回复内容")
    private String content;

    @Schema(description = "是否需要引导")
    private Boolean needGuide;

    @Schema(description = "当前理解程度(0-100)")
    private Integer comprehension;

    @Schema(description = "状态信息（JSON）")
    private String state;

    @Schema(description = "评估信息（JSON）")
    private String assessment;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Boolean getNeedGuide() {
        return needGuide;
    }

    public void setNeedGuide(Boolean needGuide) {
        this.needGuide = needGuide;
    }

    public Integer getComprehension() {
        return comprehension;
    }

    public void setComprehension(Integer comprehension) {
        this.comprehension = comprehension;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getAssessment() {
        return assessment;
    }

    public void setAssessment(String assessment) {
        this.assessment = assessment;
    }
}
