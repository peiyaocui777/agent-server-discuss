package com.kernel.server.discuss.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kernel.framework.core.application.domain.JsonResult;
import com.kernel.framework.redis.service.RedisUtils;
import com.kernel.framework.utils.StrUtils;
import com.kernel.server.discuss.client.DifyClient;
import com.kernel.server.discuss.client.DifyStreamHandler;
import com.kernel.server.discuss.config.DifyConfig;
import com.kernel.server.discuss.constants.DiscussCacheConstants;
import com.kernel.server.discuss.domain.dto.ChatRequest;
import com.kernel.server.discuss.domain.dto.ChatResponse;
import com.kernel.server.discuss.domain.dto.dify.DifyDiscussionRequest;
import com.kernel.server.discuss.domain.dto.dify.DifyDiscussionResponse;
import com.kernel.server.discuss.domain.entity.ConversationTurn;
import com.kernel.server.discuss.domain.entity.DiscussSession;
import com.kernel.server.discuss.domain.entity.OutlineQuestion;
import com.kernel.server.discuss.mapper.ConversationTurnMapper;
import com.kernel.server.discuss.mapper.DiscussSessionMapper;
import com.kernel.server.discuss.service.IChatService;
import com.kernel.server.discuss.service.IOutlineQuestionService;
import com.kernel.server.discuss.utils.DiscussLockUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * 对话服务实现（v3）
 * 支持Dify工作流调用和流式输出
 * 
 * @author kernel
 */
@Service
public class ChatServiceImpl implements IChatService {

    private static final Logger log = LoggerFactory.getLogger(ChatServiceImpl.class);

    @Autowired
    private DiscussSessionMapper sessionMapper;

    @Autowired
    private ConversationTurnMapper turnMapper;

    @Autowired
    private DifyClient difyClient;

    @Autowired
    private DifyStreamHandler streamHandler;

    @Autowired
    private IOutlineQuestionService questionService;

    @Autowired
    private DifyConfig difyConfig;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public JsonResult<ChatResponse> sendMessage(ChatRequest request) {
        if (request == null || StrUtils.isEmpty(request.getSessionKey())) {
            return JsonResult.error(40001, "缺少必填参数 sessionKey");
        }
        if (StrUtils.isEmpty(request.getMessage())) {
            return JsonResult.error(40001, "缺少必填参数 message");
        }

        // 查询会话
        DiscussSession session = sessionMapper.selectSessionBySessionKey(request.getSessionKey());
        if (session == null) {
            return JsonResult.error(40401, "会话不存在");
        }

        // 检查会话状态
        if (!"active".equals(session.getStatus())) {
            return JsonResult.error(40901, "会话已结束，不可继续对话");
        }

        // 使用分布式锁保护会话更新操作
        return DiscussLockUtils.executeWithSessionLock(request.getSessionKey(), () -> {
            try {
                // 获取当前问题信息
                OutlineQuestion question = questionService.getQuestion(
                        session.getOutlineId(),
                        session.getCurrentLevel(),
                        session.getCurrentQuestionIndex()
                );

                if (question == null) {
                    return JsonResult.error(40402, "当前问题不存在");
                }

                // 构造Dify工作流入参
                DifyDiscussionRequest difyRequest = buildDifyRequest(session, question, request.getMessage());

                // 调用Dify引导讨论工作流（阻塞模式）
                String rawOutput = difyClient.runWorkflowBlocking(
                        difyRequest.toInputs(),
                        "user-" + session.getStudentId(),
                        difyConfig.getDiscussApiKey()
                );

                // 解析响应
                DifyDiscussionResponse difyResponse = streamHandler.parse(rawOutput);

                // 处理状态机推进
                AdvanceResult advanceResult = processAdvance(session, difyResponse);

                // 保存对话轮次
                saveConversationTurn(session, request.getMessage(), difyResponse, advanceResult);

                // 构建响应
                ChatResponse response = buildChatResponse(session, difyResponse, advanceResult);
                return JsonResult.success(response);

            } catch (Exception e) {
                log.error("[ChatService] 消息处理失败: sessionKey={}", request.getSessionKey(), e);
                return JsonResult.error(50001, "处理失败: " + e.getMessage());
            }
        });
    }

    @Override
    public void sendMessageStreaming(
            String sessionKey,
            String message,
            Consumer<String> chunkCallback,
            Consumer<DifyDiscussionResponse> completeCallback) {

        // 查询会话
        DiscussSession session = sessionMapper.selectSessionBySessionKey(sessionKey);
        if (session == null) {
            log.error("[ChatService] 会话不存在: sessionKey={}", sessionKey);
            DifyDiscussionResponse errorResponse = new DifyDiscussionResponse();
            errorResponse.setStatus("failed");
            errorResponse.setError("会话不存在");
            completeCallback.accept(errorResponse);
            return;
        }

        // 检查会话状态
        if (!"active".equals(session.getStatus())) {
            log.warn("[ChatService] 会话已结束: sessionKey={}", sessionKey);
            DifyDiscussionResponse errorResponse = new DifyDiscussionResponse();
            errorResponse.setStatus("failed");
            errorResponse.setError("会话已结束");
            completeCallback.accept(errorResponse);
            return;
        }

        try {
            // 获取当前问题信息
            OutlineQuestion question = questionService.getQuestion(
                    session.getOutlineId(),
                    session.getCurrentLevel(),
                    session.getCurrentQuestionIndex()
            );

            if (question == null) {
                log.error("[ChatService] 当前问题不存在: outlineId={}, level={}, questionIndex={}",
                        session.getOutlineId(), session.getCurrentLevel(), session.getCurrentQuestionIndex());
                DifyDiscussionResponse errorResponse = new DifyDiscussionResponse();
                errorResponse.setStatus("failed");
                errorResponse.setError("当前问题不存在");
                completeCallback.accept(errorResponse);
                return;
            }

            // 构造Dify工作流入参
            DifyDiscussionRequest difyRequest = buildDifyRequest(session, question, message);

            // 流式调用变量
            StringBuilder accumulated = new StringBuilder();

            // 调用Dify引导讨论工作流（流式模式）
            difyClient.runDiscussWorkflowStreaming(
                    difyRequest.toInputs(),
                    "user-" + session.getStudentId(),
                    chunk -> {
                        accumulated.append(chunk);
                        // 分隔符前的内容实时推送
                        if (streamHandler.isBeforeSeparator(accumulated.toString())) {
                            chunkCallback.accept(chunk);
                        }
                    }
            ).subscribe(
                    fullOutput -> {
                        // 解析完整响应
                        DifyDiscussionResponse difyResponse = streamHandler.parse(fullOutput);

                        // 处理状态机推进
                        AdvanceResult advanceResult = processAdvance(session, difyResponse);

                        // 保存对话轮次
                        saveConversationTurn(session, message, difyResponse, advanceResult);

                        // 回调完成
                        completeCallback.accept(difyResponse);
                    },
                    error -> {
                        log.error("[ChatService] 流式调用失败: sessionKey={}", sessionKey, error);
                        DifyDiscussionResponse errorResponse = new DifyDiscussionResponse();
                        errorResponse.setStatus("failed");
                        errorResponse.setError("流式调用失败: " + error.getMessage());
                        completeCallback.accept(errorResponse);
                    }
            );

        } catch (Exception e) {
            log.error("[ChatService] 流式消息处理失败: sessionKey={}", sessionKey, e);
            DifyDiscussionResponse errorResponse = new DifyDiscussionResponse();
            errorResponse.setStatus("failed");
            errorResponse.setError("处理失败: " + e.getMessage());
            completeCallback.accept(errorResponse);
        }
    }

    @Override
    public List<ConversationTurn> getChatHistory(String sessionKey) {
        return turnMapper.selectTurnsBySessionIdStr(sessionKey);
    }

    /**
     * 构造Dify工作流入参
     */
    private DifyDiscussionRequest buildDifyRequest(DiscussSession session, OutlineQuestion question, String userMessage) {
        DifyDiscussionRequest request = new DifyDiscussionRequest();
        request.setCurrentLevel(session.getCurrentLevel());
        request.setLevelName(question.getLevelName());
        request.setLevelGoal(question.getLevelGoal());
        request.setCurrentQuestionIndex(session.getCurrentQuestionIndex());
        request.setCurrentQuestionText(question.getQuestionText());
        request.setQuestionIntent(question.getQuestionIntent());
        request.setExpectedPoints(question.getExpectedPoints());
        request.setCoveredPoints(getSessionCoveredPoints(session));
        request.setConversationHistory(buildConversationHistory(session));
        request.setUserAnswer(userMessage);
        request.setAttemptsOnCurrentQuestion(session.getAttemptsOnCurrentQuestion() + 1);
        request.setTotalQuestionsInLevel(question.getTotalQuestionsInLevel());
        return request;
    }

    /**
     * 获取会话已覆盖要点
     */
    private List<String> getSessionCoveredPoints(DiscussSession session) {
        if (session.getCoveredPoints() == null || session.getCoveredPoints().isEmpty()) {
            return new ArrayList<>();
        }
        try {
            return objectMapper.readValue(session.getCoveredPoints(), 
                    objectMapper.getTypeFactory().constructCollectionType(List.class, String.class));
        } catch (JsonProcessingException e) {
            log.warn("[ChatService] 解析coveredPoints失败: {}", session.getCoveredPoints());
            return new ArrayList<>();
        }
    }

    /**
     * 构造对话历史
     */
    private String buildConversationHistory(DiscussSession session) {
        List<ConversationTurn> recentTurns = turnMapper.selectRecentTurns(session.getSessionId(), 6);
        if (recentTurns == null || recentTurns.isEmpty()) {
            return "";
        }

        StringBuilder history = new StringBuilder();
        for (ConversationTurn turn : recentTurns) {
            if (turn.getAiQuestion() != null) {
                history.append("AI: ").append(turn.getAiQuestion()).append("\n");
            }
            if (turn.getAiResponse() != null) {
                history.append("AI: ").append(turn.getAiResponse()).append("\n");
            }
            if (turn.getUserAnswer() != null) {
                history.append("学生: ").append(turn.getUserAnswer()).append("\n");
            }
        }
        return history.toString();
    }

    /**
     * 处理状态机推进
     */
    private AdvanceResult processAdvance(DiscussSession session, DifyDiscussionResponse response) {
        AdvanceResult result = new AdvanceResult();
        result.advanceType = "stay";
        result.newLevel = session.getCurrentLevel();
        result.newQuestionIndex = session.getCurrentQuestionIndex();
        result.advanced = false;

        if (response.getProgressSignal() == null) {
            return result;
        }

        // 获取当前层级的问题总数
        Integer totalQuestions = questionService.getQuestionCountByLevel(
                session.getOutlineId(), session.getCurrentLevel());

        if (Boolean.TRUE.equals(response.getProgressSignal().getCanAdvanceLevel())) {
            // 可以推进到下一层级
            if (session.getCurrentLevel() < 5) {
                result.advanceType = "next_level";
                result.newLevel = session.getCurrentLevel() + 1;
                result.newQuestionIndex = 1;
                result.advanced = true;
            } else {
                // 已是最后一层，标记完成
                result.advanceType = "finish";
                result.advanced = true;
            }
        } else if (Boolean.TRUE.equals(response.getProgressSignal().getCanAdvanceQuestion())) {
            // 可以推进到下一问题
            if (session.getCurrentQuestionIndex() < totalQuestions) {
                result.advanceType = "next_question";
                result.newQuestionIndex = session.getCurrentQuestionIndex() + 1;
                result.advanced = true;
            } else {
                // 当前层级最后一题完成，推进到下一层
                if (session.getCurrentLevel() < 5) {
                    result.advanceType = "next_level";
                    result.newLevel = session.getCurrentLevel() + 1;
                    result.newQuestionIndex = 1;
                    result.advanced = true;
                } else {
                    result.advanceType = "finish";
                    result.advanced = true;
                }
            }
        }

        // 更新会话状态
        if (result.advanced) {
            DiscussSession updateSession = new DiscussSession();
            updateSession.setSessionId(session.getSessionId());
            updateSession.setCurrentLevel(result.newLevel);
            updateSession.setCurrentQuestionIndex(result.newQuestionIndex);
            updateSession.setAttemptsOnCurrentQuestion(0);
            if ("finish".equals(result.advanceType)) {
                updateSession.setStatus("completed");
            }
            sessionMapper.updateSession(updateSession);
        } else {
            // 增加尝试次数
            DiscussSession updateSession = new DiscussSession();
            updateSession.setSessionId(session.getSessionId());
            updateSession.setAttemptsOnCurrentQuestion(session.getAttemptsOnCurrentQuestion() + 1);
            sessionMapper.updateSession(updateSession);
        }

        // 更新已覆盖要点
        if (response.getAssessment() != null && response.getAssessment().getCoveredPoints() != null) {
            updateCoveredPoints(session, response.getAssessment().getCoveredPoints());
        }

        // 清除会话缓存，确保下次获取最新数据
        clearSessionCache(session.getSessionKey());

        return result;
    }

    /**
     * 清除会话缓存
     */
    private void clearSessionCache(String sessionKey) {
        if (sessionKey == null || sessionKey.isEmpty()) {
            return;
        }
        RedisUtils.deleteObject(DiscussCacheConstants.SESSION_KEY + sessionKey);
        log.debug("[ChatService] 会话缓存已清除: sessionKey={}", sessionKey);
    }

    /**
     * 更新已覆盖要点
     */
    private void updateCoveredPoints(DiscussSession session, List<String> newCoveredPoints) {
        List<String> existingPoints = getSessionCoveredPoints(session);
        for (String point : newCoveredPoints) {
            if (!existingPoints.contains(point)) {
                existingPoints.add(point);
            }
        }
        try {
            String coveredPointsJson = objectMapper.writeValueAsString(existingPoints);
            DiscussSession updateSession = new DiscussSession();
            updateSession.setSessionId(session.getSessionId());
            updateSession.setCoveredPoints(coveredPointsJson);
            sessionMapper.updateSession(updateSession);
        } catch (JsonProcessingException e) {
            log.error("[ChatService] 序列化coveredPoints失败", e);
        }
    }

    /**
     * 保存对话轮次
     */
    private void saveConversationTurn(DiscussSession session, String userMessage,
                                      DifyDiscussionResponse response, AdvanceResult advanceResult) {
        // 获取当前轮次编号
        Integer maxRound = turnMapper.selectMaxRoundNumber(session.getSessionId());
        int nextRound = (maxRound == null ? 0 : maxRound) + 1;

        ConversationTurn turn = new ConversationTurn();
        turn.setSessionId(session.getSessionId());
        turn.setRoundNumber(nextRound);
        turn.setLevel(session.getCurrentLevel());
        turn.setQuestionIndex(session.getCurrentQuestionIndex());
        turn.setUserAnswer(userMessage);
        turn.setAiResponse(response.getAiResponse());

        if (response.getAssessment() != null) {
            turn.setRelevance(response.getAssessment().getRelevance());
            turn.setQualityScore(response.getAssessment().getQualityScore());
            turn.setSuggestedAction(response.getAssessment().getSuggestedAction());
            try {
                turn.setAssessmentJson(objectMapper.writeValueAsString(response.getAssessment()));
                if (response.getAssessment().getMissingPoints() != null) {
                    turn.setMissingPoints(objectMapper.writeValueAsString(response.getAssessment().getMissingPoints()));
                }
            } catch (JsonProcessingException e) {
                log.error("[ChatService] 序列化assessment失败", e);
            }
        }

        turn.setAdvanceType(advanceResult.advanceType);

        // 状态快照
        try {
            String stateBefore = objectMapper.writeValueAsString(new int[]{
                    session.getCurrentLevel(), session.getCurrentQuestionIndex()});
            String stateAfter = objectMapper.writeValueAsString(new int[]{
                    advanceResult.newLevel, advanceResult.newQuestionIndex});
            turn.setStateBefore(stateBefore);
            turn.setStateAfter(stateAfter);
        } catch (JsonProcessingException e) {
            log.error("[ChatService] 序列化state失败", e);
        }

        turnMapper.insertTurn(turn);

        // 更新会话轮次计数
        DiscussSession updateSession = new DiscussSession();
        updateSession.setSessionId(session.getSessionId());
        updateSession.setRoundCount(nextRound);
        sessionMapper.updateSession(updateSession);
    }

    /**
     * 构建响应
     */
    private ChatResponse buildChatResponse(DiscussSession session, DifyDiscussionResponse difyResponse, AdvanceResult advanceResult) {
        ChatResponse response = new ChatResponse();
        response.setContent(difyResponse.getAiResponse());
        response.setNeedGuide("continue".equals(difyResponse.getAssessment().getSuggestedAction()));
        response.setComprehension(difyResponse.getAssessment().getQualityScore());

        try {
            String stateJson = objectMapper.writeValueAsString(new StateInfo(
                    advanceResult.newLevel,
                    advanceResult.newQuestionIndex,
                    advanceResult.advanced,
                    advanceResult.advanceType
            ));
            response.setState(stateJson);
            response.setAssessment(objectMapper.writeValueAsString(difyResponse.getAssessment()));
        } catch (JsonProcessingException e) {
            log.error("[ChatService] 序列化响应失败", e);
        }

        return response;
    }

    /**
     * 推进结果内部类
     */
    private static class AdvanceResult {
        String advanceType;
        int newLevel;
        int newQuestionIndex;
        boolean advanced;
    }

    /**
     * 状态信息内部类
     */
    private static class StateInfo {
        public int currentLevel;
        public int currentQuestionIndex;
        public boolean advanced;
        public String advanceType;

        public StateInfo(int currentLevel, int currentQuestionIndex, boolean advanced, String advanceType) {
            this.currentLevel = currentLevel;
            this.currentQuestionIndex = currentQuestionIndex;
            this.advanced = advanced;
            this.advanceType = advanceType;
        }
    }
}
