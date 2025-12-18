package com.kernel.server.discuss.domain.entity;

import com.kernel.framework.core.application.domain.BaseEntity;

import java.io.Serial;

/**
 * 讨论主题实体
 * 
 * @author kernel
 */
public class DiscussTopic extends BaseEntity {

    @Serial
    private static final long serialVersionUID = 1L;

    /** 主题ID */
    private Long topicId;

    /** 主题名称 */
    private String topicName;

    /** 学习目标 */
    private String learningGoal;

    /** 创建者ID */
    private Long creatorId;

    /** 班级ID */
    private Long classId;

    // TODO: 补充getter/setter
}
