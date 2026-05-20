package com.example.mapper;

import com.example.entity.GarbageStation;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface GarbageStationMapper {

    int insert(GarbageStation station);

    void updateById(GarbageStation station);

    void deleteById(Integer id);

    @Select("select * from `garbage_station` where id = #{id}")
    GarbageStation selectById(Integer id);

    List<GarbageStation> selectAll(GarbageStation station);

}
