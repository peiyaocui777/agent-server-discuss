package com.kernel.server.discuss.controller.api;

import com.kernel.api.discuss.domain.vo.ReportSummaryVO;
import com.kernel.api.discuss.domain.vo.SessionProgressVO;
import com.kernel.api.discuss.domain.vo.TopicInfoVO;
import com.kernel.framework.core.application.controller.TWTController;
import com.kernel.framework.core.domain.R;
import com.kernel.framework.security.annotation.AuthIgnore;
import com.kernel.server.discuss.domain.entity.DiscussReport;
import com.kernel.server.discuss.domain.entity.DiscussSession;
import com.kernel.server.discuss.domain.entity.DiscussTopic;
import com.kernel.server.discuss.service.IReportService;
import com.kernel.server.discuss.service.ISessionService;
import com.kernel.server.discuss.service.ITopicService;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 讨论服务内部API（供 Feign 调用）
 * 
 * @author kernel
 */
@Hidden
@Tag(description = "DiscussApi", name = "讨论服务内部API")
@RestController
@RequestMapping("/api/discuss")
public class DiscussApi extends TWTController {

    private static final Logger log = LoggerFactory.getLogger(DiscussApi.class);

    @Autowired
    private ISessionService sessionService;

    @Autowired
    private ITopicService topicService;

    @Autowired
    private IReportService reportService;

    /**
     * 根据 sessionKey 获取会话进度
     */
    @Operation(summary = "获取会话进度（内部API）")
    @AuthIgnore
    @GetMapping("/session/{sessionKey}/progress")
    public R<SessionProgressVO> getSessionProgress(@PathVariable("sessionKey") String sessionKey) {
        try {
            com.kernel.server.discuss.domain.vo.SessionProgressVO localVO = sessionService.getSessionProgress(sessionKey);
            if (localVO == null) {
                return R.fail("会话不存在");
            }
            // 转换为 API 模块的 VO
            SessionProgressVO apiVO = new SessionProgressVO();
            apiVO.setSessionKey(sessionKey);
            apiVO.setCurrentLevel(localVO.getCurrentLevel());
            apiVO.setCurrentQuestionIndex(localVO.getCurrentQuestionIndex());
            apiVO.setLevelStatus(localVO.getLevelStatus());
            apiVO.setCoveredPoints(localVO.getCoveredPoints());
            apiVO.setLastActiveAt(localVO.getLastActiveAt());
            apiVO.setStatus(localVO.getStatus());
            return R.ok(apiVO);
        } catch (Exception e) {
            log.error("获取会话进度异常：sessionKey={}", sessionKey, e);
            return R.fail("获取会话进度异常：" + e.getMessage());
        }
    }

    /**
     * 根据主题ID获取主题信息
     */
    @Operation(summary = "获取主题信息（内部API）")
    @AuthIgnore
    @GetMapping("/topic/{topicId}")
    public R<TopicInfoVO> getTopicInfo(@PathVariable("topicId") Long topicId) {
        try {
            DiscussTopic topic = topicService.selectTopicById(topicId);
            if (topic == null) {
                return R.fail("主题不存在");
            }
            TopicInfoVO vo = new TopicInfoVO();
            vo.setTopicId(topic.getTopicId());
            vo.setTopicName(topic.getTopicName());
            vo.setLearningGoal(topic.getLearningGoal());
            vo.setTeacherId(topic.getTeacherId());
            vo.setStatus(topic.getStatus());
            vo.setFrameworkVersion(topic.getFrameworkVersion());
            vo.setCreateTime(topic.getCreateTime());
            return R.ok(vo);
        } catch (Exception e) {
            log.error("获取主题信息异常：topicId={}", topicId, e);
            return R.fail("获取主题信息异常：" + e.getMessage());
        }
    }

    /**
     * 根据报告ID获取报告摘要
     */
    @Operation(summary = "获取报告摘要（内部API）")
    @AuthIgnore
    @GetMapping("/report/{reportId}")
    public R<ReportSummaryVO> getReportSummary(@PathVariable("reportId") String reportId) {
        try {
            DiscussReport report = reportService.selectReportByReportId(reportId);
            if (report == null) {
                return R.fail("报告不存在");
            }
            return R.ok(convertToReportSummaryVO(report));
        } catch (Exception e) {
            log.error("获取报告摘要异常：reportId={}", reportId, e);
            return R.fail("获取报告摘要异常：" + e.getMessage());
        }
    }

    /**
     * 批量查询报告摘要
     */
    @Operation(summary = "批量查询报告摘要（内部API）")
    @AuthIgnore
    @PostMapping("/report/batch")
    public R<List<ReportSummaryVO>> getReportSummaryBatch(@RequestBody List<String> reportIds) {
        try {
            List<ReportSummaryVO> result = new ArrayList<>();
            for (String reportId : reportIds) {
                DiscussReport report = reportService.selectReportByReportId(reportId);
                if (report != null) {
                    result.add(convertToReportSummaryVO(report));
                }
            }
            return R.ok(result);
        } catch (Exception e) {
            log.error("批量查询报告摘要异常：reportIds={}", reportIds, e);
            return R.fail("批量查询报告摘要异常：" + e.getMessage());
        }
    }

    /**
     * 转换报告实体为摘要VO
     */
    private ReportSummaryVO convertToReportSummaryVO(DiscussReport report) {
        ReportSummaryVO vo = new ReportSummaryVO();
        vo.setReportId(report.getReportId());
        vo.setSessionId(report.getSessionId());
        vo.setTopicId(report.getTopicId());
        vo.setStudentId(report.getStudentId());
        vo.setTotalRounds(report.getTotalRounds());
        vo.setMaxLevel(report.getMaxLevel());
        vo.setOverallScore(report.getOverallScore());
        vo.setGradeLevel(report.getGradeLevel());
        vo.setStatus(report.getStatus());
        vo.setCreateTime(report.getCreateTime());
        return vo;
    }
}

