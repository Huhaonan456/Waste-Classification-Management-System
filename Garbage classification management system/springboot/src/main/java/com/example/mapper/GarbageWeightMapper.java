package com.example.mapper;

import com.example.entity.GarbageWeight;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.List;

public interface GarbageWeightMapper {

    int insert(GarbageWeight garbageWeight);

    void updateById(GarbageWeight garbageWeight);

    void deleteById(Integer id);

    @Select("select * from garbage_weight where id = #{id}")
    GarbageWeight selectById(Integer id);

    List<GarbageWeight> selectAll(GarbageWeight garbageWeight);

    @Select("select COALESCE(SUM(dry_weight), 0) from garbage_weight")
    BigDecimal sumDryWeight();

    @Select("select COALESCE(SUM(wet_weight), 0) from garbage_weight")
    BigDecimal sumWetWeight();

    @Select("select COALESCE(SUM(recyclable_weight), 0) from garbage_weight")
    BigDecimal sumRecyclableWeight();

    @Select("select COALESCE(SUM(total_weight), 0) from garbage_weight")
    BigDecimal sumTotalWeight();

    @Select("select user_id, user_name, COALESCE(SUM(total_weight), 0) as total_weight from garbage_weight group by user_id, user_name order by total_weight desc")
    List<GarbageWeight> selectByUserTotal();
}