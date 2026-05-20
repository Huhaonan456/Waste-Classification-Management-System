package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.GarbageGuide;
import com.example.mapper.GarbageGuideMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GarbageGuideService {

    @Resource
    private GarbageGuideMapper garbageGuideMapper;

    public void add(GarbageGuide garbageGuide) {
        garbageGuide.setCreateTime(DateUtil.now());
        garbageGuideMapper.insert(garbageGuide);
    }

    public void updateById(GarbageGuide garbageGuide) {
        garbageGuideMapper.updateById(garbageGuide);
    }

    public void deleteById(Integer id) {
        garbageGuideMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            garbageGuideMapper.deleteById(id);
        }
    }

    public GarbageGuide selectById(Integer id) {
        return garbageGuideMapper.selectById(id);
    }

    public List<GarbageGuide> selectAll(GarbageGuide garbageGuide) {
        return garbageGuideMapper.selectAll(garbageGuide);
    }

    public PageInfo<GarbageGuide> selectPage(GarbageGuide garbageGuide, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<GarbageGuide> list = garbageGuideMapper.selectAll(garbageGuide);
        return PageInfo.of(list);
    }

}
