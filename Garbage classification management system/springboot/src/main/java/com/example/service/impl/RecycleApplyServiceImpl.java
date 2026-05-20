package com.example.service.impl;

import com.example.entity.PointsRecord;
import com.example.entity.RecycleApply;
import com.example.mapper.PointsRecordMapper;
import com.example.mapper.RecycleApplyMapper;
import com.example.service.RecycleApplyService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class RecycleApplyServiceImpl implements RecycleApplyService {

    @Resource
    private RecycleApplyMapper recycleApplyMapper;

    @Resource
    private PointsRecordMapper pointsRecordMapper;

    private static final Map<String, Integer> POINTS_PER_ITEM = new HashMap<>();
    static {
        POINTS_PER_ITEM.put("瓶子", 3);
        POINTS_PER_ITEM.put("电池", 5);
        POINTS_PER_ITEM.put("衣服", 10);
    }

    @Override
    public void add(RecycleApply recycleApply) {
        recycleApply.setCreateTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        recycleApply.setStatus("待审核");
        
        Integer pointsPerItem = POINTS_PER_ITEM.getOrDefault(recycleApply.getGarbageType(), 3);
        recycleApply.setExpectedPoints(recycleApply.getQuantity() * pointsPerItem);
        
        recycleApplyMapper.insert(recycleApply);
    }

    @Override
    public void update(RecycleApply recycleApply) {
        recycleApplyMapper.updateById(recycleApply);
    }

    @Override
    public void delete(Integer id) {
        recycleApplyMapper.deleteById(id);
    }

    @Override
    public RecycleApply selectById(Integer id) {
        return recycleApplyMapper.selectById(id);
    }

    @Override
    public List<RecycleApply> selectAll(RecycleApply recycleApply) {
        return recycleApplyMapper.selectAll(recycleApply);
    }

    @Override
    public List<RecycleApply> selectByUserId(Integer userId) {
        return recycleApplyMapper.selectByUserId(userId);
    }

    @Override
    @Transactional
    public Map<String, Object> review(Integer id, String status, Integer actualPoints, String comment) {
        Map<String, Object> result = new HashMap<>();
        
        RecycleApply apply = recycleApplyMapper.selectById(id);
        if (apply == null) {
            result.put("success", false);
            result.put("message", "申请记录不存在");
            return result;
        }

        apply.setStatus(status);
        apply.setReviewComment(comment);
        apply.setActualPoints(actualPoints);
        apply.setReviewTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        recycleApplyMapper.updateById(apply);

        if ("通过".equals(status) && actualPoints != null && actualPoints > 0) {
            PointsRecord pointsRecord = new PointsRecord();
            pointsRecord.setUserId(apply.getUserId());
            pointsRecord.setUserName(apply.getUserName());
            pointsRecord.setPoints(actualPoints);
            pointsRecord.setType("回收奖励");
            pointsRecord.setDescription("回收" + apply.getGarbageType() + "x" + apply.getQuantity() + "，审核通过");
            pointsRecord.setCreateTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            Integer currentBalance = pointsRecordMapper.selectTotalPoints(apply.getUserId());
            if (currentBalance == null) {
                currentBalance = 0;
            }
            pointsRecord.setBalance(currentBalance + actualPoints);
            pointsRecordMapper.insert(pointsRecord);

            result.put("balance", pointsRecord.getBalance());
        }

        result.put("success", true);
        result.put("message", "审核完成");
        return result;
    }
}