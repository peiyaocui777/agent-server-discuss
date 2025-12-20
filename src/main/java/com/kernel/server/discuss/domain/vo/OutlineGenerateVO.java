package com.kernel.server.discuss.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

/**
 * 大纲生成返回（v3）
 *
 * @author kernel
 */
@Schema(description = "大纲生成返回（v3）")
public class OutlineGenerateVO {

    @Schema(description = "大纲ID")
    private Long outlineId;

    @Schema(description = "状态（success/failed）")
    private String status;

    @Schema(description = "验证错误列表")
    private List<String> validationErrors;

    @Schema(description = "总层级数（固定为5）")
    private Integer totalLevels = 5;

    @Schema(description = "总问题数")
    private Integer totalQuestions;

    public OutlineGenerateVO() {
    }

    public OutlineGenerateVO(Long outlineId, String status, Integer totalQuestions) {
        this.outlineId = outlineId;
        this.status = status;
        this.totalQuestions = totalQuestions;
    }

    public Long getOutlineId() {
        return outlineId;
    }

    public void setOutlineId(Long outlineId) {
        this.outlineId = outlineId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<String> getValidationErrors() {
        return validationErrors;
    }

    public void setValidationErrors(List<String> validationErrors) {
        this.validationErrors = validationErrors;
    }

    public Integer getTotalLevels() {
        return totalLevels;
    }

    public void setTotalLevels(Integer totalLevels) {
        this.totalLevels = totalLevels;
    }

    public Integer getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(Integer totalQuestions) {
        this.totalQuestions = totalQuestions;
    }
}

