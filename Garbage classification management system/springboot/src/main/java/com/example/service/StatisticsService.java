package com.example.service;

import com.example.entity.GarbageWeight;
import com.example.entity.PointsRecord;
import com.example.entity.SupervisionRecord;
import com.example.mapper.PointsRecordMapper;
import com.example.mapper.SupervisionRecordMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StatisticsService {

    @Resource
    private PointsRecordMapper pointsRecordMapper;

    @Resource
    private SupervisionRecordMapper supervisionRecordMapper;

    @Resource
    private GarbageWeightService garbageWeightService;

    public Map<String, Object> getUserClassificationAccuracy(Integer userId) {
        Map<String, Object> result = new HashMap<>();
        List<SupervisionRecord> records = supervisionRecordMapper.selectByUserId(userId);
        
        int successCount = 0;
        int failCount = 0;
        int totalCount = records.size();
        
        for (SupervisionRecord record : records) {
            if ("分类成功".equals(record.getType())) {
                successCount++;
            } else if ("分类失败".equals(record.getType())) {
                failCount++;
            }
        }
        
        double accuracy = totalCount > 0 ? (double) successCount / totalCount * 100 : 0;
        result.put("userId", userId);
        result.put("successCount", successCount);
        result.put("failCount", failCount);
        result.put("totalCount", totalCount);
        result.put("accuracy", Math.round(accuracy * 100.0) / 100.0);
        
        return result;
    }

    public List<Map<String, Object>> getAllUserClassificationAccuracy() {
        List<Map<String, Object>> result = new ArrayList<>();
        List<SupervisionRecord> allRecords = supervisionRecordMapper.selectAll(new SupervisionRecord());
        
        Map<Integer, int[]> userStats = new HashMap<>();
        
        for (SupervisionRecord record : allRecords) {
            int userId = record.getUserId();
            if (!userStats.containsKey(userId)) {
                userStats.put(userId, new int[]{0, 0});
            }
            int[] stats = userStats.get(userId);
            if ("分类成功".equals(record.getType())) {
                stats[0]++;
            } else if ("分类失败".equals(record.getType())) {
                stats[1]++;
            }
        }
        
        for (Map.Entry<Integer, int[]> entry : userStats.entrySet()) {
            Map<String, Object> userAccuracy = new HashMap<>();
            int success = entry.getValue()[0];
            int fail = entry.getValue()[1];
            int total = success + fail;
            double accuracy = total > 0 ? (double) success / total * 100 : 0;
            
            userAccuracy.put("userId", entry.getKey());
            userAccuracy.put("successCount", success);
            userAccuracy.put("failCount", fail);
            userAccuracy.put("totalCount", total);
            userAccuracy.put("accuracy", Math.round(accuracy * 100.0) / 100.0);
            
            List<SupervisionRecord> userRecords = supervisionRecordMapper.selectByUserId(entry.getKey());
            if (!userRecords.isEmpty()) {
                userAccuracy.put("userName", userRecords.get(0).getUserName());
            }
            
            result.add(userAccuracy);
        }
        
        result.sort((a, b) -> Double.compare((Double) b.get("accuracy"), (Double) a.get("accuracy")));
        
        return result;
    }

    public List<Map<String, Object>> getPointsRanking() {
        List<Map<String, Object>> result = new ArrayList<>();
        List<PointsRecord> allRecords = pointsRecordMapper.selectAll(new PointsRecord());
        
        Map<Integer, Integer> userPoints = new HashMap<>();
        Map<Integer, String> userNames = new HashMap<>();
        
        for (PointsRecord record : allRecords) {
            int userId = record.getUserId();
            userPoints.put(userId, userPoints.getOrDefault(userId, 0) + (record.getPoints() != null ? record.getPoints() : 0));
            userNames.put(userId, record.getUserName());
        }
        
        List<Map.Entry<Integer, Integer>> sorted = new ArrayList<>(userPoints.entrySet());
        sorted.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        
        int rank = 1;
        for (Map.Entry<Integer, Integer> entry : sorted) {
            Map<String, Object> userRank = new HashMap<>();
            userRank.put("rank", rank++);
            userRank.put("userId", entry.getKey());
            userRank.put("userName", userNames.get(entry.getKey()));
            userRank.put("points", entry.getValue());
            result.add(userRank);
        }
        
        return result;
    }

    public Map<String, Object> getBlackWhiteList(int limit) {
        Map<String, Object> result = new HashMap<>();
        List<Map<String, Object>> ranking = getPointsRanking();
        
        List<Map<String, Object>> whiteList = new ArrayList<>();
        List<Map<String, Object>> blackList = new ArrayList<>();
        
        for (int i = 0; i < ranking.size(); i++) {
            Map<String, Object> user = ranking.get(i);
            if (i < limit && (Integer) user.get("points") > 0) {
                whiteList.add(user);
            } else if (i >= ranking.size() - limit) {
                blackList.add(user);
            }
        }
        
        Collections.reverse(blackList);
        
        result.put("whiteList", whiteList);
        result.put("blackList", blackList);
        
        return result;
    }

    public Map<String, Object> getOverallStatistics() {
        Map<String, Object> result = new HashMap<>();
        
        result.put("totalDryWeight", garbageWeightService.getTotalDryWeight());
        result.put("totalWetWeight", garbageWeightService.getTotalWetWeight());
        result.put("totalRecyclableWeight", garbageWeightService.getTotalRecyclableWeight());
        result.put("totalWeight", garbageWeightService.getTotalWeight());
        
        List<GarbageWeight> userWeights = garbageWeightService.getWeightByUser();
        result.put("userWeightList", userWeights);
        
        List<Map<String, Object>> accuracyList = getAllUserClassificationAccuracy();
        result.put("accuracyList", accuracyList);
        
        List<Map<String, Object>> pointsRanking = getPointsRanking();
        result.put("pointsRanking", pointsRanking);
        
        return result;
    }

    public Map<String, Object> getRecycleTotal() {
        Map<String, Object> result = new HashMap<>();
        List<PointsRecord> allRecords = pointsRecordMapper.selectAll(new PointsRecord());
        
        int bottleCount = 0;
        int batteryCount = 0;
        int clothesCount = 0;
        
        for (PointsRecord record : allRecords) {
            String description = record.getDescription();
            if (description != null) {
                if (description.contains("瓶子") || description.contains("瓶")) {
                    bottleCount++;
                } else if (description.contains("电池") || description.contains("蓄电池") || description.contains("锂电池")) {
                    batteryCount++;
                } else if (description.contains("衣服") || description.contains("衣物") || description.contains("服装")) {
                    clothesCount++;
                }
            }
        }
        
        result.put("bottleCount", bottleCount);
        result.put("batteryCount", batteryCount);
        result.put("clothesCount", clothesCount);
        result.put("totalCount", bottleCount + batteryCount + clothesCount);
        
        return result;
    }

    public List<Map<String, Object>> getUserRecycleStatistics() {
        List<Map<String, Object>> result = new ArrayList<>();
        List<PointsRecord> allRecords = pointsRecordMapper.selectAll(new PointsRecord());

        Map<Integer, int[]> userRecycle = new HashMap<>();
        Map<Integer, String> userNames = new HashMap<>();
        Map<Integer, Integer> userPoints = new HashMap<>();

        for (PointsRecord record : allRecords) {
            int userId = record.getUserId();
            if (!userRecycle.containsKey(userId)) {
                userRecycle.put(userId, new int[]{0, 0, 0});
            }
            userNames.put(userId, record.getUserName());

            userPoints.put(userId, userPoints.getOrDefault(userId, 0) + (record.getPoints() != null ? record.getPoints() : 0));

            String description = record.getDescription();
            int[] stats = userRecycle.get(userId);
            if (description != null) {
                if (description.contains("瓶子") || description.contains("瓶")) {
                    stats[0]++;
                } else if (description.contains("电池") || description.contains("蓄电池") || description.contains("锂电池")) {
                    stats[1]++;
                } else if (description.contains("衣服") || description.contains("衣物") || description.contains("服装")) {
                    stats[2]++;
                }
            }
        }

        for (Map.Entry<Integer, int[]> entry : userRecycle.entrySet()) {
            Map<String, Object> userStats = new HashMap<>();
            int[] stats = entry.getValue();
            userStats.put("userId", entry.getKey());
            userStats.put("userName", userNames.get(entry.getKey()));
            userStats.put("bottleCount", stats[0]);
            userStats.put("batteryCount", stats[1]);
            userStats.put("clothesCount", stats[2]);
            userStats.put("totalCount", stats[0] + stats[1] + stats[2]);
            userStats.put("totalPoints", userPoints.get(entry.getKey()));
            result.add(userStats);
        }

        result.sort((a, b) -> Integer.compare((Integer) b.get("totalCount"), (Integer) a.get("totalCount")));

        return result;
    }

    public Integer getTotalPoints() {
        List<PointsRecord> allRecords = pointsRecordMapper.selectAll(new PointsRecord());
        int totalPoints = 0;
        for (PointsRecord record : allRecords) {
            if (record.getPoints() != null) {
                totalPoints += record.getPoints();
            }
        }
        return totalPoints;
    }
}