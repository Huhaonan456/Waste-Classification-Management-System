package com.example.controller;

import com.example.common.Result;
import com.example.entity.Prize;
import com.example.service.PrizeService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/prize")
public class PrizeController {

    @Resource
    private PrizeService prizeService;

    @PostMapping("/add")
    public Result add(@RequestBody Prize prize) {
        prizeService.add(prize);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody Prize prize) {
        prizeService.updateById(prize);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        prizeService.deleteById(id);
        return Result.success();
    }

    @DeleteMapping("/delete/batch")
    public Result deleteBatch(@RequestBody List<Integer> ids) {
        prizeService.deleteBatch(ids);
        return Result.success();
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Prize prize = prizeService.selectById(id);
        return Result.success(prize);
    }

    @GetMapping("/selectAll")
    public Result selectAll(Prize prize) {
        List<Prize> list = prizeService.selectAll(prize);
        return Result.success(list);
    }

    @GetMapping("/selectPage")
    public Result selectPage(Prize prize,
                            @RequestParam(defaultValue = "1") Integer pageNum,
                            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Prize> pageInfo = prizeService.selectPage(prize, pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @GetMapping("/active")
    public Result getActivePrizes() {
        List<Prize> list = prizeService.selectActivePrizes();
        return Result.success(list);
    }
}