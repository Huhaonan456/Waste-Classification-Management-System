<template>
  <div class="main-content">
    <div class="hero-section">
      <div class="hero-content">
        <h1>垃圾分类，从我做起</h1>
        <p>积极参与垃圾分类，获得积分奖励</p>
        <div class="hero-stats">
          <div class="stat-item">
            <span class="stat-value">{{ data.totalPoints }}</span>
            <span class="stat-label">我的积分</span>
          </div>
          <div class="stat-item">
            <span class="stat-value">{{ data.classificationCount }}</span>
            <span class="stat-label">分类次数</span>
          </div>
          <div class="stat-item">
            <span class="stat-value">{{ data.accuracyRate }}%</span>
            <span class="stat-label">准确率</span>
          </div>
        </div>
      </div>
    </div>

    <div class="quick-actions">
      <div class="action-card" @click="router.push('/front/points')">
        <div class="action-icon blue">
          <el-icon><Wallet /></el-icon>
        </div>
        <div class="action-text">我的积分</div>
      </div>
      <div class="action-card" @click="router.push('/front/mall')">
        <div class="action-icon green">
          <el-icon><ShoppingCart /></el-icon>
        </div>
        <div class="action-text">积分商城</div>
      </div>
      <div class="action-card" @click="router.push('/front/ranking')">
        <div class="action-icon orange">
          <el-icon><Trophy /></el-icon>
        </div>
        <div class="action-text">积分排行</div>
      </div>
      <div class="action-card" @click="router.push('/front/supervision')">
        <div class="action-icon purple">
          <el-icon><List /></el-icon>
        </div>
        <div class="action-text">督导记录</div>
      </div>
    </div>

    <div class="section">
      <h3>系统公告</h3>
      <div v-if="data.noticeList.length === 0" class="empty-tip">暂无公告</div>
      <el-timeline v-else>
        <el-timeline-item
            v-for="(item, index) in data.noticeList.slice(0, 5)"
            :key="index"
            :timestamp="item.createTime"
        >
          <div class="notice-item">
            <span class="notice-title">{{ item.title }}</span>
            <span class="notice-content">{{ item.content }}</span>
          </div>
        </el-timeline-item>
      </el-timeline>
    </div>

    <div class="section">
      <h3>积分排行榜 TOP5</h3>
      <div v-if="data.rankingList.length === 0" class="empty-tip">暂无排行数据</div>
      <div v-else class="ranking-list">
        <div 
          v-for="item in data.rankingList.slice(0, 5)" 
          :key="item.userId" 
          class="ranking-item"
          :class="'rank-' + item.rank"
        >
          <span class="rank-num">{{ item.rank }}</span>
          <span class="rank-name">{{ item.userName }}</span>
          <span class="rank-points">{{ item.points }} 积分</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {reactive, onMounted} from "vue";
import router from "@/router/index.js";
import request from "@/utils/request.js";
import {Wallet, ShoppingCart, Trophy, List} from "@element-plus/icons-vue";

const data = reactive({
  totalPoints: 0,
  classificationCount: 0,
  accuracyRate: 0,
  noticeList: [],
  rankingList: []
})

const user = JSON.parse(localStorage.getItem('xm-user') || '{}')

const loadStats = () => {
  if (!user.id) return
  
  request.get('/points/total/' + user.id).then(res => {
    if (res.code === '200') {
      data.totalPoints = res.data || 0
    }
  })
  
  request.get('/statistics/accuracy', { params: { userId: user.id } }).then(res => {
    if (res.code === '200') {
      data.classificationCount = res.data.totalCount || 0
      data.accuracyRate = res.data.accuracy || 0
    }
  })
}

const loadNotices = () => {
  request.get('/notice/selectAll').then(res => {
    if (res.code === '200') {
      data.noticeList = res.data || []
    }
  })
}

const loadRanking = () => {
  request.get('/statistics/ranking').then(res => {
    if (res.code === '200') {
      data.rankingList = res.data || []
    }
  })
}

onMounted(() => {
  loadStats()
  loadNotices()
  loadRanking()
})
</script>

<style scoped>
.main-content {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.hero-section {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 16px;
  padding: 40px;
  margin-bottom: 20px;
  color: white;
}

.hero-content h1 {
  font-size: 36px;
  margin: 0 0 10px 0;
}

.hero-content p {
  font-size: 18px;
  opacity: 0.9;
  margin: 0 0 30px 0;
}

.hero-stats {
  display: flex;
  gap: 40px;
}

.stat-item {
  text-align: center;
}

.stat-value {
  display: block;
  font-size: 32px;
  font-weight: bold;
}

.stat-label {
  font-size: 14px;
  opacity: 0.8;
}

.quick-actions {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 15px;
  margin-bottom: 20px;
}

.action-card {
  background: white;
  border-radius: 12px;
  padding: 20px;
  text-align: center;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  cursor: pointer;
  transition: all 0.3s ease;
}

.action-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.15);
}

.action-icon {
  width: 50px;
  height: 50px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 10px;
  font-size: 24px;
  color: white;
}

.action-icon.blue {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.action-icon.green {
  background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
}

.action-icon.orange {
  background: linear-gradient(135deg, #fc4a1a 0%, #f7b733 100%);
}

.action-icon.purple {
  background: linear-gradient(135deg, #a18cd1 0%, #fbc2eb 100%);
}

.action-text {
  font-size: 14px;
  color: #303133;
}

.section {
  background: white;
  border-radius: 12px;
  padding: 20px;
  margin-bottom: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.section h3 {
  margin: 0 0 20px 0;
  font-size: 18px;
  color: #303133;
}

.empty-tip {
  text-align: center;
  color: #999;
  padding: 20px;
}

.notice-item {
  padding: 10px;
  background: #f9f9f9;
  border-radius: 8px;
}

.notice-title {
  display: block;
  font-weight: bold;
  color: #303133;
  margin-bottom: 5px;
}

.notice-content {
  color: #666;
  font-size: 14px;
}

.ranking-list {
  padding: 0 10px;
}

.ranking-item {
  display: flex;
  align-items: center;
  padding: 12px 15px;
  margin-bottom: 8px;
  background: #f9f9f9;
  border-radius: 8px;
}

.ranking-item:last-child {
  margin-bottom: 0;
}

.rank-num {
  width: 28px;
  height: 28px;
  border-radius: 50%;
  background: #e8e8e8;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  font-weight: bold;
  margin-right: 15px;
}

.rank-1 .rank-num {
  background: linear-gradient(135deg, #ffd700 0%, #ffb700 100%);
  color: white;
}

.rank-2 .rank-num {
  background: linear-gradient(135deg, #c0c0c0 0%, #a8a8a8 100%);
  color: white;
}

.rank-3 .rank-num {
  background: linear-gradient(135deg, #cd7f32 0%, #b87333 100%);
  color: white;
}

.rank-name {
  flex: 1;
  font-size: 14px;
  color: #303133;
}

.rank-points {
  font-size: 14px;
  font-weight: bold;
  color: #f56c6c;
}
</style>