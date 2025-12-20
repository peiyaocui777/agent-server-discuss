package com.kernel.server.discuss.client;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kernel.server.discuss.domain.dto.dify.Assessment;
import com.kernel.server.discuss.domain.dto.dify.DifyDiscussionResponse;
import com.kernel.server.discuss.domain.dto.dify.ProgressSignal;
import com.kernel.server.discuss.domain.dto.dify.ScoreBreakdown;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Dify流式响应处理器
 * 负责解析工作流输出，分离对话文本和分析JSON
 * 
 * @author kernel
 */
@Component
public class DifyStreamHandler {

    private static final Logger log = LoggerFactory.getLogger(DifyStreamHandler.class);

    /** 分隔符 */
    public static final String SEPARATOR = "---ANALYSIS_JSON---";

    private final ObjectMapper objectMapper;

    public DifyStreamHandler() {
        this.objectMapper = new ObjectMapper();
    }

    /**
     * 解析工作流完整输出，分离对话文本和分析JSON
     * 
     * @param rawOutput 原始输出（包含ai_response + 分隔符 + JSON）
     * @return 解析后的响应对象
     */
    public DifyDiscussionResponse parse(String rawOutput) {
        DifyDiscussionResponse response = new DifyDiscussionResponse();

        if (rawOutput == null || rawOutput.isEmpty()) {
            response.setAiResponse("");
            response.setStatus("failed");
            response.setError("空输出");
            return response;
        }

        int separatorIndex = rawOutput.indexOf(SEPARATOR);

        if (separatorIndex > 0) {
            // 分隔符前：对话文本
            String aiResponse = rawOutput.substring(0, separatorIndex).trim();
            response.setAiResponse(aiResponse);

            // 分隔符后：JSON
            String jsonPart = rawOutput.substring(separatorIndex + SEPARATOR.length()).trim();
            parseAnalysisJson(jsonPart, response);
        } else {
            // 没有分隔符，整体作为文本（可能是首轮或格式错误）
            response.setAiResponse(rawOutput.trim());
            response.setStatus("success");
            
            // 设置默认的评估和信号
            response.setAssessment(createDefaultAssessment());
            response.setProgressSignal(createDefaultProgressSignal());
        }

        return response;
    }

    /**
     * 解析分析JSON部分
     */
    private void parseAnalysisJson(String jsonPart, DifyDiscussionResponse response) {
        if (jsonPart == null || jsonPart.isEmpty()) {
            response.setStatus("failed");
            response.setError("分析JSON为空");
            return;
        }

        try {
            JsonNode root = objectMapper.readTree(jsonPart);

            // 解析assessment
            if (root.has("assessment")) {
                Assessment assessment = parseAssessment(root.get("assessment"));
                response.setAssessment(assessment);
            } else {
                response.setAssessment(createDefaultAssessment());
            }

            // 解析progress_signal
            if (root.has("progress_signal")) {
                ProgressSignal signal = parseProgressSignal(root.get("progress_signal"));
                response.setProgressSignal(signal);
            } else {
                response.setProgressSignal(createDefaultProgressSignal());
            }

            // 解析status
            response.setStatus(root.path("status").asText("success"));

        } catch (JsonProcessingException e) {
            log.error("[DifyStreamHandler] JSON解析失败: {}", jsonPart, e);
            response.setStatus("failed");
            response.setError("JSON解析失败: " + e.getMessage());
            response.setAssessment(createDefaultAssessment());
            response.setProgressSignal(createDefaultProgressSignal());
        }
    }

    /**
     * 解析Assessment对象
     */
    private Assessment parseAssessment(JsonNode node) {
        Assessment assessment = new Assessment();
        assessment.setRelevance(node.path("relevance").asText("partial"));
        assessment.setQualityScore(node.path("quality_score").asInt(0));
        assessment.setSuggestedAction(node.path("suggested_action").asText("continue"));

        // 解析score_breakdown
        if (node.has("score_breakdown")) {
            JsonNode sbNode = node.get("score_breakdown");
            ScoreBreakdown sb = new ScoreBreakdown();
            sb.setConceptCoverage(sbNode.path("concept_coverage").asInt(0));
            sb.setLogic(sbNode.path("logic").asInt(0));
            sb.setExamples(sbNode.path("examples").asInt(0));
            sb.setDepth(sbNode.path("depth").asInt(0));
            sb.setClarity(sbNode.path("clarity").asInt(0));
            assessment.setScoreBreakdown(sb);
        }

        // 解析covered_points
        if (node.has("covered_points") && node.get("covered_points").isArray()) {
            List<String> coveredPoints = new ArrayList<>();
            for (JsonNode point : node.get("covered_points")) {
                coveredPoints.add(point.asText());
            }
            assessment.setCoveredPoints(coveredPoints);
        } else {
            assessment.setCoveredPoints(new ArrayList<>());
        }

        // 解析missing_points
        if (node.has("missing_points") && node.get("missing_points").isArray()) {
            List<String> missingPoints = new ArrayList<>();
            for (JsonNode point : node.get("missing_points")) {
                missingPoints.add(point.asText());
            }
            assessment.setMissingPoints(missingPoints);
        } else {
            assessment.setMissingPoints(new ArrayList<>());
        }

        return assessment;
    }

    /**
     * 解析ProgressSignal对象
     */
    private ProgressSignal parseProgressSignal(JsonNode node) {
        ProgressSignal signal = new ProgressSignal();
        signal.setCanAdvanceQuestion(node.path("can_advance_question").asBoolean(false));
        signal.setCanAdvanceLevel(node.path("can_advance_level").asBoolean(false));
        signal.setConfidence(node.path("confidence").asDouble(0.0));
        return signal;
    }

    /**
     * 创建默认Assessment（首轮或解析失败时使用）
     */
    private Assessment createDefaultAssessment() {
        Assessment assessment = new Assessment();
        assessment.setRelevance("first-turn");
        assessment.setQualityScore(0);
        assessment.setSuggestedAction("continue");
        assessment.setCoveredPoints(new ArrayList<>());
        assessment.setMissingPoints(new ArrayList<>());

        ScoreBreakdown sb = new ScoreBreakdown();
        sb.setConceptCoverage(0);
        sb.setLogic(0);
        sb.setExamples(0);
        sb.setDepth(0);
        sb.setClarity(0);
        assessment.setScoreBreakdown(sb);

        return assessment;
    }

    /**
     * 创建默认ProgressSignal
     */
    private ProgressSignal createDefaultProgressSignal() {
        ProgressSignal signal = new ProgressSignal();
        signal.setCanAdvanceQuestion(false);
        signal.setCanAdvanceLevel(false);
        signal.setConfidence(0.0);
        return signal;
    }

    /**
     * 流式解析：判断是否还在分隔符之前
     * 用于流式输出时判断是否应该继续推送文本给前端
     * 
     * @param accumulated 已累积的文本
     * @return true表示还在分隔符之前，应继续推送
     */
    public boolean isBeforeSeparator(String accumulated) {
        return !accumulated.contains(SEPARATOR);
    }

    /**
     * 从累积文本中提取分隔符之前的内容（用于流式推送）
     * 
     * @param accumulated 已累积的文本
     * @return 分隔符之前的文本
     */
    public String extractBeforeSeparator(String accumulated) {
        int idx = accumulated.indexOf(SEPARATOR);
        if (idx > 0) {
            return accumulated.substring(0, idx);
        }
        return accumulated;
    }
}
