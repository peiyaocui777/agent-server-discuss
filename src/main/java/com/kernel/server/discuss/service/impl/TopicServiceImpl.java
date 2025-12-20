package com.kernel.server.discuss.service.impl;

import com.kernel.framework.core.application.domain.JsonResult;
import com.kernel.framework.redis.service.RedisUtils;
import com.kernel.framework.security.utils.SecurityUtils;
import com.kernel.framework.utils.StrUtils;
import com.kernel.server.discuss.constants.DiscussCacheConstants;
import com.kernel.server.discuss.domain.dto.TopicCreateRequest;
import com.kernel.server.discuss.domain.dto.TopicUpdateRequest;
import com.kernel.server.discuss.domain.entity.DiscussTopic;
import com.kernel.server.discuss.domain.vo.TopicCreateVO;
import com.kernel.server.discuss.mapper.DiscussTopicMapper;
import com.kernel.server.discuss.service.ITopicService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 主题服务实现（v3）
 */
@Service
public class TopicServiceImpl implements ITopicService {

    private static final Logger log = LoggerFactory.getLogger(TopicServiceImpl.class);

    private static final String DEFAULT_SOURCE_TYPE = "doc_text";
    private static final String DEFAULT_FRAMEWORK_VERSION = "v3";
    private static final String STATUS_DRAFT = "draft";
    private static final String STATUS_PUBLISHED = "published";

    @Autowired
    private DiscussTopicMapper discussTopicMapper;

    @Override
    public JsonResult<TopicCreateVO> createTopic(TopicCreateRequest request) {
        if (request == null) {
            return JsonResult.error(40001, "缺少必填参数 request");
        }
        if (StrUtils.isEmpty(request.getTopicName())) {
            return JsonResult.error(40001, "缺少必填参数 topicName");
        }
        if (StrUtils.isEmpty(request.getTopicText())) {
            return JsonResult.error(40001, "缺少必填参数 topicText");
        }

        String status = request.getStatus();
        if (StrUtils.isEmpty(status)) {
            status = STATUS_DRAFT;
        } else if (!STATUS_DRAFT.equals(status) && !STATUS_PUBLISHED.equals(status)) {
            return JsonResult.error(40001, "status 仅支持 draft/published");
        }

        DiscussTopic topic = new DiscussTopic();
        topic.setTopicName(request.getTopicName());
        // DB learning_goal 为 NOT NULL：未传则入空串
        topic.setLearningGoal(request.getLearningGoal() == null ? "" : request.getLearningGoal());
        topic.setTeacherId(SecurityUtils.getUserId());
        topic.setStatus(status);
        topic.setTopicText(request.getTopicText());
        topic.setSourceType(DEFAULT_SOURCE_TYPE);
        topic.setFrameworkVersion(DEFAULT_FRAMEWORK_VERSION);

        int rows = discussTopicMapper.insertTopic(topic);
        if (rows <= 0 || topic.getTopicId() == null) {
            return JsonResult.error("创建主题失败");
        }
        return JsonResult.success(new TopicCreateVO(topic.getTopicId()));
    }

    @Override
    public int updateTopic(TopicUpdateRequest request) {
        DiscussTopic topic = new DiscussTopic();
        topic.setTopicId(request.getTopicId());
        topic.setTopicName(request.getTopicName());
        topic.setLearningGoal(request.getLearningGoal());
        topic.setTopicText(request.getTopicText());
        // 校验 status 值
        String status = request.getStatus();
        if (StrUtils.isNotEmpty(status)) {
            if (!STATUS_DRAFT.equals(status) && !STATUS_PUBLISHED.equals(status)) {
                return 0; // 无效状态不更新
            }
            topic.setStatus(status);
        }
        topic.setUpdateBy(SecurityUtils.getUsername());
        int rows = discussTopicMapper.updateTopic(topic);

        // 更新成功后清除缓存
        if (rows > 0 && request.getTopicId() != null) {
            clearTopicCache(request.getTopicId());
            log.debug("[TopicService] 主题更新，缓存已清除: topicId={}", request.getTopicId());
        }

        return rows;
    }

    /**
     * 清除主题缓存
     */
    private void clearTopicCache(Long topicId) {
        if (topicId == null) {
            return;
        }
        RedisUtils.deleteObject(DiscussCacheConstants.TOPIC_KEY + topicId);
    }

    @Override
    public List<DiscussTopic> selectTopicList(DiscussTopic topic) {
        return discussTopicMapper.selectTopicList(topic);
    }

    @Override
    public DiscussTopic selectTopicById(Long topicId) {
        if (topicId == null) {
            return null;
        }

        String cacheKey = DiscussCacheConstants.TOPIC_KEY + topicId;

        // 1. 尝试从缓存获取
        DiscussTopic cached = RedisUtils.getCacheObject(cacheKey);
        if (cached != null) {
            log.debug("[TopicService] 缓存命中: topicId={}", topicId);
            return cached;
        }

        // 2. 查询数据库
        DiscussTopic topic = discussTopicMapper.selectTopicById(topicId);

        // 3. 写入缓存
        if (topic != null) {
            RedisUtils.setCacheObject(cacheKey, topic, 
                DiscussCacheConstants.TOPIC_TTL_SECONDS, TimeUnit.SECONDS);
            log.debug("[TopicService] 缓存写入: topicId={}", topicId);
        }

        return topic;
    }

    @Override
    public int deleteTopicByIds(Long[] topicIds) {
        // 删除前清除缓存
        if (topicIds != null) {
            for (Long topicId : topicIds) {
                clearTopicCache(topicId);
            }
        }
        return discussTopicMapper.deleteTopicByIds(topicIds);
    }
}


