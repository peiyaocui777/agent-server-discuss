package com.kernel.server.discuss.domain.entity;

import com.kernel.framework.core.application.domain.BaseEntity;

import java.io.Serial;

/**
 * 对话轮次实体（对应 conversation_turns 表）
 * 
 * @author kernel
 */
public class ConversationTurn extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 轮次ID（DB: conversation_turns.id） */
    private Long turnId;

    /** 会话ID（DB: conversation_turns.session_id） */
    private Long sessionId;

    /** 轮次编号（DB: conversation_turns.round_number） */
    private Integer roundNumber;

    /** 节点ID（DB: conversation_turns.node_id） */
    private String nodeId;

    /** 节点标题（DB: conversation_turns.node_title） */
    private String nodeTitle;

    /** 节点层级（DB: conversation_turns.node_level） */
    private Integer nodeLevel;

    /** 层级（v3新增，DB: conversation_turns.level） */
    private Integer level;

    /** 问题索引（v3新增，DB: conversation_turns.question_index） */
    private Integer questionIndex;

    /** 问题文本（v3新增，DB: conversation_turns.question_text） */
    private String questionText;

    /** 期望要点（v3新增，DB: conversation_turns.expected_points） */
    private String expectedPoints;

    /** AI问题（DB: conversation_turns.ai_question） */
    private String aiQuestion;

    /** 用户回答（DB: conversation_turns.user_answer） */
    private String userAnswer;

    /** 相关性（DB: conversation_turns.relevance） */
    private String relevance;

    /** 质量评分（DB: conversation_turns.quality_score） */
    private Integer qualityScore;

    /** 概念覆盖（DB: conversation_turns.concepts_covered） */
    private String conceptsCovered;

    /** 评估JSON（v3新增，DB: conversation_turns.assessment_json） */
    private String assessmentJson;

    /** 缺失要点（v3新增，DB: conversation_turns.missing_points） */
    private String missingPoints;

    /** 建议动作（DB: conversation_turns.suggested_action） */
    private String suggestedAction;

    /** 推进类型（v3新增，DB: conversation_turns.advance_type） */
    private String advanceType;

    /** 推进前状态（v3新增，DB: conversation_turns.state_before） */
    private String stateBefore;

    /** 推进后状态（v3新增，DB: conversation_turns.state_after） */
    private String stateAfter;

    /** AI回复（DB: conversation_turns.ai_response） */
    private String aiResponse;

    public Long getTurnId() {
        return turnId;
    }

    public void setTurnId(Long turnId) {
        this.turnId = turnId;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public Integer getRoundNumber() {
        return roundNumber;
    }

    public void setRoundNumber(Integer roundNumber) {
        this.roundNumber = roundNumber;
    }

    public String getNodeId() {
        return nodeId;
    }

    public void setNodeId(String nodeId) {
        this.nodeId = nodeId;
    }

    public String getNodeTitle() {
        return nodeTitle;
    }

    public void setNodeTitle(String nodeTitle) {
        this.nodeTitle = nodeTitle;
    }

    public Integer getNodeLevel() {
        return nodeLevel;
    }

    public void setNodeLevel(Integer nodeLevel) {
        this.nodeLevel = nodeLevel;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public Integer getQuestionIndex() {
        return questionIndex;
    }

    public void setQuestionIndex(Integer questionIndex) {
        this.questionIndex = questionIndex;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public String getExpectedPoints() {
        return expectedPoints;
    }

    public void setExpectedPoints(String expectedPoints) {
        this.expectedPoints = expectedPoints;
    }

    public String getAiQuestion() {
        return aiQuestion;
    }

    public void setAiQuestion(String aiQuestion) {
        this.aiQuestion = aiQuestion;
    }

    public String getUserAnswer() {
        return userAnswer;
    }

    public void setUserAnswer(String userAnswer) {
        this.userAnswer = userAnswer;
    }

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

    public String getConceptsCovered() {
        return conceptsCovered;
    }

    public void setConceptsCovered(String conceptsCovered) {
        this.conceptsCovered = conceptsCovered;
    }

    public String getAssessmentJson() {
        return assessmentJson;
    }

    public void setAssessmentJson(String assessmentJson) {
        this.assessmentJson = assessmentJson;
    }

    public String getMissingPoints() {
        return missingPoints;
    }

    public void setMissingPoints(String missingPoints) {
        this.missingPoints = missingPoints;
    }

    public String getSuggestedAction() {
        return suggestedAction;
    }

    public void setSuggestedAction(String suggestedAction) {
        this.suggestedAction = suggestedAction;
    }

    public String getAdvanceType() {
        return advanceType;
    }

    public void setAdvanceType(String advanceType) {
        this.advanceType = advanceType;
    }

    public String getStateBefore() {
        return stateBefore;
    }

    public void setStateBefore(String stateBefore) {
        this.stateBefore = stateBefore;
    }

    public String getStateAfter() {
        return stateAfter;
    }

    public void setStateAfter(String stateAfter) {
        this.stateAfter = stateAfter;
    }

    public String getAiResponse() {
        return aiResponse;
    }

    public void setAiResponse(String aiResponse) {
        this.aiResponse = aiResponse;
    }
}

