package com.kernel.server.discuss.service;

import com.kernel.framework.core.application.domain.JsonResult;
import com.kernel.server.discuss.domain.dto.ReportGenerateRequest;
import com.kernel.server.discuss.domain.entity.DiscussReport;
import com.kernel.server.discuss.domain.vo.ReportGenerateVO;

import java.util.List;

/**
 * 报告服务接口
 * 
 * @author kernel
 */
public interface IReportService {

    /**
     * 生成报告（调用 Dify 工作流 C）
     */
    JsonResult<ReportGenerateVO> generateReport(ReportGenerateRequest request);

    /**
     * 查询报告列表（分页）
     */
    List<DiscussReport> selectReportList(DiscussReport report);

    /**
     * 根据报告ID查询报告详情
     */
    DiscussReport selectReportById(Long id);

    /**
     * 根据报告唯一标识查询报告详情
     */
    DiscussReport selectReportByReportId(String reportId);

    /**
     * 批量删除报告
     */
    int deleteReportByIds(Long[] ids);
}
