package com.example.mapper;

import com.example.entity.RecycleApply;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface RecycleApplyMapper {

    int insert(RecycleApply recycleApply);

    void updateById(RecycleApply recycleApply);

    void deleteById(Integer id);

    RecycleApply selectById(Integer id);

    List<RecycleApply> selectAll(RecycleApply recycleApply);

    List<RecycleApply> selectByUserId(Integer userId);
}