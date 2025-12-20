package com.kernel.server.discuss.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kernel.framework.redis.service.RedisUtils;
import com.kernel.server.discuss.constants.DiscussCacheConstants;
import com.kernel.server.discuss.domain.entity.OutlineQuestion;
import com.kernel.server.discuss.mapper.OutlineQuestionMapper;
import com.kernel.server.discuss.service.IOutlineQuestionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 问题展开服务实现
 * 
 * @author kernel
 */
@Service
public class OutlineQuestionServiceImpl implements IOutlineQuestionService {

    private static final Logger log = LoggerFactory.getLogger(OutlineQuestionServiceImpl.class);

    @Autowired
    private OutlineQuestionMapper questionMapper;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public OutlineQuestion getQuestion(Long outlineId, Integer level, Integer questionIndex) {
        if (outlineId == null || level == null || questionIndex == null) {
            return null;
        }

        // 组合缓存Key: discuss:question:{outlineId}:{level}:{questionIndex}
        String cacheKey = String.format("%s%d:%d:%d", 
            DiscussCacheConstants.QUESTION_KEY, outlineId, level, questionIndex);

        // 1. 尝试从缓存获取
        OutlineQuestion cached = RedisUtils.getCacheObject(cacheKey);
        if (cached != null) {
            log.debug("[OutlineQuestionService] 缓存命中: outlineId={}, level={}, index={}", 
                outlineId, level, questionIndex);
            return cached;
        }

        // 2. 查询数据库
        OutlineQuestion question = questionMapper.selectByPosition(outlineId, level, questionIndex);
        if (question != null) {
            parseExpectedPoints(question);
            // 3. 写入缓存（问题数据不变，缓存24小时）
            RedisUtils.setCacheObject(cacheKey, question, 
                DiscussCacheConstants.QUESTION_TTL_SECONDS, TimeUnit.SECONDS);
            log.debug("[OutlineQuestionService] 缓存写入: outlineId={}, level={}, index={}", 
                outlineId, level, questionIndex);
        }

        return question;
    }

    @Override
    public Integer getQuestionCountByLevel(Long outlineId, Integer level) {
        if (outlineId == null || level == null) {
            return 0;
        }

        // 组合缓存Key: discuss:question:count:{outlineId}:{level}
        String cacheKey = String.format("%s%d:%d", 
            DiscussCacheConstants.QUESTION_COUNT_KEY, outlineId, level);

        // 1. 尝试从缓存获取
        Integer cached = RedisUtils.getCacheObject(cacheKey);
        if (cached != null) {
            log.debug("[OutlineQuestionService] 问题数缓存命中: outlineId={}, level={}, count={}", 
                outlineId, level, cached);
            return cached;
        }

        // 2. 查询数据库
        Integer count = questionMapper.selectCountByLevel(outlineId, level);
        if (count != null && count > 0) {
            // 3. 写入缓存
            RedisUtils.setCacheObject(cacheKey, count, 
                DiscussCacheConstants.QUESTION_TTL_SECONDS, TimeUnit.SECONDS);
            log.debug("[OutlineQuestionService] 问题数缓存写入: outlineId={}, level={}, count={}", 
                outlineId, level, count);
        }

        return count != null ? count : 0;
    }

    @Override
    public List<OutlineQuestion> getQuestionsByOutlineId(Long outlineId) {
        List<OutlineQuestion> questions = questionMapper.selectByOutlineId(outlineId);
        for (OutlineQuestion q : questions) {
            parseExpectedPoints(q);
        }
        return questions;
    }

    @Override
    public List<OutlineQuestion> getQuestionsByLevel(Long outlineId, Integer level) {
        List<OutlineQuestion> questions = questionMapper.selectByLevel(outlineId, level);
        for (OutlineQuestion q : questions) {
            parseExpectedPoints(q);
        }
        return questions;
    }

    @Override
    @Transactional
    public int expandAndSaveQuestions(Long outlineId, String frameworkJson) {
        if (frameworkJson == null || frameworkJson.isEmpty()) {
            log.warn("[OutlineQuestionService] frameworkJson为空: outlineId={}", outlineId);
            return 0;
        }

        try {
            JsonNode root = objectMapper.readTree(frameworkJson);
            JsonNode levels = root.path("levels");

            if (!levels.isArray()) {
                log.error("[OutlineQuestionService] levels不是数组: outlineId={}", outlineId);
                return 0;
            }

            List<OutlineQuestion> questions = new ArrayList<>();

            for (JsonNode levelNode : levels) {
                int level = levelNode.path("level").asInt();
                String levelName = levelNode.path("level_name").asText("");
                String levelGoal = levelNode.path("level_goal").asText("");

                JsonNode guidingQuestions = levelNode.path("guiding_questions");
                int totalQuestionsInLevel = guidingQuestions.size();

                for (JsonNode qNode : guidingQuestions) {
                    OutlineQuestion question = new OutlineQuestion();
                    question.setOutlineId(outlineId);
                    question.setLevel(level);
                    question.setQuestionIndex(qNode.path("question_index").asInt());
                    question.setLevelName(levelName);
                    question.setLevelGoal(levelGoal);
                    question.setQuestionText(qNode.path("question").asText(""));
                    question.setQuestionIntent(qNode.path("intent").asText(""));
                    question.setTotalQuestionsInLevel(totalQuestionsInLevel);

                    // 期望要点保存为JSON字符串
                    JsonNode expectedPointsNode = qNode.path("expected_points");
                    if (expectedPointsNode.isArray()) {
                        question.setExpectedPointsJson(expectedPointsNode.toString());
                    } else {
                        question.setExpectedPointsJson("[]");
                    }

                    questions.add(question);
                }
            }

            if (questions.isEmpty()) {
                log.warn("[OutlineQuestionService] 没有解析到问题: outlineId={}", outlineId);
                return 0;
            }

            // 先删除旧数据
            questionMapper.deleteByOutlineId(outlineId);

            // 批量插入
            int inserted = questionMapper.batchInsert(questions);
            log.info("[OutlineQuestionService] 展开保存问题成功: outlineId={}, count={}", outlineId, inserted);

            return inserted;

        } catch (JsonProcessingException e) {
            log.error("[OutlineQuestionService] 解析frameworkJson失败: outlineId={}", outlineId, e);
            return 0;
        }
    }

    @Override
    public int deleteByOutlineId(Long outlineId) {
        if (outlineId == null) {
            return 0;
        }

        // 清除该大纲下所有问题缓存
        clearQuestionCacheByOutlineId(outlineId);

        return questionMapper.deleteByOutlineId(outlineId);
    }

    /**
     * 清除指定大纲下的所有问题缓存
     */
    private void clearQuestionCacheByOutlineId(Long outlineId) {
        // 清除问题缓存: discuss:question:{outlineId}:*
        Collection<String> questionKeys = RedisUtils.keys(
            DiscussCacheConstants.QUESTION_KEY + outlineId + ":*");
        if (questionKeys != null && !questionKeys.isEmpty()) {
            RedisUtils.deleteObject(questionKeys);
            log.debug("[OutlineQuestionService] 清除问题缓存: outlineId={}, count={}", 
                outlineId, questionKeys.size());
        }

        // 清除问题数缓存: discuss:question:count:{outlineId}:*
        Collection<String> countKeys = RedisUtils.keys(
            DiscussCacheConstants.QUESTION_COUNT_KEY + outlineId + ":*");
        if (countKeys != null && !countKeys.isEmpty()) {
            RedisUtils.deleteObject(countKeys);
            log.debug("[OutlineQuestionService] 清除问题数缓存: outlineId={}, count={}", 
                outlineId, countKeys.size());
        }
    }

    /**
     * 解析期望要点JSON为List
     */
    private void parseExpectedPoints(OutlineQuestion question) {
        if (question.getExpectedPointsJson() != null && !question.getExpectedPointsJson().isEmpty()) {
            try {
                List<String> points = objectMapper.readValue(
                        question.getExpectedPointsJson(),
                        objectMapper.getTypeFactory().constructCollectionType(List.class, String.class)
                );
                question.setExpectedPoints(points);
            } catch (JsonProcessingException e) {
                log.warn("[OutlineQuestionService] 解析expectedPoints失败: {}", question.getExpectedPointsJson());
                question.setExpectedPoints(new ArrayList<>());
            }
        } else {
            question.setExpectedPoints(new ArrayList<>());
        }
    }
}

