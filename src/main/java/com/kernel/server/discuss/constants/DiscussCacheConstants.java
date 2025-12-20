package com.kernel.server.discuss.constants;

/**
 * Discuss 模块缓存常量
 * 
 * 缓存 Key 命名规范：discuss:{实体}:{标识}
 * 
 * @author kernel
 */
public interface DiscussCacheConstants {

    /**
     * 讨论模块缓存前缀
     */
    String PREFIX = "discuss:";

    // ==================== 会话缓存 ====================

    /**
     * 会话缓存 Key 前缀
     * 完整 Key 格式: discuss:session:{sessionKey}
     * TTL: 30分钟（活跃会话）
     * 内容: DiscussSession 对象
     */
    String SESSION_KEY = PREFIX + "session:";

    /**
     * 会话进度快照 Key 前缀
     * 完整 Key 格式: discuss:progress:{sessionKey}
     * TTL: 5分钟
     * 内容: SessionProgressVO 对象
     */
    String SESSION_PROGRESS_KEY = PREFIX + "progress:";

    /**
     * 会话缓存 TTL（秒）
     */
    long SESSION_TTL_SECONDS = 30 * 60;

    /**
     * 会话进度缓存 TTL（秒）
     */
    long SESSION_PROGRESS_TTL_SECONDS = 5 * 60;

    // ==================== 问题缓存 ====================

    /**
     * 问题缓存 Key 前缀
     * 完整 Key 格式: discuss:question:{outlineId}:{level}:{questionIndex}
     * TTL: 24小时（问题数据生成后不变）
     * 内容: OutlineQuestion 对象
     */
    String QUESTION_KEY = PREFIX + "question:";

    /**
     * 层级问题数缓存 Key 前缀
     * 完整 Key 格式: discuss:question:count:{outlineId}:{level}
     * TTL: 24小时
     * 内容: Integer
     */
    String QUESTION_COUNT_KEY = PREFIX + "question:count:";

    /**
     * 问题缓存 TTL（秒）
     */
    long QUESTION_TTL_SECONDS = 24 * 60 * 60;

    // ==================== 主题缓存 ====================

    /**
     * 主题信息缓存 Key 前缀
     * 完整 Key 格式: discuss:topic:{topicId}
     * TTL: 1小时
     * 内容: DiscussTopic 对象
     */
    String TOPIC_KEY = PREFIX + "topic:";

    /**
     * 主题缓存 TTL（秒）
     */
    long TOPIC_TTL_SECONDS = 60 * 60;

    // ==================== 大纲缓存 ====================

    /**
     * 大纲信息缓存 Key 前缀
     * 完整 Key 格式: discuss:outline:{outlineId}
     * TTL: 24小时（生成后不变）
     * 内容: DiscussOutline 对象
     */
    String OUTLINE_KEY = PREFIX + "outline:";

    /**
     * 大纲 JSON 缓存 Key 前缀
     * 完整 Key 格式: discuss:outline:json:{outlineId}
     * TTL: 24小时
     * 内容: String (框架 JSON)
     */
    String OUTLINE_JSON_KEY = PREFIX + "outline:json:";

    /**
     * 按主题查询大纲列表缓存 Key 前缀
     * 完整 Key 格式: discuss:outline:topic:{topicId}
     * TTL: 1小时
     * 内容: List<DiscussOutline>
     */
    String OUTLINE_BY_TOPIC_KEY = PREFIX + "outline:topic:";

    /**
     * 大纲缓存 TTL（秒）
     */
    long OUTLINE_TTL_SECONDS = 24 * 60 * 60;

    // ==================== 分布式锁 ====================

    /**
     * 会话更新锁 Key 前缀
     * 完整 Key 格式: discuss:lock:session:{sessionKey}
     */
    String SESSION_UPDATE_LOCK = PREFIX + "lock:session:";

    /**
     * 大纲生成锁 Key 前缀
     * 完整 Key 格式: discuss:lock:outline:{topicId}
     */
    String OUTLINE_GENERATE_LOCK = PREFIX + "lock:outline:";
}

