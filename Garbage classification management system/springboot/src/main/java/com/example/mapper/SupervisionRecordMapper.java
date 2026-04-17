package com.example.mapper;

import com.example.entity.SupervisionRecord;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface SupervisionRecordMapper {

    int insert(SupervisionRecord supervisionRecord);

    void updateById(SupervisionRecord supervisionRecord);

    void deleteById(Integer id);

    @Select("select * from supervision_record where id = #{id}")
    SupervisionRecord selectById(Integer id);

    List<SupervisionRecord> selectAll(SupervisionRecord supervisionRecord);

    @Select("select * from supervision_record where user_id = #{userId} order by create_time desc")
    List<SupervisionRecord> selectByUserId(Integer userId);

    @Select("select * from supervision_record where supervisor_id = #{supervisorId} order by create_time desc")
    List<SupervisionRecord> selectBySupervisorId(Integer supervisorId);
}