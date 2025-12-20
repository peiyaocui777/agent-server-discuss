package com.kernel.server.discuss.service;

import com.kernel.server.discuss.domain.entity.OutlineQuestion;

import java.util.List;

/**
 * 问题展开服务接口
 * 
 * @author kernel
 */
public interface IOutlineQuestionService {

    /**
     * 根据大纲ID、层级、问题序号获取问题
     * 
     * @param outlineId 大纲ID
     * @param level 层级(1-5)
     * @param questionIndex 问题序号
     * @return 问题信息
     */
    OutlineQuestion getQuestion(Long outlineId, Integer level, Integer questionIndex);

    /**
     * 获取指定层级的问题数量
     * 
     * @param outlineId 大纲ID
     * @param level 层级
     * @return 问题数量
     */
    Integer getQuestionCountByLevel(Long outlineId, Integer level);

    /**
     * 获取指定大纲的所有问题
     * 
     * @param outlineId 大纲ID
     * @return 问题列表
     */
    List<OutlineQuestion> getQuestionsByOutlineId(Long outlineId);

    /**
     * 获取指定层级的所有问题
     * 
     * @param outlineId 大纲ID
     * @param level 层级
     * @return 问题列表
     */
    List<OutlineQuestion> getQuestionsByLevel(Long outlineId, Integer level);

    /**
     * 从框架JSON展开问题并保存
     * 
     * @param outlineId 大纲ID
     * @param frameworkJson 框架JSON
     * @return 保存的问题数量
     */
    int expandAndSaveQuestions(Long outlineId, String frameworkJson);

    /**
     * 删除大纲的所有展开问题
     * 
     * @param outlineId 大纲ID
     * @return 删除数量
     */
    int deleteByOutlineId(Long outlineId);
}

