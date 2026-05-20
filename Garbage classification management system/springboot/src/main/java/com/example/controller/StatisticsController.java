package com.example.controller;

import com.example.common.Result;
import com.example.entity.GarbageWeight;
import com.example.service.GarbageWeightService;
import com.example.service.StatisticsService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/statistics")
public class StatisticsController {

    @Resource
    private GarbageWeightService garbageWeightService;

    @Resource
    private StatisticsService statisticsService;

    @PostMapping("/weight/add")
    public Result addWeight(@RequestBody GarbageWeight garbageWeight) {
        garbageWeightService.add(garbageWeight);
        return Result.success();
    }

    @PutMapping("/weight/update")
    public Result updateWeight(@RequestBody GarbageWeight garbageWeight) {
        garbageWeightService.updateById(garbageWeight);
        return Result.success();
    }

    @DeleteMapping("/weight/delete/{id}")
    public Result deleteWeight(@PathVariable Integer id) {
        garbageWeightService.deleteById(id);
        return Result.success();
    }

    @DeleteMapping("/weight/delete/batch")
    public Result deleteWeightBatch(@RequestBody List<Integer> ids) {
        garbageWeightService.deleteBatch(ids);
        return Result.success();
    }

    @GetMapping("/weight/selectPage")
    public Result selectWeightPage(GarbageWeight garbageWeight,
                                  @RequestParam(defaultValue = "1") Integer pageNum,
                                  @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<GarbageWeight> pageInfo = garbageWeightService.selectPage(garbageWeight, pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @GetMapping("/accuracy")
    public Result getClassificationAccuracy(@RequestParam(required = false) Integer userId) {
        if (userId != null) {
            return Result.success(statisticsService.getUserClassificationAccuracy(userId));
        }
        return Result.success(statisticsService.getAllUserClassificationAccuracy());
    }

    @GetMapping("/ranking")
    public Result getPointsRanking() {
        return Result.success(statisticsService.getPointsRanking());
    }

    @GetMapping("/blackWhiteList")
    public Result getBlackWhiteList(@RequestParam(defaultValue = "5") Integer limit) {
        return Result.success(statisticsService.getBlackWhiteList(limit));
    }

    @GetMapping("/overall")
    public Result getOverallStatistics() {
        return Result.success(statisticsService.getOverallStatistics());
    }

    @GetMapping("/weight/total")
    public Result getWeightTotal() {
        return Result.success(Map.of(
                "totalDryWeight", garbageWeightService.getTotalDryWeight(),
                "totalWetWeight", garbageWeightService.getTotalWetWeight(),
                "totalRecyclableWeight", garbageWeightService.getTotalRecyclableWeight(),
                "totalWeight", garbageWeightService.getTotalWeight()
        ));
    }

    @GetMapping("/recycle/total")
    public Result getRecycleTotal() {
        return Result.success(statisticsService.getRecycleTotal());
    }

    @GetMapping("/recycle/user")
    public Result getUserRecycleStatistics() {
        return Result.success(statisticsService.getUserRecycleStatistics());
    }

    @GetMapping("/total/points")
    public Result getTotalPoints() {
        return Result.success(statisticsService.getTotalPoints());
    }
}