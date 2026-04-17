package com.example.controller;

import com.example.common.Result;
import com.example.entity.SupervisionRecord;
import com.example.service.SupervisionRecordService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/supervision")
public class SupervisionController {

    @Resource
    private SupervisionRecordService supervisionRecordService;

    @PostMapping("/add")
    public Result add(@RequestBody SupervisionRecord supervisionRecord) {
        supervisionRecordService.add(supervisionRecord);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody SupervisionRecord supervisionRecord) {
        supervisionRecordService.updateById(supervisionRecord);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        supervisionRecordService.deleteById(id);
        return Result.success();
    }

    @DeleteMapping("/delete/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        supervisionRecordService.deleteBatch(ids);
        return Result.success();
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        SupervisionRecord supervisionRecord = supervisionRecordService.selectById(id);
        return Result.success(supervisionRecord);
    }

    @GetMapping("/selectAll")
    public Result selectAll(SupervisionRecord supervisionRecord) {
        List<SupervisionRecord> list = supervisionRecordService.selectAll(supervisionRecord);
        return Result.success(list);
    }

    @GetMapping("/selectPage")
    public Result selectPage(SupervisionRecord supervisionRecord,
                            @RequestParam(defaultValue = "1") Integer pageNum,
                            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<SupervisionRecord> pageInfo = supervisionRecordService.selectPage(supervisionRecord, pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @GetMapping("/user/{userId}")
    public Result getByUserId(@PathVariable Integer userId) {
        List<SupervisionRecord> list = supervisionRecordService.selectByUserId(userId);
        return Result.success(list);
    }

    @GetMapping("/supervisor/{supervisorId}")
    public Result getBySupervisorId(@PathVariable Integer supervisorId) {
        List<SupervisionRecord> list = supervisionRecordService.selectBySupervisorId(supervisorId);
        return Result.success(list);
    }
}