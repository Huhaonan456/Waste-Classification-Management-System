package com.example.controller;

import com.example.common.Result;
import com.example.entity.GarbageKnowledge;
import com.example.service.GarbageKnowledgeService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/garbageKnowledge")
public class GarbageKnowledgeController {

    @Resource
    private GarbageKnowledgeService garbageKnowledgeService;

    @PostMapping("/add")
    public Result add(@RequestBody GarbageKnowledge garbageKnowledge) {
        garbageKnowledgeService.add(garbageKnowledge);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody GarbageKnowledge garbageKnowledge) {
        garbageKnowledgeService.updateById(garbageKnowledge);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        garbageKnowledgeService.deleteById(id);
        return Result.success();
    }

    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        garbageKnowledgeService.deleteBatch(ids);
        return Result.success();
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        GarbageKnowledge garbageKnowledge = garbageKnowledgeService.selectById(id);
        return Result.success(garbageKnowledge);
    }

    @GetMapping("/selectAll")
    public Result selectAll(GarbageKnowledge garbageKnowledge) {
        List<GarbageKnowledge> list = garbageKnowledgeService.selectAll(garbageKnowledge);
        return Result.success(list);
    }

    @GetMapping("/selectPage")
    public Result selectPage(GarbageKnowledge garbageKnowledge,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<GarbageKnowledge> pageInfo = garbageKnowledgeService.selectPage(garbageKnowledge, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
