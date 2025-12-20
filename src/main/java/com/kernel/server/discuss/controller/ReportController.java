package com.kernel.server.discuss.controller;

import com.kernel.framework.core.application.controller.TWTController;
import com.kernel.framework.core.application.domain.JsonResult;
import com.kernel.framework.core.application.page.TableDataInfo;
import com.kernel.framework.jdbc.web.utils.PageUtils;
import com.kernel.framework.log.annotation.Log;
import com.kernel.framework.log.enums.BusinessType;
import com.kernel.server.discuss.domain.dto.ReportGenerateRequest;
import com.kernel.server.discuss.domain.entity.DiscussReport;
import com.kernel.server.discuss.domain.vo.ReportGenerateVO;
import com.kernel.server.discuss.service.IReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 报告生成接口（v3）
 * 
 * @author kernel
 */
@Tag(description = "ReportController", name = "评价报告")
@RestController
@RequestMapping("/report")
public class ReportController extends TWTController {

    @Autowired
    private IReportService reportService;

    /**
     * 生成报告
     */
    @Operation(summary = "生成报告（v3）")
    @Log(service = "评价报告", businessType = BusinessType.INSERT)
    // @PreAuthorize("@role.hasPermi('discuss:report:generate')")
    @PostMapping("/generate")
    public JsonResult<ReportGenerateVO> generate(@Valid @RequestBody ReportGenerateRequest request) {
        return reportService.generateReport(request);
    }

    /**
     * 获取报告列表（分页）
     */
    @Operation(summary = "获取报告列表（分页）")
    // @PreAuthorize("@role.hasPermi('discuss:report:list')")
    @GetMapping("/pageQuery")
    public JsonResult<TableDataInfo<DiscussReport>> pageQuery(DiscussReport report) {
        PageUtils.startPage();
        List<DiscussReport> list = reportService.selectReportList(report);
        return JsonResult.success(PageUtils.getDataTable(list));
    }

    /**
     * 根据报告唯一标识获取详细信息
     */
    @Operation(summary = "根据报告唯一标识获取详细信息")
    // @PreAuthorize("@role.hasPermi('discuss:report:query')")
    @GetMapping("/{reportId}")
    public JsonResult<DiscussReport> getByReportId(@PathVariable String reportId) {
        return JsonResult.success(reportService.selectReportByReportId(reportId));
    }

    /**
     * 删除报告
     */
    @Operation(summary = "删除报告")
    @Log(service = "评价报告", businessType = BusinessType.DELETE)
    // @PreAuthorize("@role.hasPermi('discuss:report:remove')")
    @DeleteMapping("/ids/{ids}")
    public JsonResult<String> remove(@PathVariable Long[] ids) {
        return json(reportService.deleteReportByIds(ids));
    }
}
