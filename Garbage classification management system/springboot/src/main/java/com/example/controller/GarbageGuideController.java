package com.example.controller;

import com.example.common.Result;
import com.example.entity.GarbageGuide;
import com.example.service.GarbageGuideService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/garbageGuide")
public class GarbageGuideController {

    @Resource
    private GarbageGuideService garbageGuideService;

    @PostMapping("/add")
    public Result add(@RequestBody GarbageGuide garbageGuide) {
        garbageGuideService.add(garbageGuide);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody GarbageGuide garbageGuide) {
        garbageGuideService.updateById(garbageGuide);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        garbageGuideService.deleteById(id);
        return Result.success();
    }

    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        garbageGuideService.deleteBatch(ids);
        return Result.success();
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        GarbageGuide garbageGuide = garbageGuideService.selectById(id);
        return Result.success(garbageGuide);
    }

    @GetMapping("/selectAll")
    public Result selectAll(GarbageGuide garbageGuide) {
        List<GarbageGuide> list = garbageGuideService.selectAll(garbageGuide);
        return Result.success(list);
    }

    @GetMapping("/selectPage")
    public Result selectPage(GarbageGuide garbageGuide,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<GarbageGuide> pageInfo = garbageGuideService.selectPage(garbageGuide, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
