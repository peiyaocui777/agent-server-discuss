package com.kernel.server.discuss.mapper;

import com.kernel.server.discuss.domain.entity.ConversationTurn;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 对话轮次Mapper
 * 
 * @author kernel
 */
public interface ConversationTurnMapper {

    /**
     * 插入对话轮次
     */
    int insertTurn(ConversationTurn turn);

    /**
     * 查询对话轮次列表
     */
    List<ConversationTurn> selectTurnList(ConversationTurn turn);

    /**
     * 根据会话ID查询对话历史
     */
    List<ConversationTurn> selectTurnsBySessionId(@Param("sessionId") Long sessionId);

    /**
     * 根据会话ID查询对话历史（分页用）
     */
    List<ConversationTurn> selectTurnsBySessionIdStr(@Param("sessionId") String sessionId);

    /**
     * 根据轮次ID查询详情
     */
    ConversationTurn selectTurnById(Long turnId);

    /**
     * 查询会话最新轮次编号
     */
    Integer selectMaxRoundNumber(@Param("sessionId") Long sessionId);

    /**
     * 查询会话最近N轮对话
     */
    List<ConversationTurn> selectRecentTurns(@Param("sessionId") Long sessionId, @Param("limit") int limit);
}

