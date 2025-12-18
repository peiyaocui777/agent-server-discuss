package com.kernel.server.discuss.domain.entity;

import com.kernel.framework.core.application.domain.BaseEntity;

import java.io.Serial;

/**
 * 讨论会话实体
 * 
 * @author kernel
 */
public class DiscussSession extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 会话ID */
    private Long sessionId;

    /** 主题ID */
    private Long topicId;

    /** 当前节点ID */
    private Long currentNodeId;

    /** 用户ID */
    private Long userId;

    /** 会话状态 */
    private String status;

    // TODO: 补充getter/setter
}
