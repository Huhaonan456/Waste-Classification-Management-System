package com.example.mapper;

import com.example.entity.GarbageGuide;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface GarbageGuideMapper {

    int insert(GarbageGuide garbageGuide);

    void updateById(GarbageGuide garbageGuide);

    void deleteById(Integer id);

    @Select("select * from `garbage_guide` where id = #{id}")
    GarbageGuide selectById(Integer id);

    List<GarbageGuide> selectAll(GarbageGuide garbageGuide);

}
