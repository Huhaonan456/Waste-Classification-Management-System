package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.GarbageStation;
import com.example.mapper.GarbageStationMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GarbageStationService {

    @Resource
    private GarbageStationMapper garbageStationMapper;

    public void add(GarbageStation station) {
        station.setCreateTime(DateUtil.now());
        garbageStationMapper.insert(station);
    }

    public void updateById(GarbageStation station) {
        garbageStationMapper.updateById(station);
    }

    public void deleteById(Integer id) {
        garbageStationMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            garbageStationMapper.deleteById(id);
        }
    }

    public GarbageStation selectById(Integer id) {
        return garbageStationMapper.selectById(id);
    }

    public List<GarbageStation> selectAll(GarbageStation station) {
        return garbageStationMapper.selectAll(station);
    }

    public PageInfo<GarbageStation> selectPage(GarbageStation station, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<GarbageStation> list = garbageStationMapper.selectAll(station);
        return PageInfo.of(list);
    }

}
