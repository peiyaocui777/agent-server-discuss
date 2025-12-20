package com.kernel.server.discuss.service;

import com.kernel.framework.core.application.domain.JsonResult;
import com.kernel.server.discuss.domain.dto.TopicCreateRequest;
import com.kernel.server.discuss.domain.dto.TopicUpdateRequest;
import com.kernel.server.discuss.domain.entity.DiscussTopic;
import com.kernel.server.discuss.domain.vo.TopicCreateVO;

import java.util.List;

/**
 * 主题服务（v3）
 */
public interface ITopicService {

    /**
     * 创建主题（topic_text 必填入库）
     */
    JsonResult<TopicCreateVO> createTopic(TopicCreateRequest request);

    /**
     * 修改主题
     */
    int updateTopic(TopicUpdateRequest request);

    /**
     * 查询主题列表（分页）
     */
    List<DiscussTopic> selectTopicList(DiscussTopic topic);

    /**
     * 根据主题ID查询主题详情
     */
    DiscussTopic selectTopicById(Long topicId);

    /**
     * 批量删除主题
     */
    int deleteTopicByIds(Long[] topicIds);
}


