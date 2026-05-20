package com.example.service;

import com.example.entity.RecycleApply;

import java.util.List;
import java.util.Map;

public interface RecycleApplyService {

    void add(RecycleApply recycleApply);

    void update(RecycleApply recycleApply);

    void delete(Integer id);

    RecycleApply selectById(Integer id);

    List<RecycleApply> selectAll(RecycleApply recycleApply);

    List<RecycleApply> selectByUserId(Integer userId);

    Map<String, Object> review(Integer id, String status, Integer actualPoints, String comment);
}