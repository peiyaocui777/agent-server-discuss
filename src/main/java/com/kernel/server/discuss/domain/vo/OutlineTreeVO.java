package com.kernel.server.discuss.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

/**
 * 大纲树视图对象
 * 
 * @author kernel
 */
@Schema(description = "大纲树视图对象")
public class OutlineTreeVO {

    @Schema(description = "节点编号")
    private String nodeCode;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "预计轮次")
    private Integer estimatedRounds;

    @Schema(description = "子节点")
    private List<OutlineTreeVO> children;

    // TODO: 补充getter/setter
}
