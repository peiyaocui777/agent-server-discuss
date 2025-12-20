package com.kernel.server.discuss.mapper;

import com.kernel.server.discuss.domain.entity.OutlineQuestion;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 问题展开表Mapper
 * 
 * @author kernel
 */
@Mapper
public interface OutlineQuestionMapper {

    /**
     * 根据大纲ID、层级、问题序号查询问题
     */
    @Select("SELECT id, outline_id, level, question_index, level_name, level_goal, " +
            "question_text, question_intent, expected_points::text as expected_points_json, " +
            "total_questions_in_level, created_at " +
            "FROM outline_questions " +
            "WHERE outline_id = #{outlineId} AND level = #{level} AND question_index = #{questionIndex}")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "outline_id", property = "outlineId"),
            @Result(column = "level", property = "level"),
            @Result(column = "question_index", property = "questionIndex"),
            @Result(column = "level_name", property = "levelName"),
            @Result(column = "level_goal", property = "levelGoal"),
            @Result(column = "question_text", property = "questionText"),
            @Result(column = "question_intent", property = "questionIntent"),
            @Result(column = "expected_points_json", property = "expectedPointsJson"),
            @Result(column = "total_questions_in_level", property = "totalQuestionsInLevel"),
            @Result(column = "created_at", property = "createdAt")
    })
    OutlineQuestion selectByPosition(@Param("outlineId") Long outlineId,
                                     @Param("level") Integer level,
                                     @Param("questionIndex") Integer questionIndex);

    /**
     * 查询指定层级的问题数量
     */
    @Select("SELECT COUNT(*) FROM outline_questions WHERE outline_id = #{outlineId} AND level = #{level}")
    Integer selectCountByLevel(@Param("outlineId") Long outlineId, @Param("level") Integer level);

    /**
     * 查询大纲的所有问题
     */
    @Select("SELECT id, outline_id, level, question_index, level_name, level_goal, " +
            "question_text, question_intent, expected_points::text as expected_points_json, " +
            "total_questions_in_level, created_at " +
            "FROM outline_questions WHERE outline_id = #{outlineId} " +
            "ORDER BY level, question_index")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "outline_id", property = "outlineId"),
            @Result(column = "level", property = "level"),
            @Result(column = "question_index", property = "questionIndex"),
            @Result(column = "level_name", property = "levelName"),
            @Result(column = "level_goal", property = "levelGoal"),
            @Result(column = "question_text", property = "questionText"),
            @Result(column = "question_intent", property = "questionIntent"),
            @Result(column = "expected_points_json", property = "expectedPointsJson"),
            @Result(column = "total_questions_in_level", property = "totalQuestionsInLevel"),
            @Result(column = "created_at", property = "createdAt")
    })
    List<OutlineQuestion> selectByOutlineId(@Param("outlineId") Long outlineId);

    /**
     * 查询指定层级的所有问题
     */
    @Select("SELECT id, outline_id, level, question_index, level_name, level_goal, " +
            "question_text, question_intent, expected_points::text as expected_points_json, " +
            "total_questions_in_level, created_at " +
            "FROM outline_questions WHERE outline_id = #{outlineId} AND level = #{level} " +
            "ORDER BY question_index")
    @Results({
            @Result(column = "id", property = "id"),
            @Result(column = "outline_id", property = "outlineId"),
            @Result(column = "level", property = "level"),
            @Result(column = "question_index", property = "questionIndex"),
            @Result(column = "level_name", property = "levelName"),
            @Result(column = "level_goal", property = "levelGoal"),
            @Result(column = "question_text", property = "questionText"),
            @Result(column = "question_intent", property = "questionIntent"),
            @Result(column = "expected_points_json", property = "expectedPointsJson"),
            @Result(column = "total_questions_in_level", property = "totalQuestionsInLevel"),
            @Result(column = "created_at", property = "createdAt")
    })
    List<OutlineQuestion> selectByLevel(@Param("outlineId") Long outlineId, @Param("level") Integer level);

    /**
     * 插入问题
     */
    @Insert("INSERT INTO outline_questions (outline_id, level, question_index, level_name, level_goal, " +
            "question_text, question_intent, expected_points, total_questions_in_level) " +
            "VALUES (#{outlineId}, #{level}, #{questionIndex}, #{levelName}, #{levelGoal}, " +
            "#{questionText}, #{questionIntent}, #{expectedPointsJson}::jsonb, #{totalQuestionsInLevel})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(OutlineQuestion question);

    /**
     * 批量插入问题
     */
    @Insert("<script>" +
            "INSERT INTO outline_questions (outline_id, level, question_index, level_name, level_goal, " +
            "question_text, question_intent, expected_points, total_questions_in_level) VALUES " +
            "<foreach collection='list' item='q' separator=','>" +
            "(#{q.outlineId}, #{q.level}, #{q.questionIndex}, #{q.levelName}, #{q.levelGoal}, " +
            "#{q.questionText}, #{q.questionIntent}, #{q.expectedPointsJson}::jsonb, #{q.totalQuestionsInLevel})" +
            "</foreach>" +
            "</script>")
    int batchInsert(@Param("list") List<OutlineQuestion> questions);

    /**
     * 删除大纲的所有问题
     */
    @Delete("DELETE FROM outline_questions WHERE outline_id = #{outlineId}")
    int deleteByOutlineId(@Param("outlineId") Long outlineId);
}

