package com.kernel.server.discuss.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.Map;

/**
 * 大纲生成响应
 * 
 * @author kernel
 */
@Schema(description = "大纲生成响应")
public class OutlineResponse {

    @Schema(description = "是否成功")
    private Boolean success;

    @Schema(description = "大纲JSON数据")
    private Map<String, Object> outlineJson;

    @Schema(description = "节点总数")
    private Integer totalNodes;

    @Schema(description = "工作流运行ID")
    private String workflowRunId;

    // TODO: 补充getter/setter
}
