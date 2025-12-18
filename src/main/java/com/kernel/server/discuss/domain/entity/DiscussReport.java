package com.kernel.server.discuss.domain.entity;

import com.kernel.framework.core.application.domain.BaseEntity;

import java.io.Serial;

/**
 * 讨论报告实体
 * 
 * @author kernel
 */
public class DiscussReport extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 报告ID */
    private Long reportId;

    /** 会话ID */
    private Long sessionId;

    /** 报告内容(JSON) */
    private String content;

    /** 总结 */
    private String summary;

    // TODO: 补充getter/setter
}
