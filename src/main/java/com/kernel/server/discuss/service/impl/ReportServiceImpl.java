package com.kernel.server.discuss.service.impl;

import com.kernel.framework.core.application.domain.JsonResult;
import com.kernel.framework.utils.StrUtils;
import com.kernel.server.discuss.domain.dto.ReportGenerateRequest;
import com.kernel.server.discuss.domain.entity.DiscussReport;
import com.kernel.server.discuss.domain.entity.DiscussSession;
import com.kernel.server.discuss.domain.vo.ReportGenerateVO;
import com.kernel.server.discuss.mapper.DiscussReportMapper;
import com.kernel.server.discuss.mapper.DiscussSessionMapper;
import com.kernel.server.discuss.service.IReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * 报告服务实现（v3）
 * 
 * @author kernel
 */
@Service
public class ReportServiceImpl implements IReportService {

    private static final String STATUS_SUCCESS = "success";

    @Autowired
    private DiscussReportMapper reportMapper;

    @Autowired
    private DiscussSessionMapper sessionMapper;

    @Override
    public JsonResult<ReportGenerateVO> generateReport(ReportGenerateRequest request) {
        if (request == null || StrUtils.isEmpty(request.getSessionKey())) {
            return JsonResult.error(40001, "缺少必填参数 sessionKey");
        }

        // 查询会话
        DiscussSession session = sessionMapper.selectSessionBySessionKey(request.getSessionKey());
        if (session == null) {
            return JsonResult.error(40401, "会话不存在");
        }

        // TODO: 调用 Dify 工作流 C 生成报告
        // 当前为模拟实现

        String mockReportContent = "# 学习评价报告\n\n## 学习概览\n...\n\n## 能力评估\n...\n\n## 学习诊断\n...\n\n## 学习建议\n...";
        String mockReportJson = "{\"overallScore\":75,\"gradeLevel\":\"Good\",\"levels\":[]}";

        DiscussReport report = new DiscussReport();
        report.setReportId("rpt_" + UUID.randomUUID().toString().replace("-", "").substring(0, 16));
        report.setSessionId(session.getSessionId());
        report.setTopicId(session.getTopicId());
        report.setStudentId(session.getStudentId());
        report.setReportContent(mockReportContent);
        report.setReportJson(mockReportJson);
        report.setLevelScores("{}");
        report.setTotalRounds(session.getRoundCount() != null ? session.getRoundCount() : 0);
        report.setTotalNodes(0);
        report.setMaxLevel(session.getCurrentLevel() != null ? session.getCurrentLevel() : 1);
        report.setCorrectionCount(0);
        report.setOffTopicCount(0);
        report.setNodeCoverageRate(BigDecimal.ZERO);
        report.setOverallScore(new BigDecimal("75.00"));
        report.setGradeLevel("Good");
        report.setStatus(STATUS_SUCCESS);

        int rows = reportMapper.insertReport(report);
        if (rows <= 0) {
            return JsonResult.error("生成报告失败");
        }

        ReportGenerateVO vo = new ReportGenerateVO();
        vo.setReportId(report.getReportId());
        vo.setReportContent(report.getReportContent());
        vo.setReportJson(report.getReportJson());
        vo.setOverallScore(report.getOverallScore());
        vo.setGradeLevel(report.getGradeLevel());
        vo.setStatus(report.getStatus());

        return JsonResult.success(vo);
    }

    @Override
    public List<DiscussReport> selectReportList(DiscussReport report) {
        return reportMapper.selectReportList(report);
    }

    @Override
    public DiscussReport selectReportById(Long id) {
        return reportMapper.selectReportById(id);
    }

    @Override
    public DiscussReport selectReportByReportId(String reportId) {
        return reportMapper.selectReportByReportId(reportId);
    }

    @Override
    public int deleteReportByIds(Long[] ids) {
        return reportMapper.deleteReportByIds(ids);
    }
}
