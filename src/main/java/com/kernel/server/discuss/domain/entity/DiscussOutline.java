package com.kernel.server.discuss.domain.entity;

import com.kernel.framework.core.application.domain.BaseEntity;

import java.io.Serial;

/**
 * 讨论大纲实体
 * 
 * @author kernel
 */
public class DiscussOutline extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 大纲ID */
    private Long outlineId;

    /** 主题ID */
    private Long topicId;

    /** 工作流运行ID */
    private String workflowRunId;

    /** 节点总数 */
    private Integer totalNodes;

    // TODO: 补充getter/setter
}
