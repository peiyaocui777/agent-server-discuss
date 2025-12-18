package com.kernel.server.discuss.domain.entity;

import com.kernel.framework.core.application.domain.BaseEntity;

import java.io.Serial;

/**
 * 大纲节点实体
 * 
 * @author kernel
 */
public class DiscussOutlineNode extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 节点ID */
    private Long nodeId;

    /** 大纲ID */
    private Long outlineId;

    /** 节点编号(如1.0, 2.1, 2.1.1) */
    private String nodeCode;

    /** 节点标题 */
    private String title;

    /** 预计讨论轮次 */
    private Integer estimatedRounds;

    /** 前置知识节点IDs(JSON数组) */
    private String prerequisites;

    /** 核心概念(JSON数组) */
    private String keyConcepts;

    // TODO: 补充getter/setter
}
