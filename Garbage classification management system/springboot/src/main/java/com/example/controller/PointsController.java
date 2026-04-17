package com.example.controller;

import com.example.common.Result;
import com.example.entity.PointsRecord;
import com.example.service.PointsRecordService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/points")
public class PointsController {

    @Resource
    private PointsRecordService pointsRecordService;

    @PostMapping("/add")
    public Result add(@RequestBody PointsRecord pointsRecord) {
        pointsRecordService.add(pointsRecord);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody PointsRecord pointsRecord) {
        pointsRecordService.updateById(pointsRecord);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        pointsRecordService.deleteById(id);
        return Result.success();
    }

    @DeleteMapping("/delete/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        pointsRecordService.deleteBatch(ids);
        return Result.success();
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        PointsRecord pointsRecord = pointsRecordService.selectById(id);
        return Result.success(pointsRecord);
    }

    @GetMapping("/selectAll")
    public Result selectAll(PointsRecord pointsRecord) {
        List<PointsRecord> list = pointsRecordService.selectAll(pointsRecord);
        return Result.success(list);
    }

    @GetMapping("/selectPage")
    public Result selectPage(PointsRecord pointsRecord,
                            @RequestParam(defaultValue = "1") Integer pageNum,
                            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<PointsRecord> pageInfo = pointsRecordService.selectPage(pointsRecord, pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @GetMapping("/total/{userId}")
    public Result getTotalPoints(@PathVariable Integer userId) {
        Integer total = pointsRecordService.getTotalPoints(userId);
        return Result.success(total);
    }

    @GetMapping("/user/{userId}")
    public Result getByUserId(@PathVariable Integer userId) {
        List<PointsRecord> list = pointsRecordService.selectByUserId(userId);
        return Result.success(list);
    }
}