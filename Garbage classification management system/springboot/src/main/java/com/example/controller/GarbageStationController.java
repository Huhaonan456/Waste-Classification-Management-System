package com.example.controller;

import com.example.common.Result;
import com.example.entity.GarbageStation;
import com.example.service.GarbageStationService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/garbageStation")
public class GarbageStationController {

    @Resource
    private GarbageStationService garbageStationService;

    @PostMapping("/add")
    public Result add(@RequestBody GarbageStation station) {
        garbageStationService.add(station);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody GarbageStation station) {
        garbageStationService.updateById(station);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        garbageStationService.deleteById(id);
        return Result.success();
    }

    @DeleteMapping("/delete/batch")
    public Result delete(@RequestBody List<Integer> ids) {
        garbageStationService.deleteBatch(ids);
        return Result.success();
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        GarbageStation station = garbageStationService.selectById(id);
        return Result.success(station);
    }

    @GetMapping("/selectAll")
    public Result selectAll(GarbageStation station) {
        List<GarbageStation> list = garbageStationService.selectAll(station);
        return Result.success(list);
    }

    @GetMapping("/selectPage")
    public Result selectPage(GarbageStation station,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<GarbageStation> pageInfo = garbageStationService.selectPage(station, pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
