package com.kernel.server.discuss.mapper;

import com.kernel.server.discuss.domain.entity.DiscussTopic;

import java.util.List;

/**
 * 讨论主题Mapper
 * 
 * @author kernel
 */
public interface DiscussTopicMapper {
    /**
     * 插入主题（DB: public.topics）
     */
    int insertTopic(DiscussTopic topic);

    /**
     * 修改主题
     */
    int updateTopic(DiscussTopic topic);

    /**
     * 查询主题列表
     */
    List<DiscussTopic> selectTopicList(DiscussTopic topic);

    /**
     * 根据主题ID查询主题
     */
    DiscussTopic selectTopicById(Long topicId);

    /**
     * 批量删除主题
     */
    int deleteTopicByIds(Long[] topicIds);
}
