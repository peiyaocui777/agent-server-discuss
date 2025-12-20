package com.kernel.server.discuss.domain.dto.dify;

/**
 * 引导讨论工作流出参DTO
 * 
 * @author kernel
 */
public class DifyDiscussionResponse {

    /** AI引导话术（分隔符前的文本） */
    private String aiResponse;

    /** 评估结果（分隔符后的JSON） */
    private Assessment assessment;

    /** 推进信号 */
    private ProgressSignal progressSignal;

    /** 状态：success|failed */
    private String status;

    /** 错误信息（status=failed时） */
    private String error;

    public DifyDiscussionResponse() {
    }

    // Getters and Setters

    public String getAiResponse() {
        return aiResponse;
    }

    public void setAiResponse(String aiResponse) {
        this.aiResponse = aiResponse;
    }

    public Assessment getAssessment() {
        return assessment;
    }

    public void setAssessment(Assessment assessment) {
        this.assessment = assessment;
    }

    public ProgressSignal getProgressSignal() {
        return progressSignal;
    }

    public void setProgressSignal(ProgressSignal progressSignal) {
        this.progressSignal = progressSignal;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}

