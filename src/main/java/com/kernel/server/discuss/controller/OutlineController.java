package com.kernel.server.discuss.controller;

import com.kernel.framework.core.application.controller.TWTController;
import com.kernel.framework.core.application.domain.JsonResult;
import com.kernel.framework.core.application.page.TableDataInfo;
import com.kernel.framework.jdbc.web.utils.PageUtils;
import com.kernel.framework.log.annotation.Log;
import com.kernel.framework.log.enums.BusinessType;
import com.kernel.server.discuss.domain.dto.OutlineGenerateRequest;
import com.kernel.server.discuss.domain.entity.DiscussOutline;
import com.kernel.server.discuss.domain.vo.OutlineGenerateVO;
import com.kernel.server.discuss.service.IOutlineService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 大纲管理接口（v3）
 * 
 * @author kernel
 */
@Tag(description = "OutlineController", name = "讨论大纲")
@RestController
@RequestMapping("/outline")
public class OutlineController extends TWTController {

    @Autowired
    private IOutlineService outlineService;

    /**
     * 生成大纲（调用 Dify 工作流 A）
     */
    @Operation(summary = "生成大纲（v3）")
    @Log(service = "讨论大纲", businessType = BusinessType.INSERT)
    // @PreAuthorize("@role.hasPermi('discuss:outline:generate')")
    @PostMapping("/generate")
    public JsonResult<OutlineGenerateVO> generate(@Valid @RequestBody OutlineGenerateRequest request) {
        return outlineService.generateOutline(request);
    }

    /**
     * 获取大纲列表（分页）
     */
    @Operation(summary = "获取大纲列表（分页）")
    // @PreAuthorize("@role.hasPermi('discuss:outline:list')")
    @GetMapping("/pageQuery")
    public JsonResult<TableDataInfo<DiscussOutline>> pageQuery(DiscussOutline outline) {
        PageUtils.startPage();
        List<DiscussOutline> list = outlineService.selectOutlineList(outline);
        return JsonResult.success(PageUtils.getDataTable(list));
    }

    /**
     * 根据大纲ID获取详细信息
     */
    @Operation(summary = "根据大纲ID获取详细信息")
    // @PreAuthorize("@role.hasPermi('discuss:outline:query')")
    @GetMapping("/{outlineId}")
    public JsonResult<DiscussOutline> getByOutlineId(@PathVariable Long outlineId) {
        return JsonResult.success(outlineService.selectOutlineById(outlineId));
    }

    /**
     * 根据主题ID获取大纲列表
     */
    @Operation(summary = "根据主题ID获取大纲列表")
    // @PreAuthorize("@role.hasPermi('discuss:outline:query')")
    @GetMapping("/topic/{topicId}")
    public JsonResult<List<DiscussOutline>> getByTopicId(@PathVariable Long topicId) {
        return JsonResult.success(outlineService.selectOutlineByTopicId(topicId));
    }

    /**
     * 删除大纲
     */
    @Operation(summary = "删除大纲")
    @Log(service = "讨论大纲", businessType = BusinessType.DELETE)
    // @PreAuthorize("@role.hasPermi('discuss:outline:remove')")
    @DeleteMapping("/{outlineIds}")
    public JsonResult<String> remove(@PathVariable Long[] outlineIds) {
        return json(outlineService.deleteOutlineByIds(outlineIds));
    }
}
