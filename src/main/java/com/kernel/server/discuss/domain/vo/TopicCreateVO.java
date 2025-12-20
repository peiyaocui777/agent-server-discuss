package com.kernel.server.discuss.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 主题创建返回
 *
 * @author kernel
 */
@Schema(description = "主题创建返回")
public class TopicCreateVO {

    @Schema(description = "主题ID")
    private Long topicId;

    public TopicCreateVO() {
    }

    public TopicCreateVO(Long topicId) {
        this.topicId = topicId;
    }

    public Long getTopicId() {
        return topicId;
    }

    public void setTopicId(Long topicId) {
        this.topicId = topicId;
    }
}


