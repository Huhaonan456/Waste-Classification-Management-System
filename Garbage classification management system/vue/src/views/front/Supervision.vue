<template>
  <div class="main-content">
    <div class="section-card">
      <h2>我的督导记录</h2>
      <div class="stats-row">
        <div class="stat-item">
          <span class="stat-value success">{{ data.successCount }}</span>
          <span class="stat-label">分类成功</span>
        </div>
        <div class="stat-item">
          <span class="stat-value fail">{{ data.failCount }}</span>
          <span class="stat-label">分类失败</span>
        </div>
        <div class="stat-item">
          <span class="stat-value total">{{ data.totalCount }}</span>
          <span class="stat-label">总次数</span>
        </div>
        <div class="stat-item">
          <span class="stat-value accuracy">{{ data.accuracy }}%</span>
          <span class="stat-label">准确率</span>
        </div>
      </div>
    </div>

    <div class="section-card">
      <h3>督导记录详情</h3>
      <div v-if="data.recordList.length === 0" class="empty-tip">暂无督导记录</div>
      <el-timeline v-else>
        <el-timeline-item
            v-for="(item, index) in data.recordList"
            :key="index"
            :timestamp="item.createTime"
            :type="item.type === '分类成功' ? 'success' : (item.type === '分类失败' ? 'danger' : 'warning')"
        >
          <div class="record-card" :class="item.type === '分类成功' ? 'success' : 'fail'">
            <div class="record-header">
              <span class="record-type">{{ item.type }}</span>
              <span class="record-points" :class="item.points > 0 ? 'positive' : 'negative'">
                {{ item.points > 0 ? '+' : '' }}{{ item.points }} 积分
              </span>
            </div>
            <div class="record-info">
              <div class="supervisor-info">
                <span class="label">督导员：</span>
                <span>{{ item.supervisorName }}</span>
              </div>
              <div v-if="item.description" class="record-desc">
                <span class="label">备注：</span>
                <span>{{ item.description }}</span>
              </div>
            </div>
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
  recordList: [],
  successCount: 0,
  failCount: 0,
  totalCount: 0,
  accuracy: 0
})

const user = JSON.parse(localStorage.getItem('xm-user') || '{}')

const loadRecords = () => {
  if (!user.id) return
  request.get('/supervision/user/' + user.id).then(res => {
    if (res.code === '200') {
      data.recordList = res.data || []
      calculateStats()
    }
  })
}

const calculateStats = () => {
  data.successCount = data.recordList.filter(r => r.type === '分类成功').length
  data.failCount = data.recordList.filter(r => r.type === '分类失败').length
  data.totalCount = data.recordList.length
  data.accuracy = data.totalCount > 0 ? 
    Math.round((data.successCount / data.totalCount) * 10000) / 100 : 0
}

onMounted(() => {
  loadRecords()
})
</script>

<style scoped>
.main-content {
  padding: 20px;
  max-width: 800px;
  margin: 0 auto;
}

.section-card {
  background: white;
  border-radius: 12px;
  padding: 20px;
  margin-bottom: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.section-card h2 {
  margin: 0 0 20px 0;
  font-size: 20px;
  color: #303133;
}

.section-card h3 {
  margin: 0 0 20px 0;
  font-size: 18px;
  color: #303133;
}

.stats-row {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.stat-item {
  text-align: center;
  padding: 15px;
  background: #f9f9f9;
  border-radius: 8px;
}

.stat-value {
  display: block;
  font-size: 28px;
  font-weight: bold;
  margin-bottom: 5px;
}

.stat-value.success {
  color: #67c23a;
}

.stat-value.fail {
  color: #f56c6c;
}

.stat-value.total {
  color: #303133;
}

.stat-value.accuracy {
  color: #409eff;
}

.stat-label {
  font-size: 14px;
  color: #999;
}

.empty-tip {
  text-align: center;
  color: #999;
  padding: 40px;
}

.record-card {
  padding: 15px;
  border-radius: 8px;
}

.record-card.success {
  background: #f0f9eb;
  border-left: 4px solid #67c23a;
}

.record-card.fail {
  background: #fef0f0;
  border-left: 4px solid #f56c6c;
}

.record-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.record-type {
  font-size: 16px;
  font-weight: bold;
  color: #303133;
}

.record-points {
  font-size: 16px;
  font-weight: bold;
}

.record-points.positive {
  color: #67c23a;
}

.record-points.negative {
  color: #f56c6c;
}

.record-info {
  font-size: 14px;
  color: #666;
}

.record-info .label {
  color: #999;
}

.supervisor-info {
  margin-bottom: 5px;
}

.record-desc {
  word-break: break-all;
}
</style>