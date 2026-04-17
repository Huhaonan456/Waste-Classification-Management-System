<template>
  <div>
    <div style="display: grid; grid-template-columns: repeat(4, 1fr); gap: 20px; margin-bottom: 20px;">
      <div class="stat-card">
        <div class="stat-icon blue">
          <el-icon><Wallet /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ data.stats.totalDryWeight || 0 }} kg</div>
          <div class="stat-label">干垃圾总量</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon green">
          <el-icon><ShoppingCart /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ data.stats.totalWetWeight || 0 }} kg</div>
          <div class="stat-label">湿垃圾总量</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon orange">
          <el-icon><Trophy /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ data.stats.totalRecyclableWeight || 0 }} kg</div>
          <div class="stat-label">可回收物总量</div>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon purple">
          <el-icon><List /></el-icon>
        </div>
        <div class="stat-content">
          <div class="stat-value">{{ data.stats.totalWeight || 0 }} kg</div>
          <div class="stat-label">垃圾总重量</div>
        </div>
      </div>
    </div>

    <div class="card" style="margin-bottom: 5px;">
      <h3>分类准确率统计</h3>
      <div v-if="data.accuracyList.length === 0" class="empty-tip">暂无数据</div>
      <el-table v-else stripe :data="data.accuracyList">
        <el-table-column prop="userName" label="用户姓名" />
        <el-table-column prop="successCount" label="成功次数" />
        <el-table-column prop="failCount" label="失败次数" />
        <el-table-column prop="totalCount" label="总次数" />
        <el-table-column prop="accuracy" label="准确率">
          <template v-slot="scope">
            <div class="accuracy-bar">
              <div class="accuracy-fill" :style="{ width: scope.row.accuracy + '%' }"></div>
              <span class="accuracy-text">{{ scope.row.accuracy }}%</span>
            </div>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <div class="card">
      <h3>用户垃圾重量统计</h3>
      <div v-if="data.userWeightList.length === 0" class="empty-tip">暂无数据</div>
      <el-table v-else stripe :data="data.userWeightList">
        <el-table-column prop="userName" label="用户姓名" />
        <el-table-column prop="totalWeight" label="累计垃圾重量(kg)" />
      </el-table>
    </div>
  </div>
</template>

<script setup>
import {reactive, onMounted} from "vue";
import request from "@/utils/request.js";
import {Wallet, ShoppingCart, Trophy, List} from "@element-plus/icons-vue";

const data = reactive({
  stats: {
    totalDryWeight: 0,
    totalWetWeight: 0,
    totalRecyclableWeight: 0,
    totalWeight: 0
  },
  accuracyList: [],
  userWeightList: []
})

const loadStats = () => {
  request.get('/statistics/weight/total').then(res => {
    if (res.code === '200') {
      data.stats = res.data
    }
  })
}

const loadAccuracy = () => {
  request.get('/statistics/accuracy').then(res => {
    if (res.code === '200') {
      data.accuracyList = res.data
    }
  })
}

const loadUserWeight = () => {
  request.get('/statistics/overall').then(res => {
    if (res.code === '200') {
      data.userWeightList = res.data.userWeightList || []
    }
  })
}

onMounted(() => {
  loadStats()
  loadAccuracy()
  loadUserWeight()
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

.accuracy-bar {
  position: relative;
  height: 20px;
  background: #f0f0f0;
  border-radius: 10px;
  overflow: hidden;
}

.accuracy-fill {
  height: 100%;
  background: linear-gradient(90deg, #67c23a, #409eff);
  border-radius: 10px;
  transition: width 0.3s ease;
}

.accuracy-text {
  position: absolute;
  top: 0;
  left: 50%;
  transform: translateX(-50%);
  font-size: 12px;
  font-weight: bold;
  color: #303133;
}
</style>