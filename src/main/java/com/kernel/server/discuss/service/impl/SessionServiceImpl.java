package com.kernel.server.discuss.service.impl;

import com.kernel.framework.core.application.domain.JsonResult;
import com.kernel.framework.redis.service.RedisUtils;
import com.kernel.framework.security.utils.SecurityUtils;
import com.kernel.server.discuss.constants.DiscussCacheConstants;
import com.kernel.server.discuss.domain.dto.SessionStartRequest;
import com.kernel.server.discuss.domain.entity.DiscussOutline;
import com.kernel.server.discuss.domain.entity.DiscussSession;
import com.kernel.server.discuss.domain.entity.DiscussTopic;
import com.kernel.server.discuss.domain.vo.SessionProgressVO;
import com.kernel.server.discuss.domain.vo.SessionStartVO;
import com.kernel.server.discuss.mapper.DiscussOutlineMapper;
import com.kernel.server.discuss.mapper.DiscussSessionMapper;
import com.kernel.server.discuss.mapper.DiscussTopicMapper;
import com.kernel.server.discuss.service.ISessionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * 会话服务实现（v3）
 * 
 * @author kernel
 */
@Service
public class SessionServiceImpl implements ISessionService {

    private static final Logger log = LoggerFactory.getLogger(SessionServiceImpl.class);

    private static final String STATUS_ACTIVE = "active";
    private static final String STATUS_COMPLETED = "completed";

    @Autowired
    private DiscussSessionMapper sessionMapper;

    @Autowired
    private DiscussTopicMapper topicMapper;

    @Autowired
    private DiscussOutlineMapper outlineMapper;

    @Override
    public JsonResult<SessionStartVO> startSession(SessionStartRequest request) {
        if (request == null || request.getTopicId() == null) {
            return JsonResult.error(40001, "缺少必填参数 topicId");
        }

        Long studentId = SecurityUtils.getUserId();
        Long topicId = request.getTopicId();

        // 检查主题是否存在
        DiscussTopic topic = topicMapper.selectTopicById(topicId);
        if (topic == null) {
            return JsonResult.error(40401, "主题不存在");
        }

        // 检查是否有活跃会话
        if (Boolean.TRUE.equals(request.getResumeIfExists())) {
            DiscussSession existingSession = sessionMapper.selectActiveSessionByStudentAndTopic(studentId, topicId);
            if (existingSession != null) {
                SessionStartVO vo = new SessionStartVO(
                    existingSession.getSessionId(),
                    existingSession.getSessionKey(),
                    existingSession.getCurrentLevel(),
                    existingSession.getCurrentQuestionIndex(),
                    existingSession.getStatus()
                );
                return JsonResult.success(vo);
            }
        }

        // 获取主题对应的大纲
        List<DiscussOutline> outlines = outlineMapper.selectOutlineByTopicId(topicId);
        Long outlineId = null;
        if (outlines != null && !outlines.isEmpty()) {
            outlineId = outlines.get(0).getOutlineId();
        }

        // 创建新会话
        DiscussSession session = new DiscussSession();
        session.setSessionCode(UUID.randomUUID().toString());
        session.setSessionKey("sess_" + UUID.randomUUID().toString().replace("-", "").substring(0, 16));
        session.setTopicId(topicId);
        session.setOutlineId(outlineId);
        session.setStudentId(studentId);
        session.setCurrentLevel(1);
        session.setCurrentQuestionIndex(1);
        session.setAttemptsOnCurrentQuestion(0);
        session.setRoundCount(0);
        session.setCoveredPoints("{}");
        session.setLevelStatus("{}");
        session.setStatus(STATUS_ACTIVE);

        int rows = sessionMapper.insertSession(session);
        if (rows <= 0 || session.getSessionId() == null) {
            return JsonResult.error("创建会话失败");
        }

        SessionStartVO vo = new SessionStartVO(
            session.getSessionId(),
            session.getSessionKey(),
            session.getCurrentLevel(),
            session.getCurrentQuestionIndex(),
            session.getStatus()
        );
        return JsonResult.success(vo);
    }

    @Override
    public SessionProgressVO getSessionProgress(String sessionKey) {
        // 使用带缓存的查询方法
        DiscussSession session = selectSessionBySessionKey(sessionKey);
        if (session == null) {
            return null;
        }

        SessionProgressVO vo = new SessionProgressVO();
        vo.setCurrentLevel(session.getCurrentLevel());
        vo.setCurrentQuestionIndex(session.getCurrentQuestionIndex());
        vo.setLevelStatus(session.getLevelStatus());
        vo.setCoveredPoints(session.getCoveredPoints());
        vo.setLastActiveAt(session.getLastActiveAt());
        vo.setStatus(session.getStatus());
        return vo;
    }

    @Override
    public int endSession(String sessionKey) {
        DiscussSession session = sessionMapper.selectSessionBySessionKey(sessionKey);
        if (session == null) {
            return 0;
        }

        DiscussSession updateSession = new DiscussSession();
        updateSession.setSessionId(session.getSessionId());
        updateSession.setStatus(STATUS_COMPLETED);
        updateSession.setCompletedAt(LocalDateTime.now());
        int rows = sessionMapper.updateSession(updateSession);

        // 清除会话缓存
        if (rows > 0) {
            clearSessionCache(sessionKey);
            log.debug("[SessionService] 会话结束，缓存已清除: sessionKey={}", sessionKey);
        }

        return rows;
    }

    /**
     * 清除会话相关缓存
     */
    private void clearSessionCache(String sessionKey) {
        if (sessionKey == null || sessionKey.isEmpty()) {
            return;
        }
        RedisUtils.deleteObject(DiscussCacheConstants.SESSION_KEY + sessionKey);
        RedisUtils.deleteObject(DiscussCacheConstants.SESSION_PROGRESS_KEY + sessionKey);
    }

    /**
     * 刷新会话缓存（更新后重新缓存）
     */
    public void refreshSessionCache(String sessionKey) {
        if (sessionKey == null || sessionKey.isEmpty()) {
            return;
        }
        // 先删除旧缓存
        String cacheKey = DiscussCacheConstants.SESSION_KEY + sessionKey;
        RedisUtils.deleteObject(cacheKey);
        
        // 重新查询并缓存
        DiscussSession session = sessionMapper.selectSessionBySessionKey(sessionKey);
        if (session != null && STATUS_ACTIVE.equals(session.getStatus())) {
            RedisUtils.setCacheObject(cacheKey, session, 
                DiscussCacheConstants.SESSION_TTL_SECONDS, TimeUnit.SECONDS);
        }
    }

    @Override
    public List<DiscussSession> selectSessionList(DiscussSession session) {
        return sessionMapper.selectSessionList(session);
    }

    @Override
    public DiscussSession selectSessionById(Long sessionId) {
        return sessionMapper.selectSessionById(sessionId);
    }

    @Override
    public DiscussSession selectSessionBySessionKey(String sessionKey) {
        if (sessionKey == null || sessionKey.isEmpty()) {
            return null;
        }

        String cacheKey = DiscussCacheConstants.SESSION_KEY + sessionKey;

        // 1. 尝试从缓存获取
        DiscussSession cached = RedisUtils.getCacheObject(cacheKey);
        if (cached != null) {
            log.debug("[SessionService] 缓存命中: sessionKey={}", sessionKey);
            return cached;
        }

        // 2. 查询数据库
        DiscussSession session = sessionMapper.selectSessionBySessionKey(sessionKey);

        // 3. 写入缓存（仅活跃会话缓存）
        if (session != null && STATUS_ACTIVE.equals(session.getStatus())) {
            RedisUtils.setCacheObject(cacheKey, session, 
                DiscussCacheConstants.SESSION_TTL_SECONDS, TimeUnit.SECONDS);
            log.debug("[SessionService] 缓存写入: sessionKey={}", sessionKey);
        }

        return session;
    }

    @Override
    public int deleteSessionByIds(Long[] sessionIds) {
        // 删除前先查询 sessionKey 用于清除缓存
        for (Long sessionId : sessionIds) {
            DiscussSession session = sessionMapper.selectSessionById(sessionId);
            if (session != null && session.getSessionKey() != null) {
                clearSessionCache(session.getSessionKey());
            }
        }
        return sessionMapper.deleteSessionByIds(sessionIds);
    }
}
