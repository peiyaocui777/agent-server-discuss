package com.kernel.server.discuss.controller;

import com.kernel.framework.core.application.controller.TWTController;
import com.kernel.framework.core.application.domain.JsonResult;
import com.kernel.framework.core.application.page.TableDataInfo;
import com.kernel.framework.jdbc.web.utils.PageUtils;
import com.kernel.framework.log.annotation.Log;
import com.kernel.framework.log.enums.BusinessType;
import com.kernel.server.discuss.domain.dto.SessionStartRequest;
import com.kernel.server.discuss.domain.entity.DiscussSession;
import com.kernel.server.discuss.domain.vo.SessionProgressVO;
import com.kernel.server.discuss.domain.vo.SessionStartVO;
import com.kernel.server.discuss.service.ISessionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 讨论会话接口（v3）
 * 
 * @author kernel
 */
@Tag(description = "SessionController", name = "讨论会话")
@RestController
@RequestMapping("/session")
public class SessionController extends TWTController {

    @Autowired
    private ISessionService sessionService;

    /**
     * 创建或恢复会话
     */
    @Operation(summary = "创建或恢复会话（v3）")
    @Log(service = "讨论会话", businessType = BusinessType.INSERT)
    // @PreAuthorize("@role.hasPermi('discuss:session:start')")
    @PostMapping("/start")
    public JsonResult<SessionStartVO> start(@Valid @RequestBody SessionStartRequest request) {
        return sessionService.startSession(request);
    }

    /**
     * 查询会话进度
     */
    @Operation(summary = "查询会话进度")
    // @PreAuthorize("@role.hasPermi('discuss:session:query')")
    @GetMapping("/{sessionKey}/progress")
    public JsonResult<SessionProgressVO> getProgress(@PathVariable String sessionKey) {
        SessionProgressVO progress = sessionService.getSessionProgress(sessionKey);
        if (progress == null) {
            return JsonResult.error(40401, "会话不存在");
        }
        return JsonResult.success(progress);
    }

    /**
     * 结束会话
     */
    @Operation(summary = "结束会话")
    @Log(service = "讨论会话", businessType = BusinessType.UPDATE)
    // @PreAuthorize("@role.hasPermi('discuss:session:end')")
    @PutMapping("/{sessionKey}/end")
    public JsonResult<String> end(@PathVariable String sessionKey) {
        return json(sessionService.endSession(sessionKey));
    }

    /**
     * 获取会话列表（分页）
     */
    @Operation(summary = "获取会话列表（分页）")
    // @PreAuthorize("@role.hasPermi('discuss:session:list')")
    @GetMapping("/pageQuery")
    public JsonResult<TableDataInfo<DiscussSession>> pageQuery(DiscussSession session) {
        PageUtils.startPage();
        List<DiscussSession> list = sessionService.selectSessionList(session);
        return JsonResult.success(PageUtils.getDataTable(list));
    }

    /**
     * 根据会话ID获取详细信息
     */
    @Operation(summary = "根据会话ID获取详细信息")
    // @PreAuthorize("@role.hasPermi('discuss:session:query')")
    @GetMapping("/id/{sessionId}")
    public JsonResult<DiscussSession> getBySessionId(@PathVariable Long sessionId) {
        return JsonResult.success(sessionService.selectSessionById(sessionId));
    }

    /**
     * 删除会话
     */
    @Operation(summary = "删除会话")
    @Log(service = "讨论会话", businessType = BusinessType.DELETE)
    // @PreAuthorize("@role.hasPermi('discuss:session:remove')")
    @DeleteMapping("/{sessionIds}")
    public JsonResult<String> remove(@PathVariable Long[] sessionIds) {
        return json(sessionService.deleteSessionByIds(sessionIds));
    }
}
