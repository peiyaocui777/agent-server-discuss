package com.kernel.server.discuss.domain.dto.dify;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * 评估结果DTO
 * 
 * @author kernel
 */
public class Assessment {

    /** 相关性：on-topic|partial|off-topic|first-turn */
    @JsonProperty("relevance")
    private String relevance;

    /** 质量评分（0-100） */
    @JsonProperty("quality_score")
    private Integer qualityScore;

    /** 分项评分 */
    @JsonProperty("score_breakdown")
    private ScoreBreakdown scoreBreakdown;

    /** 本轮覆盖的要点 */
    @JsonProperty("covered_points")
    private List<String> coveredPoints;

    /** 仍未覆盖的要点 */
    @JsonProperty("missing_points")
    private List<String> missingPoints;

    /** 建议动作：continue|correct|deepen */
    @JsonProperty("suggested_action")
    private String suggestedAction;

    public Assessment() {
    }

    // Getters and Setters

    public String getRelevance() {
        return relevance;
    }

    public void setRelevance(String relevance) {
        this.relevance = relevance;
    }

    public Integer getQualityScore() {
        return qualityScore;
    }

    public void setQualityScore(Integer qualityScore) {
        this.qualityScore = qualityScore;
    }

    public ScoreBreakdown getScoreBreakdown() {
        return scoreBreakdown;
    }

    public void setScoreBreakdown(ScoreBreakdown scoreBreakdown) {
        this.scoreBreakdown = scoreBreakdown;
    }

    public List<String> getCoveredPoints() {
        return coveredPoints;
    }

    public void setCoveredPoints(List<String> coveredPoints) {
        this.coveredPoints = coveredPoints;
    }

    public List<String> getMissingPoints() {
        return missingPoints;
    }

    public void setMissingPoints(List<String> missingPoints) {
        this.missingPoints = missingPoints;
    }

    public String getSuggestedAction() {
        return suggestedAction;
    }

    public void setSuggestedAction(String suggestedAction) {
        this.suggestedAction = suggestedAction;
    }
}

