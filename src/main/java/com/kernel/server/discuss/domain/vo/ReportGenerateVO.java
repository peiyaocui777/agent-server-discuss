package com.kernel.server.discuss.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * 报告生成返回（v3）
 *
 * @author kernel
 */
@Schema(description = "报告生成返回（v3）")
public class ReportGenerateVO {

    @Schema(description = "报告唯一标识")
    private String reportId;

    @Schema(description = "报告内容")
    private String reportContent;

    @Schema(description = "报告JSON")
    private String reportJson;

    @Schema(description = "综合得分")
    private BigDecimal overallScore;

    @Schema(description = "等级")
    private String gradeLevel;

    @Schema(description = "状态")
    private String status;

    public String getReportId() {
        return reportId;
    }

    public void setReportId(String reportId) {
        this.reportId = reportId;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

