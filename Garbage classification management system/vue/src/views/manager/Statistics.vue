<template>
  <div>
    <div style="display: grid; grid-template-columns: repeat(5, 1fr); gap: 20px; margin-bottom: 20px;">
      <div class="stat-card">
        <div class="stat-icon blue">
          <el-icon><Monitor /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ data.stats.bottleCount || 0 }}</div>
          <div class="stat-label">瓶子数量</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon green">
          <el-icon><Lightning /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ data.stats.batteryCount || 0 }}</div>
          <div class="stat-label">电池数量</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon orange">
          <el-icon><Goods /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ data.stats.clothesCount || 0 }}</div>
          <div class="stat-label">衣服数量</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon purple">
          <el-icon><DataAnalysis /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ data.stats.totalCount || 0 }}</div>
          <div class="stat-label">总回收数量</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon gold">
          <el-icon><Coin /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ data.totalPoints || 0 }}</div>
          <div class="stat-label">总积分</div>
        </div>
      </div>
    </div>

    <div class="card">
      <h3>用户回收统计</h3>
      <div v-if="data.userRecycleList.length === 0" class="empty-tip">暂无数据</div>
      <el-table v-else stripe :data="data.userRecycleList">
        <el-table-column prop="userName" label="用户姓名" />
        <el-table-column prop="bottleCount" label="瓶子数量" />
        <el-table-column prop="batteryCount" label="电池数量" />
        <el-table-column prop="clothesCount" label="衣服数量" />
        <el-table-column prop="totalCount" label="总数量" />
        <el-table-column prop="totalPoints" label="总积分" />
      </el-table>
    </div>
  </div>
</template>

<script setup>
import {reactive, onMounted} from "vue";
import request from "@/utils/request.js";
import {Monitor, Lightning, Goods, DataAnalysis, Coin} from "@element-plus/icons-vue";

const data = reactive({
  stats: {
    bottleCount: 0,
    batteryCount: 0,
    clothesCount: 0,
    totalCount: 0
  },
  totalPoints: 0,
  userRecycleList: []
})

const loadStats = () => {
  request.get('/statistics/recycle/total').then(res => {
    if (res.code === '200') {
      data.stats = res.data
    }
  }).catch(err => {
    console.error('加载统计数据失败:', err)
  })
}

const loadTotalPoints = () => {
  request.get('/statistics/total/points').then(res => {
    if (res.code === '200') {
      data.totalPoints = res.data
    }
  }).catch(err => {
    console.error('加载总积分失败:', err)
  })
}

const loadUserRecycle = () => {
  request.get('/statistics/recycle/user').then(res => {
    if (res.code === '200') {
      data.userRecycleList = res.data || []
    }
  }).catch(err => {
    console.error('加载用户回收统计失败:', err)
  })
}

onMounted(() => {
  loadStats()
  loadTotalPoints()
  loadUserRecycle()
})
</script>

<style scoped>
.stat-card {
  display: flex;
  align-items: center;
  padding: 20px;
  background: white;
  border-radius: 12px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24px;
  margin-right: 20px;
}

.stat-icon.blue {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.stat-icon.green {
  background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
  color: white;
}

.stat-icon.orange {
  background: linear-gradient(135deg, #fc4a1a 0%, #f7b733 100%);
  color: white;
}

.stat-icon.purple {
  background: linear-gradient(135deg, #a18cd1 0%, #fbc2eb 100%);
  color: white;
}

.stat-icon.gold {
  background: linear-gradient(135deg, #f7b733 0%, #fc4a1a 100%);
  color: white;
}

.stat-content {
  flex: 1;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
}

.stat-label {
  font-size: 14px;
  color: #999;
  margin-top: 5px;
}

.empty-tip {
  text-align: center;
  color: #999;
  padding: 40px;
}
</style>
