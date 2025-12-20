package com.kernel.server.discuss.domain.dto.dify;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 评分分项明细
 * 
 * @author kernel
 */
public class ScoreBreakdown {

    /** 概念覆盖分（0-30） */
    @JsonProperty("concept_coverage")
    private Integer conceptCoverage;

    /** 逻辑完整分（0-25） */
    @JsonProperty("logic")
    private Integer logic;

    /** 举例说明分（0-20） */
    @JsonProperty("examples")
    private Integer examples;

    /** 理解深度分（0-15） */
    @JsonProperty("depth")
    private Integer depth;

    /** 表达清晰分（0-10） */
    @JsonProperty("clarity")
    private Integer clarity;

    public ScoreBreakdown() {
    }

    // Getters and Setters

    public Integer getConceptCoverage() {
        return conceptCoverage;
    }

    public void setConceptCoverage(Integer conceptCoverage) {
        this.conceptCoverage = conceptCoverage;
    }

    public Integer getLogic() {
        return logic;
    }

    public void setLogic(Integer logic) {
        this.logic = logic;
    }

    public Integer getExamples() {
        return examples;
    }

    public void setExamples(Integer examples) {
        this.examples = examples;
    }

    public Integer getDepth() {
        return depth;
    }

    public void setDepth(Integer depth) {
        this.depth = depth;
    }

    public Integer getClarity() {
        return clarity;
    }

    public void setClarity(Integer clarity) {
        this.clarity = clarity;
    }
}

