package com.kernel.server.discuss.mapper;

import com.kernel.server.discuss.domain.entity.DiscussSession;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 讨论会话Mapper
 * 
 * @author kernel
 */
public interface DiscussSessionMapper {

    /**
     * 插入会话
     */
    int insertSession(DiscussSession session);

    /**
     * 修改会话
     */
    int updateSession(DiscussSession session);

    /**
     * 查询会话列表
     */
    List<DiscussSession> selectSessionList(DiscussSession session);

    /**
     * 根据会话ID查询会话
     */
    DiscussSession selectSessionById(Long sessionId);

    /**
     * 根据会话标识查询会话
     */
    DiscussSession selectSessionBySessionKey(String sessionKey);

    /**
     * 根据学生ID和主题ID查询活跃会话
     */
    DiscussSession selectActiveSessionByStudentAndTopic(@Param("studentId") Long studentId, @Param("topicId") Long topicId);

    /**
     * 批量删除会话
     */
    int deleteSessionByIds(Long[] sessionIds);
}
