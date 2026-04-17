package com.example.controller;

import com.example.common.Result;
import com.example.entity.ExchangeRecord;
import com.example.service.ExchangeRecordService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/exchange")
public class ExchangeController {

    @Resource
    private ExchangeRecordService exchangeRecordService;

    @PostMapping("/add")
    public Result exchange(@RequestBody ExchangeRecord exchangeRecord) {
        exchangeRecordService.exchange(exchangeRecord);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody ExchangeRecord exchangeRecord) {
        exchangeRecordService.updateById(exchangeRecord);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        exchangeRecordService.deleteById(id);
        return Result.success();
    }

    @DeleteMapping("/delete/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        exchangeRecordService.deleteBatch(ids);
        return Result.success();
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        ExchangeRecord exchangeRecord = exchangeRecordService.selectById(id);
        return Result.success(exchangeRecord);
    }

    @GetMapping("/selectAll")
    public Result selectAll(ExchangeRecord exchangeRecord) {
        List<ExchangeRecord> list = exchangeRecordService.selectAll(exchangeRecord);
        return Result.success(list);
    }

    @GetMapping("/selectPage")
    public Result selectPage(ExchangeRecord exchangeRecord,
                            @RequestParam(defaultValue = "1") Integer pageNum,
                            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<ExchangeRecord> pageInfo = exchangeRecordService.selectPage(exchangeRecord, pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @GetMapping("/user/{userId}")
    public Result getByUserId(@PathVariable Integer userId) {
        List<ExchangeRecord> list = exchangeRecordService.selectByUserId(userId);
        return Result.success(list);
    }
}