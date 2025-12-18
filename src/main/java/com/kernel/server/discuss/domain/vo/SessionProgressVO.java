package com.kernel.server.discuss.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 会话进度视图对象
 * 
 * @author kernel
 */
@Schema(description = "会话进度视图对象")
public class SessionProgressVO {

    @Schema(description = "当前节点")
    private String currentNode;

    @Schema(description = "已完成节点数")
    private Integer completedNodes;

    @Schema(description = "总节点数")
    private Integer totalNodes;

    @Schema(description = "进度百分比")
    private Double progress;

    // TODO: 补充getter/setter
}
