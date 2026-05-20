package com.example.service;

import cn.hutool.core.date.DateUtil;
import com.example.entity.GarbageKnowledge;
import com.example.mapper.GarbageKnowledgeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GarbageKnowledgeService {

    @Resource
    private GarbageKnowledgeMapper garbageKnowledgeMapper;

    public void add(GarbageKnowledge garbageKnowledge) {
        garbageKnowledge.setCreateTime(DateUtil.now());
        garbageKnowledgeMapper.insert(garbageKnowledge);
    }

    public void updateById(GarbageKnowledge garbageKnowledge) {
        garbageKnowledgeMapper.updateById(garbageKnowledge);
    }

    public void deleteById(Integer id) {
        garbageKnowledgeMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            garbageKnowledgeMapper.deleteById(id);
        }
    }

    public GarbageKnowledge selectById(Integer id) {
        return garbageKnowledgeMapper.selectById(id);
    }

    public List<GarbageKnowledge> selectAll(GarbageKnowledge garbageKnowledge) {
        return garbageKnowledgeMapper.selectAll(garbageKnowledge);
    }

    public PageInfo<GarbageKnowledge> selectPage(GarbageKnowledge garbageKnowledge, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<GarbageKnowledge> list = garbageKnowledgeMapper.selectAll(garbageKnowledge);
        return PageInfo.of(list);
    }

}
