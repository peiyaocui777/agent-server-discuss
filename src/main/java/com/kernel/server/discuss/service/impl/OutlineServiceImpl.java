package com.kernel.server.discuss.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kernel.framework.core.application.domain.JsonResult;
import com.kernel.framework.redis.service.RedisUtils;
import com.kernel.server.discuss.client.DifyClient;
import com.kernel.server.discuss.config.DifyConfig;
import com.kernel.server.discuss.constants.DiscussCacheConstants;
import com.kernel.server.discuss.domain.dto.OutlineGenerateRequest;
import com.kernel.server.discuss.domain.dto.dify.DifyOutlineRequest;
import com.kernel.server.discuss.domain.entity.DiscussOutline;
import com.kernel.server.discuss.domain.entity.DiscussTopic;
import com.kernel.server.discuss.domain.vo.OutlineGenerateVO;
import com.kernel.server.discuss.mapper.DiscussOutlineMapper;
import com.kernel.server.discuss.mapper.DiscussTopicMapper;
import com.kernel.server.discuss.service.IOutlineQuestionService;
import com.kernel.server.discuss.service.IOutlineService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 大纲服务实现
 * 
 * @author kernel
 */
@Service
public class OutlineServiceImpl implements IOutlineService {

    private static final Logger log = LoggerFactory.getLogger(OutlineServiceImpl.class);

    private static final String DEFAULT_FRAMEWORK_SCHEMA = "heuristic_framework_v1";
    private static final String STATUS_SUCCESS = "success";
    private static final String STATUS_FAILED = "failed";

    @Autowired
    private DiscussOutlineMapper outlineMapper;

    @Autowired
    private DiscussTopicMapper topicMapper;

    @Autowired
    private DifyClient difyClient;

    @Autowired
    private DifyConfig difyConfig;

    @Autowired
    private IOutlineQuestionService questionService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    @Transactional
    public JsonResult<OutlineGenerateVO> generateOutline(OutlineGenerateRequest request) {
        if (request == null || request.getTopicId() == null) {
            return JsonResult.error(40001, "缺少必填参数 topicId");
        }

        // 检查主题是否存在
        DiscussTopic topic = topicMapper.selectTopicById(request.getTopicId());
        if (topic == null) {
            return JsonResult.error(40401, "主题不存在");
        }

        long startTime = System.currentTimeMillis();
        String outlineJson;
        int totalQuestions = 0;
        String status = STATUS_SUCCESS;
        String validationErrors = null;

        try {
            // 构造Dify工作流入参
            DifyOutlineRequest difyRequest = new DifyOutlineRequest(
                    topic.getTopicName(),
                    topic.getTopicText(),
                    topic.getLearningGoal()
            );

            // 调用Dify大纲生成工作流（阻塞模式）
            log.info("[OutlineService] 调用Dify工作流生成大纲: topicId={}", request.getTopicId());
            outlineJson = difyClient.runOutlineWorkflow(
                    difyRequest.toInputs(),
                    "teacher-" + (topic.getTeacherId() != null ? topic.getTeacherId() : "system")
            );

            // 校验并计算问题总数
            totalQuestions = countTotalQuestions(outlineJson);

            if (totalQuestions == 0) {
                log.warn("[OutlineService] 生成的大纲没有问题: topicId={}", request.getTopicId());
                status = STATUS_FAILED;
                validationErrors = "[\"大纲中没有解析到任何问题\"]";
            }

        } catch (Exception e) {
            log.error("[OutlineService] 调用Dify工作流失败: topicId={}", request.getTopicId(), e);
            status = STATUS_FAILED;
            outlineJson = "{}";
            validationErrors = "[\"" + e.getMessage().replace("\"", "'") + "\"]";
        }

        long elapsedTime = System.currentTimeMillis() - startTime;

        // 保存大纲
        DiscussOutline outline = new DiscussOutline();
        outline.setTopicId(request.getTopicId());
        outline.setOutlineJson(outlineJson);
        outline.setTotalNodes(5); // 固定5级
        outline.setTotalQuestions(totalQuestions);
        outline.setFrameworkSchema(DEFAULT_FRAMEWORK_SCHEMA);
        outline.setStatus(status);
        outline.setElapsedTimeMs(elapsedTime);
        outline.setValidationErrors(validationErrors);

        int rows = outlineMapper.insertOutline(outline);
        if (rows <= 0 || outline.getOutlineId() == null) {
            return JsonResult.error("保存大纲失败");
        }

        // 展开问题到outline_questions表
        if (STATUS_SUCCESS.equals(status)) {
            int expandedCount = questionService.expandAndSaveQuestions(outline.getOutlineId(), outlineJson);
            log.info("[OutlineService] 问题展开完成: outlineId={}, count={}", outline.getOutlineId(), expandedCount);
        }

        OutlineGenerateVO vo = new OutlineGenerateVO(outline.getOutlineId(), status, totalQuestions);
        return JsonResult.success(vo);
    }

    /**
     * 计算框架JSON中的问题总数
     */
    private int countTotalQuestions(String frameworkJson) {
        if (frameworkJson == null || frameworkJson.isEmpty()) {
            return 0;
        }
        try {
            JsonNode root = objectMapper.readTree(frameworkJson);
            JsonNode levels = root.path("levels");
            if (!levels.isArray()) {
                return 0;
            }
            int count = 0;
            for (JsonNode level : levels) {
                JsonNode questions = level.path("guiding_questions");
                if (questions.isArray()) {
                    count += questions.size();
                }
            }
            return count;
        } catch (JsonProcessingException e) {
            log.warn("[OutlineService] 解析框架JSON失败", e);
            return 0;
        }
    }

    @Override
    public List<DiscussOutline> selectOutlineList(DiscussOutline outline) {
        return outlineMapper.selectOutlineList(outline);
    }

    @Override
    public DiscussOutline selectOutlineById(Long outlineId) {
        if (outlineId == null) {
            return null;
        }

        String cacheKey = DiscussCacheConstants.OUTLINE_KEY + outlineId;

        // 1. 尝试从缓存获取
        DiscussOutline cached = RedisUtils.getCacheObject(cacheKey);
        if (cached != null) {
            log.debug("[OutlineService] 缓存命中: outlineId={}", outlineId);
            return cached;
        }

        // 2. 查询数据库
        DiscussOutline outline = outlineMapper.selectOutlineById(outlineId);

        // 3. 写入缓存（大纲生成后不变，缓存24小时）
        if (outline != null) {
            RedisUtils.setCacheObject(cacheKey, outline, 
                DiscussCacheConstants.OUTLINE_TTL_SECONDS, TimeUnit.SECONDS);
            log.debug("[OutlineService] 缓存写入: outlineId={}", outlineId);
        }

        return outline;
    }

    @Override
    public List<DiscussOutline> selectOutlineByTopicId(Long topicId) {
        if (topicId == null) {
            return null;
        }

        String cacheKey = DiscussCacheConstants.OUTLINE_BY_TOPIC_KEY + topicId;

        // 1. 尝试从缓存获取
        List<DiscussOutline> cached = RedisUtils.getCacheObject(cacheKey);
        if (cached != null) {
            log.debug("[OutlineService] 按主题查大纲缓存命中: topicId={}", topicId);
            return cached;
        }

        // 2. 查询数据库
        List<DiscussOutline> outlines = outlineMapper.selectOutlineByTopicId(topicId);

        // 3. 写入缓存
        if (outlines != null && !outlines.isEmpty()) {
            RedisUtils.setCacheObject(cacheKey, outlines, 
                DiscussCacheConstants.TOPIC_TTL_SECONDS, TimeUnit.SECONDS);
            log.debug("[OutlineService] 按主题查大纲缓存写入: topicId={}, count={}", 
                topicId, outlines.size());
        }

        return outlines;
    }

    @Override
    @Transactional
    public int deleteOutlineByIds(Long[] outlineIds) {
        if (outlineIds == null || outlineIds.length == 0) {
            return 0;
        }

        // 收集需要清除缓存的 topicId
        for (Long outlineId : outlineIds) {
            // 清除大纲缓存
            clearOutlineCache(outlineId);
            // 删除展开的问题（已包含问题缓存清除）
            questionService.deleteByOutlineId(outlineId);
        }
        return outlineMapper.deleteOutlineByIds(outlineIds);
    }

    /**
     * 清除大纲相关缓存
     */
    private void clearOutlineCache(Long outlineId) {
        if (outlineId == null) {
            return;
        }
        // 清除大纲缓存
        RedisUtils.deleteObject(DiscussCacheConstants.OUTLINE_KEY + outlineId);

        // 获取大纲对应的 topicId，清除按主题查询的缓存
        DiscussOutline outline = outlineMapper.selectOutlineById(outlineId);
        if (outline != null && outline.getTopicId() != null) {
            RedisUtils.deleteObject(DiscussCacheConstants.OUTLINE_BY_TOPIC_KEY + outline.getTopicId());
        }
        log.debug("[OutlineService] 大纲缓存已清除: outlineId={}", outlineId);
    }
}
