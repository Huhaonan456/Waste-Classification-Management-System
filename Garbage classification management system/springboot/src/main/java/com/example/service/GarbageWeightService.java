package com.example.service;

import com.example.entity.GarbageWeight;
import com.example.mapper.GarbageWeightMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class GarbageWeightService {

    @Resource
    private GarbageWeightMapper garbageWeightMapper;

    public void add(GarbageWeight garbageWeight) {
        garbageWeight.setCreateTime(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        BigDecimal total = BigDecimal.ZERO;
        if (garbageWeight.getDryWeight() != null) {
            total = total.add(garbageWeight.getDryWeight());
        }
        if (garbageWeight.getWetWeight() != null) {
            total = total.add(garbageWeight.getWetWeight());
        }
        if (garbageWeight.getRecyclableWeight() != null) {
            total = total.add(garbageWeight.getRecyclableWeight());
        }
        garbageWeight.setTotalWeight(total);
        garbageWeightMapper.insert(garbageWeight);
    }

    public void updateById(GarbageWeight garbageWeight) {
        garbageWeightMapper.updateById(garbageWeight);
    }

    public void deleteById(Integer id) {
        garbageWeightMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            garbageWeightMapper.deleteById(id);
        }
    }

    public GarbageWeight selectById(Integer id) {
        return garbageWeightMapper.selectById(id);
    }

    public List<GarbageWeight> selectAll(GarbageWeight garbageWeight) {
        return garbageWeightMapper.selectAll(garbageWeight);
    }

    public PageInfo<GarbageWeight> selectPage(GarbageWeight garbageWeight, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<GarbageWeight> list = garbageWeightMapper.selectAll(garbageWeight);
        return PageInfo.of(list);
    }

    public BigDecimal getTotalDryWeight() {
        return garbageWeightMapper.sumDryWeight();
    }

    public BigDecimal getTotalWetWeight() {
        return garbageWeightMapper.sumWetWeight();
    }

    public BigDecimal getTotalRecyclableWeight() {
        return garbageWeightMapper.sumRecyclableWeight();
    }

    public BigDecimal getTotalWeight() {
        return garbageWeightMapper.sumTotalWeight();
    }

    public List<GarbageWeight> getWeightByUser() {
        return garbageWeightMapper.selectByUserTotal();
    }
}