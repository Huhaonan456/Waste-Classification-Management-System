package com.example.service;

import com.example.entity.PointsRecord;
import com.example.entity.SupervisionRecord;
import com.example.mapper.SupervisionRecordMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class SupervisionRecordService {

    @Resource
    private SupervisionRecordMapper supervisionRecordMapper;

    @Resource
    private PointsRecordService pointsRecordService;

    @Transactional
    public void add(SupervisionRecord supervisionRecord) {
        supervisionRecord.setCreateTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        supervisionRecordMapper.insert(supervisionRecord);
        
        PointsRecord pointsRecord = new PointsRecord();
        pointsRecord.setUserId(supervisionRecord.getUserId());
        pointsRecord.setUserName(supervisionRecord.getUserName());
        pointsRecord.setPoints(supervisionRecord.getPoints());
        pointsRecord.setType(supervisionRecord.getType());
        pointsRecord.setDescription(supervisionRecord.getDescription());
        pointsRecordService.add(pointsRecord);
    }

    public void updateById(SupervisionRecord supervisionRecord) {
        supervisionRecordMapper.updateById(supervisionRecord);
    }

    public void deleteById(Integer id) {
        supervisionRecordMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            supervisionRecordMapper.deleteById(id);
        }
    }

    public SupervisionRecord selectById(Integer id) {
        return supervisionRecordMapper.selectById(id);
    }

    public List<SupervisionRecord> selectAll(SupervisionRecord supervisionRecord) {
        return supervisionRecordMapper.selectAll(supervisionRecord);
    }

    public PageInfo<SupervisionRecord> selectPage(SupervisionRecord supervisionRecord, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<SupervisionRecord> list = supervisionRecordMapper.selectAll(supervisionRecord);
        return PageInfo.of(list);
    }

    public List<SupervisionRecord> selectByUserId(Integer userId) {
        return supervisionRecordMapper.selectByUserId(userId);
    }

    public List<SupervisionRecord> selectBySupervisorId(Integer supervisorId) {
        return supervisionRecordMapper.selectBySupervisorId(supervisorId);
    }
}