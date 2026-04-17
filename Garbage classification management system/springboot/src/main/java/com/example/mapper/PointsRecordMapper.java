package com.example.mapper;

import com.example.entity.PointsRecord;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface PointsRecordMapper {

    int insert(PointsRecord pointsRecord);

    void updateById(PointsRecord pointsRecord);

    void deleteById(Integer id);

    @Select("select * from points_record where id = #{id}")
    PointsRecord selectById(Integer id);

    List<PointsRecord> selectAll(PointsRecord pointsRecord);

    @Select("select COALESCE(SUM(points), 0) from points_record where user_id = #{userId}")
    Integer selectTotalPoints(Integer userId);

    @Select("select * from points_record where user_id = #{userId} order by create_time desc")
    List<PointsRecord> selectByUserId(Integer userId);
}