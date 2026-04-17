package com.example.service;

import com.example.entity.PointsRecord;
import com.example.mapper.PointsRecordMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PointsRecordService {

    @Resource
    private PointsRecordMapper pointsRecordMapper;

    public void add(PointsRecord pointsRecord) {
        pointsRecord.setCreateTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        Integer currentBalance = pointsRecordMapper.selectTotalPoints(pointsRecord.getUserId());
        if (currentBalance == null) {
            currentBalance = 0;
        }
        pointsRecord.setBalance(currentBalance + pointsRecord.getPoints());
        pointsRecordMapper.insert(pointsRecord);
    }

    public void updateById(PointsRecord pointsRecord) {
        pointsRecordMapper.updateById(pointsRecord);
    }

    public void deleteById(Integer id) {
        pointsRecordMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            pointsRecordMapper.deleteById(id);
        }
    }

    public PointsRecord selectById(Integer id) {
        return pointsRecordMapper.selectById(id);
    }

    public List<PointsRecord> selectAll(PointsRecord pointsRecord) {
        return pointsRecordMapper.selectAll(pointsRecord);
    }

    public PageInfo<PointsRecord> selectPage(PointsRecord pointsRecord, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<PointsRecord> list = pointsRecordMapper.selectAll(pointsRecord);
        return PageInfo.of(list);
    }

    public Integer getTotalPoints(Integer userId) {
        Integer total = pointsRecordMapper.selectTotalPoints(userId);
        return total != null ? total : 0;
    }

    public List<PointsRecord> selectByUserId(Integer userId) {
        return pointsRecordMapper.selectByUserId(userId);
    }
}