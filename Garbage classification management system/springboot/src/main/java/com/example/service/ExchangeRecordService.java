package com.example.service;

import com.example.common.enums.ResultCodeEnum;
import com.example.entity.ExchangeRecord;
import com.example.entity.PointsRecord;
import com.example.entity.Prize;
import com.example.exception.CustomException;
import com.example.mapper.ExchangeRecordMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class ExchangeRecordService {

    @Resource
    private ExchangeRecordMapper exchangeRecordMapper;

    @Resource
    private PointsRecordService pointsRecordService;

    @Resource
    private PrizeService prizeService;

    @Transactional
    public void exchange(ExchangeRecord exchangeRecord) {
        Prize prize = prizeService.selectById(exchangeRecord.getPrizeId());
        if (prize == null || prize.getStatus() != 1) {
            throw new CustomException("400", "奖品不存在或已下架");
        }
        if (prize.getStock() <= 0) {
            throw new CustomException("400", "奖品库存不足");
        }
        Integer totalPoints = pointsRecordService.getTotalPoints(exchangeRecord.getUserId());
        if (totalPoints < prize.getPoints()) {
            throw new CustomException("400", "积分不足");
        }
        exchangeRecord.setPoints(prize.getPoints());
        exchangeRecord.setPrizeName(prize.getName());
        exchangeRecord.setStatus(0);
        exchangeRecord.setCreateTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        exchangeRecordMapper.insert(exchangeRecord);
        PointsRecord pointsRecord = new PointsRecord();
        pointsRecord.setUserId(exchangeRecord.getUserId());
        pointsRecord.setUserName(exchangeRecord.getUserName());
        pointsRecord.setPoints(-prize.getPoints());
        pointsRecord.setType("兑换");
        pointsRecord.setDescription("兑换奖品：" + prize.getName());
        pointsRecordService.add(pointsRecord);
        prizeService.updateStock(prize.getId(), 1);
    }

    public void updateById(ExchangeRecord exchangeRecord) {
        exchangeRecordMapper.updateById(exchangeRecord);
    }

    public void deleteById(Integer id) {
        exchangeRecordMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            exchangeRecordMapper.deleteById(id);
        }
    }

    public ExchangeRecord selectById(Integer id) {
        return exchangeRecordMapper.selectById(id);
    }

    public List<ExchangeRecord> selectAll(ExchangeRecord exchangeRecord) {
        return exchangeRecordMapper.selectAll(exchangeRecord);
    }

    public PageInfo<ExchangeRecord> selectPage(ExchangeRecord exchangeRecord, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<ExchangeRecord> list = exchangeRecordMapper.selectAll(exchangeRecord);
        return PageInfo.of(list);
    }

    public List<ExchangeRecord> selectByUserId(Integer userId) {
        return exchangeRecordMapper.selectByUserId(userId);
    }
}