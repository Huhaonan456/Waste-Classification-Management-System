package com.example.mapper;

import com.example.entity.GarbageKnowledge;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface GarbageKnowledgeMapper {

    int insert(GarbageKnowledge garbageKnowledge);

    void updateById(GarbageKnowledge garbageKnowledge);

    void deleteById(Integer id);

    @Select("select * from `garbage_knowledge` where id = #{id}")
    GarbageKnowledge selectById(Integer id);

    List<GarbageKnowledge> selectAll(GarbageKnowledge garbageKnowledge);

}
