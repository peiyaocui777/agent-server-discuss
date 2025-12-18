package com.kernel.server.discuss.domain.entity;

import com.kernel.framework.core.application.domain.BaseEntity;

import java.io.Serial;

/**
 * 对话消息实体
 * 
 * @author kernel
 */
public class DiscussMessage extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 消息ID */
    private Long messageId;

    /** 会话ID */
    private Long sessionId;

    /** 节点ID */
    private Long nodeId;

    /** 消息角色(user/assistant) */
    private String role;

    /** 消息内容 */
    private String content;

    // TODO: 补充getter/setter
}
