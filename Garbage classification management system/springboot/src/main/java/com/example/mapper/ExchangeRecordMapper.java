package com.example.mapper;

import com.example.entity.ExchangeRecord;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface ExchangeRecordMapper {

    int insert(ExchangeRecord exchangeRecord);

    void updateById(ExchangeRecord exchangeRecord);

    void deleteById(Integer id);

    @Select("select * from exchange_record where id = #{id}")
    ExchangeRecord selectById(Integer id);

    List<ExchangeRecord> selectAll(ExchangeRecord exchangeRecord);

    @Select("select * from exchange_record where user_id = #{userId} order by create_time desc")
    List<ExchangeRecord> selectByUserId(Integer userId);
}