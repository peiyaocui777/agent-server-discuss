package com.kernel.server.discuss.service;

import com.kernel.framework.core.application.domain.JsonResult;
import com.kernel.server.discuss.domain.dto.OutlineGenerateRequest;
import com.kernel.server.discuss.domain.entity.DiscussOutline;
import com.kernel.server.discuss.domain.vo.OutlineGenerateVO;

import java.util.List;

/**
 * 大纲服务接口
 * 
 * @author kernel
 */
public interface IOutlineService {

    /**
     * 生成大纲（调用 Dify 工作流 A）
     */
    JsonResult<OutlineGenerateVO> generateOutline(OutlineGenerateRequest request);

    /**
     * 查询大纲列表（分页）
     */
    List<DiscussOutline> selectOutlineList(DiscussOutline outline);

    /**
     * 根据大纲ID查询大纲详情
     */
    DiscussOutline selectOutlineById(Long outlineId);

    /**
     * 根据主题ID查询大纲列表
     */
    List<DiscussOutline> selectOutlineByTopicId(Long topicId);

    /**
     * 批量删除大纲
     */
    int deleteOutlineByIds(Long[] outlineIds);
}
