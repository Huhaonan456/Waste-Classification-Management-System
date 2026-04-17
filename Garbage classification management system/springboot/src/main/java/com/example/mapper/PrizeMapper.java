package com.example.mapper;

import com.example.entity.Prize;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface PrizeMapper {

    int insert(Prize prize);

    void updateById(Prize prize);

    void deleteById(Integer id);

    @Select("select * from prize where id = #{id}")
    Prize selectById(Integer id);

    List<Prize> selectAll(Prize prize);

    @Select("select * from prize where status = 1")
    List<Prize> selectActivePrizes();
}