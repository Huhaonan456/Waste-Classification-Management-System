package com.example.service;

import com.example.entity.Prize;
import com.example.mapper.PrizeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PrizeService {

    @Resource
    private PrizeMapper prizeMapper;

    public void add(Prize prize) {
        if (prize.getStatus() == null) {
            prize.setStatus(1);
        }
        prize.setCreateTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        prizeMapper.insert(prize);
    }

    public void updateById(Prize prize) {
        prizeMapper.updateById(prize);
    }

    public void deleteById(Integer id) {
        prizeMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            prizeMapper.deleteById(id);
        }
    }

    public Prize selectById(Integer id) {
        return prizeMapper.selectById(id);
    }

    public List<Prize> selectAll(Prize prize) {
        return prizeMapper.selectAll(prize);
    }

    public PageInfo<Prize> selectPage(Prize prize, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Prize> list = prizeMapper.selectAll(prize);
        return PageInfo.of(list);
    }

    public List<Prize> selectActivePrizes() {
        return prizeMapper.selectActivePrizes();
    }

    public void updateStock(Integer prizeId, Integer quantity) {
        Prize prize = prizeMapper.selectById(prizeId);
        if (prize != null) {
            prize.setStock(prize.getStock() - quantity);
            prizeMapper.updateById(prize);
        }
    }
}