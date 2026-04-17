<template>
  <div class="main-content">
    <div class="points-card">
      <div class="points-header">
        <h2>我的积分</h2>
        <div class="points-balance">
          <span class="points-number">{{ data.totalPoints }}</span>
          <span class="points-unit">积分</span>
        </div>
      </div>
    </div>

    <div class="points-card">
      <h3>积分记录</h3>
      <div v-if="data.recordList.length === 0" class="empty-tip">暂无积分记录</div>
      <el-timeline v-else>
        <el-timeline-item
            v-for="(item, index) in data.recordList"
            :key="index"
            :timestamp="item.createTime"
        >
          <div class="record-item">
            <span class="record-type">{{ item.type }}</span>
            <span class="record-desc">{{ item.description }}</span>
            <span :class="['record-points', item.points > 0 ? 'positive' : 'negative']">
              {{ item.points > 0 ? '+' : '' }}{{ item.points }}
            </span>
          </div>
        </el-timeline-item>
      </el-timeline>
    </div>
  </div>
</template>

<script setup>
import {reactive, onMounted} from "vue";
import request from "@/utils/request.js";

const data = reactive({
  totalPoints: 0,
  recordList: []
})

const user = JSON.parse(localStorage.getItem('xm-user') || '{}')

const loadPoints = () => {
  if (!user.id) return
  request.get('/points/total/' + user.id).then(res => {
    if (res.code === '200') {
      data.totalPoints = res.data || 0
    }
  })
}

const loadRecords = () => {
  if (!user.id) return
  request.get('/points/user/' + user.id).then(res => {
    if (res.code === '200') {
      data.recordList = res.data || []
    }
  })
}

onMounted(() => {
  loadPoints()
  loadRecords()
})
</script>

<style scoped>
.main-content {
  padding: 20px;
}

.points-card {
  background: white;
  border-radius: 12px;
  padding: 20px;
  margin-bottom: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.points-header {
  text-align: center;
}

.points-header h2 {
  margin-bottom: 20px;
  color: #303133;
}

.points-balance {
  display: flex;
  align-items: baseline;
  justify-content: center;
}

.points-number {
  font-size: 48px;
  font-weight: bold;
  color: #409eff;
}

.points-unit {
  margin-left: 8px;
  font-size: 18px;
  color: #999;
}

.points-card h3 {
  margin-bottom: 20px;
  color: #303133;
}

.empty-tip {
  text-align: center;
  color: #999;
  padding: 40px;
}

.record-item {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 10px;
  background: #f9f9f9;
  border-radius: 8px;
}

.record-type {
  font-weight: bold;
  color: #303133;
}

.record-desc {
  flex: 1;
  margin-left: 20px;
  color: #666;
}

.record-points {
  font-weight: bold;
}

.record-points.positive {
  color: #67c23a;
}

.record-points.negative {
  color: #f56c6c;
}
</style>