package com.kernel.server.discuss.controller;

import com.kernel.framework.core.application.controller.TWTController;
import com.kernel.framework.core.application.domain.JsonResult;
import com.kernel.framework.core.application.page.TableDataInfo;
import com.kernel.framework.jdbc.web.utils.PageUtils;
import com.kernel.framework.log.annotation.Log;
import com.kernel.framework.log.enums.BusinessType;
import com.kernel.server.discuss.domain.dto.TopicCreateRequest;
import com.kernel.server.discuss.domain.dto.TopicUpdateRequest;
import com.kernel.server.discuss.domain.entity.DiscussTopic;
import com.kernel.server.discuss.domain.vo.TopicCreateVO;
import com.kernel.server.discuss.service.ITopicService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 主题管理（v3）
 *
 * 约束：Controller 仅接参与转发，不做业务逻辑处理。
 */
@Tag(description = "TopicController", name = "讨论主题")
@RestController
@RequestMapping("/topic")
public class TopicController extends TWTController {

    @Autowired
    private ITopicService topicService;

    /**
     * 创建主题（topic_text 必填）
     */
    @Operation(summary = "创建主题（v3）")
    @Log(service = "讨论主题", businessType = BusinessType.INSERT)
    // @PreAuthorize("@role.hasPermi('discuss:topic:insert')")
    @PostMapping
    public JsonResult<TopicCreateVO> create(@Valid @RequestBody TopicCreateRequest request) {
        return topicService.createTopic(request);
    }

    /**
     * 修改主题
     */
    @Operation(summary = "修改主题（v3）")
    @Log(service = "讨论主题", businessType = BusinessType.UPDATE)
    // @PreAuthorize("@role.hasPermi('discuss:topic:update')")
    @PutMapping
    public JsonResult<String> update(@Valid @RequestBody TopicUpdateRequest request) {
        return json(topicService.updateTopic(request));
    }

    /**
     * 获取主题列表（分页）
     */
    @Operation(summary = "获取主题列表（分页）")
    // @PreAuthorize("@role.hasPermi('discuss:topic:list')")
    @GetMapping("/pageQuery")
    public JsonResult<TableDataInfo<DiscussTopic>> pageQuery(DiscussTopic topic) {
        PageUtils.startPage();
        List<DiscussTopic> list = topicService.selectTopicList(topic);
        return JsonResult.success(PageUtils.getDataTable(list));
    }

    /**
     * 根据主题ID获取详细信息
     */
    @Operation(summary = "根据主题ID获取详细信息")
    // @PreAuthorize("@role.hasPermi('discuss:topic:query')")
    @GetMapping("/{topicId}")
    public JsonResult<DiscussTopic> getByTopicId(@PathVariable Long topicId) {
        return JsonResult.success(topicService.selectTopicById(topicId));
    }

    /**
     * 删除主题
     */
    @Operation(summary = "删除主题")
    @Log(service = "讨论主题", businessType = BusinessType.DELETE)
    // @PreAuthorize("@role.hasPermi('discuss:topic:remove')")
    @DeleteMapping("/{topicIds}")
    public JsonResult<String> remove(@PathVariable Long[] topicIds) {
        return json(topicService.deleteTopicByIds(topicIds));
    }
}


