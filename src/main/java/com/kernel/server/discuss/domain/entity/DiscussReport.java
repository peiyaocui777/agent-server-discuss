package com.kernel.server.discuss.domain.entity;

import com.kernel.framework.core.application.domain.BaseEntity;

import java.io.Serial;
import java.math.BigDecimal;

/**
 * 评价报告实体（对应 evaluation_reports 表）
 * 
 * @author kernel
 */
public class DiscussReport extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 报告ID（DB: evaluation_reports.id） */
    private Long id;

    /** 报告唯一标识（DB: evaluation_reports.report_id） */
    private String reportId;

    /** 会话ID（DB: evaluation_reports.session_id） */
    private Long sessionId;

    /** 主题ID（DB: evaluation_reports.topic_id） */
    private Long topicId;

    /** 学生ID（DB: evaluation_reports.student_id） */
    private Long studentId;

    /** 报告内容（DB: evaluation_reports.report_content） */
    private String reportContent;

    /** 报告JSON（DB: evaluation_reports.report_json） */
    private String reportJson;

    /** 层级分数（DB: evaluation_reports.level_scores） */
    private String levelScores;

    /** 总轮次（DB: evaluation_reports.total_rounds） */
    private Integer totalRounds;

    /** 总节点数（DB: evaluation_reports.total_nodes） */
    private Integer totalNodes;

    /** 最大层级（DB: evaluation_reports.max_level） */
    private Integer maxLevel;

    /** 纠偏次数（DB: evaluation_reports.correction_count） */
    private Integer correctionCount;

    /** 跑题次数（DB: evaluation_reports.off_topic_count） */
    private Integer offTopicCount;

    /** 节点覆盖率（DB: evaluation_reports.node_coverage_rate） */
    private BigDecimal nodeCoverageRate;

    /** 综合得分（DB: evaluation_reports.overall_score） */
    private BigDecimal overallScore;

    /** 等级（DB: evaluation_reports.grade_level） */
    private String gradeLevel;

    /** 工作流运行ID（DB: evaluation_reports.workflow_run_id） */
    private String workflowRunId;

    /** 生成耗时（DB: evaluation_reports.generation_duration_ms） */
    private Long generationDurationMs;

    /** 状态（DB: evaluation_reports.status） */
    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReportId() {
        return reportId;
    }

    public void setReportId(String reportId) {
        this.reportId = reportId;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public Long getTopicId() {
        return topicId;
    }

    public void setTopicId(Long topicId) {
        this.topicId = topicId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getReportContent() {
        return reportContent;
    }

    public void setReportContent(String reportContent) {
        this.reportContent = reportContent;
    }

    public String getReportJson() {
        return reportJson;
    }

    public void setReportJson(String reportJson) {
        this.reportJson = reportJson;
    }

    public String getLevelScores() {
        return levelScores;
    }

    public void setLevelScores(String levelScores) {
        this.levelScores = levelScores;
    }

    public Integer getTotalRounds() {
        return totalRounds;
    }

    public void setTotalRounds(Integer totalRounds) {
        this.totalRounds = totalRounds;
    }

    public Integer getTotalNodes() {
        return totalNodes;
    }

    public void setTotalNodes(Integer totalNodes) {
        this.totalNodes = totalNodes;
    }

    public Integer getMaxLevel() {
        return maxLevel;
    }

    public void setMaxLevel(Integer maxLevel) {
        this.maxLevel = maxLevel;
    }

    public Integer getCorrectionCount() {
        return correctionCount;
    }

    public void setCorrectionCount(Integer correctionCount) {
        this.correctionCount = correctionCount;
    }

    public Integer getOffTopicCount() {
        return offTopicCount;
    }

    public void setOffTopicCount(Integer offTopicCount) {
        this.offTopicCount = offTopicCount;
    }

    public BigDecimal getNodeCoverageRate() {
        return nodeCoverageRate;
    }

    public void setNodeCoverageRate(BigDecimal nodeCoverageRate) {
        this.nodeCoverageRate = nodeCoverageRate;
    }

    public BigDecimal getOverallScore() {
        return overallScore;
    }

    public void setOverallScore(BigDecimal overallScore) {
        this.overallScore = overallScore;
    }

    public String getGradeLevel() {
        return gradeLevel;
    }

    public void setGradeLevel(String gradeLevel) {
        this.gradeLevel = gradeLevel;
    }

    public String getWorkflowRunId() {
        return workflowRunId;
    }

    public void setWorkflowRunId(String workflowRunId) {
        this.workflowRunId = workflowRunId;
    }

    public Long getGenerationDurationMs() {
        return generationDurationMs;
    }

    public void setGenerationDurationMs(Long generationDurationMs) {
        this.generationDurationMs = generationDurationMs;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
