package com.kernel.server.discuss.domain.entity;

import com.kernel.framework.core.application.domain.BaseEntity;

import java.io.Serial;

/**
 * 讨论大纲实体（对应 outlines 表）
 * 
 * @author kernel
 */
public class DiscussOutline extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 大纲ID（DB: outlines.id） */
    private Long outlineId;

    /** 主题ID（DB: outlines.topic_id） */
    private Long topicId;

    /** 大纲JSON（DB: outlines.outline_json） */
    private String outlineJson;

    /** 节点总数（DB: outlines.total_nodes） */
    private Integer totalNodes;

    /** 总问题数（DB: outlines.total_questions） */
    private Integer totalQuestions;

    /** 框架schema（DB: outlines.framework_schema） */
    private String frameworkSchema;

    /** 工作流运行ID（DB: outlines.workflow_run_id） */
    private String workflowRunId;

    /** 生成耗时（DB: outlines.elapsed_time_ms） */
    private Long elapsedTimeMs;

    /** 验证错误（DB: outlines.validation_errors） */
    private String validationErrors;

    /** 状态（DB: outlines.status） */
    private String status;

    public Long getOutlineId() {
        return outlineId;
    }

    public void setOutlineId(Long outlineId) {
        this.outlineId = outlineId;
    }

    public Long getTopicId() {
        return topicId;
    }

    public void setTopicId(Long topicId) {
        this.topicId = topicId;
    }

    public String getOutlineJson() {
        return outlineJson;
    }

    public void setOutlineJson(String outlineJson) {
        this.outlineJson = outlineJson;
    }

    public Integer getTotalNodes() {
        return totalNodes;
    }

    public void setTotalNodes(Integer totalNodes) {
        this.totalNodes = totalNodes;
    }

    public Integer getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(Integer totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public String getFrameworkSchema() {
        return frameworkSchema;
    }

    public void setFrameworkSchema(String frameworkSchema) {
        this.frameworkSchema = frameworkSchema;
    }

    public String getWorkflowRunId() {
        return workflowRunId;
    }

    public void setWorkflowRunId(String workflowRunId) {
        this.workflowRunId = workflowRunId;
    }

    public Long getElapsedTimeMs() {
        return elapsedTimeMs;
    }

    public void setElapsedTimeMs(Long elapsedTimeMs) {
        this.elapsedTimeMs = elapsedTimeMs;
    }

    public String getValidationErrors() {
        return validationErrors;
    }

    public void setValidationErrors(String validationErrors) {
        this.validationErrors = validationErrors;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
