package com.kernel.server.discuss.mapper;

import com.kernel.server.discuss.domain.entity.DiscussReport;

import java.util.List;

/**
 * 评价报告Mapper
 * 
 * @author kernel
 */
public interface DiscussReportMapper {

    /**
     * 插入报告
     */
    int insertReport(DiscussReport report);

    /**
     * 查询报告列表
     */
    List<DiscussReport> selectReportList(DiscussReport report);

    /**
     * 根据报告ID查询报告
     */
    DiscussReport selectReportById(Long id);

    /**
     * 根据报告唯一标识查询报告
     */
    DiscussReport selectReportByReportId(String reportId);

    /**
     * 根据会话ID查询报告
     */
    DiscussReport selectReportBySessionId(Long sessionId);

    /**
     * 批量删除报告
     */
    int deleteReportByIds(Long[] ids);
}
