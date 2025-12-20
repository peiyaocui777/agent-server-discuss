package com.kernel.server.discuss.mapper;

import com.kernel.server.discuss.domain.entity.DiscussOutline;

import java.util.List;

/**
 * 讨论大纲Mapper
 * 
 * @author kernel
 */
public interface DiscussOutlineMapper {

    /**
     * 插入大纲
     */
    int insertOutline(DiscussOutline outline);

    /**
     * 修改大纲
     */
    int updateOutline(DiscussOutline outline);

    /**
     * 查询大纲列表
     */
    List<DiscussOutline> selectOutlineList(DiscussOutline outline);

    /**
     * 根据大纲ID查询大纲
     */
    DiscussOutline selectOutlineById(Long outlineId);

    /**
     * 根据主题ID查询大纲列表
     */
    List<DiscussOutline> selectOutlineByTopicId(Long topicId);

    /**
     * 批量删除大纲
     */
    int deleteOutlineByIds(Long[] outlineIds);
}
