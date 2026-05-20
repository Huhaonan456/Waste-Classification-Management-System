package com.example.controller;

import com.example.entity.RecycleApply;
import com.example.service.RecycleApplyService;
import com.example.common.Result;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/recycleApply")
public class RecycleApplyController {

    @Resource
    private RecycleApplyService recycleApplyService;

    @PostMapping("/add")
    public Result add(@RequestBody RecycleApply recycleApply) {
        recycleApplyService.add(recycleApply);
        return Result.success();
    }

    @PutMapping("/update")
    public Result update(@RequestBody RecycleApply recycleApply) {
        recycleApplyService.update(recycleApply);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Integer id) {
        recycleApplyService.delete(id);
        return Result.success();
    }

    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        return Result.success(recycleApplyService.selectById(id));
    }

    @GetMapping("/selectAll")
    public Result selectAll(RecycleApply recycleApply) {
        return Result.success(recycleApplyService.selectAll(recycleApply));
    }

    @GetMapping("/selectByUserId/{userId}")
    public Result selectByUserId(@PathVariable Integer userId) {
        return Result.success(recycleApplyService.selectByUserId(userId));
    }

    @PostMapping("/review")
    public Result review(@RequestBody Map<String, Object> params) {
        Integer id = (Integer) params.get("id");
        String status = (String) params.get("status");
        Integer actualPoints = (Integer) params.get("actualPoints");
        String comment = (String) params.get("comment");
        
        Map<String, Object> result = recycleApplyService.review(id, status, actualPoints, comment);
        if ((Boolean) result.get("success")) {
            return Result.success(result);
        } else {
            return Result.error((String) result.get("message"));
        }
    }
}