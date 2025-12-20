package com.kernel.server.discuss.service;

import com.kernel.framework.core.application.domain.JsonResult;
import com.kernel.server.discuss.domain.dto.SessionStartRequest;
import com.kernel.server.discuss.domain.entity.DiscussSession;
import com.kernel.server.discuss.domain.vo.SessionProgressVO;
import com.kernel.server.discuss.domain.vo.SessionStartVO;

import java.util.List;

/**
 * 会话服务接口
 * 
 * @author kernel
 */
public interface ISessionService {

    /**
     * 创建或恢复会话
     */
    JsonResult<SessionStartVO> startSession(SessionStartRequest request);

    /**
     * 查询会话进度
     */
    SessionProgressVO getSessionProgress(String sessionKey);

    /**
     * 结束会话
     */
    int endSession(String sessionKey);

    /**
     * 查询会话列表（分页）
     */
    List<DiscussSession> selectSessionList(DiscussSession session);

    /**
     * 根据会话ID查询会话详情
     */
    DiscussSession selectSessionById(Long sessionId);

    /**
     * 根据会话标识查询会话详情
     */
    DiscussSession selectSessionBySessionKey(String sessionKey);

    /**
     * 批量删除会话
     */
    int deleteSessionByIds(Long[] sessionIds);
}
