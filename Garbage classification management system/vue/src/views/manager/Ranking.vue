<template>
  <div>
    <div class="card" style="margin-bottom: 5px;">
      <h3>积分排行榜</h3>
      <div v-if="data.ranking.length === 0" class="empty-tip">暂无数据</div>
      <div v-else class="ranking-list">
        <div 
          v-for="item in data.ranking" 
          :key="item.userId" 
          class="ranking-item"
          :class="{ 'top-three': item.rank <= 3 }"
        >
          <div class="rank-badge" :class="'rank-' + item.rank">
            <template v-if="item.rank === 1">🥇</template>
            <template v-else-if="item.rank === 2">🥈</template>
            <template v-else-if="item.rank === 3">🥉</template>
            <template v-else>{{ item.rank }}</template>
          </div>
          <div class="user-info">
            <div class="user-name">{{ item.userName }}</div>
          </div>
          <div class="points-info">
            <span class="points-value">{{ item.points }}</span>
            <span class="points-label">积分</span>
          </div>
        </div>
      </div>
    </div>

    <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 20px;">
      <div class="card">
        <div class="list-header green">
          <el-icon><Trophy /></el-icon>
          <span>红榜（积分最高）</span>
        </div>
        <div v-if="data.whiteList.length === 0" class="empty-tip">暂无数据</div>
        <div v-else class="mini-ranking">
          <div v-for="item in data.whiteList" :key="item.userId" class="mini-item">
            <span class="mini-rank">{{ item.rank }}</span>
            <span class="mini-name">{{ item.userName }}</span>
            <span class="mini-points">{{ item.points }}</span>
          </div>
        </div>
      </div>

      <div class="card">
        <div class="list-header red">
          <el-icon><CircleClose /></el-icon>
          <span>黑榜（积分最低）</span>
        </div>
        <div v-if="data.blackList.length === 0" class="empty-tip">暂无数据</div>
        <div v-else class="mini-ranking">
          <div v-for="item in data.blackList" :key="item.userId" class="mini-item">
            <span class="mini-rank">{{ item.rank }}</span>
            <span class="mini-name">{{ item.userName }}</span>
            <span class="mini-points">{{ item.points }}</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {reactive, onMounted} from "vue";
import request from "@/utils/request.js";
import {Trophy, CircleClose} from "@element-plus/icons-vue";

const data = reactive({
  ranking: [],
  whiteList: [],
  blackList: []
})

const loadRanking = () => {
  request.get('/statistics/ranking').then(res => {
    if (res.code === '200') {
      data.ranking = res.data
    }
  })
}

const loadBlackWhiteList = () => {
  request.get('/statistics/blackWhiteList?limit=5').then(res => {
    if (res.code === '200') {
      data.whiteList = res.data.whiteList || []
      data.blackList = res.data.blackList || []
    }
  })
}

onMounted(() => {
  loadRanking()
  loadBlackWhiteList()
})
</script>

<style scoped>
.empty-tip {
  text-align: center;
  color: #999;
  padding: 40px;
}

.ranking-list {
  padding: 10px;
}

.ranking-item {
  display: flex;
  align-items: center;
  padding: 15px;
  margin-bottom: 10px;
  background: #f9f9f9;
  border-radius: 8px;
  transition: all 0.3s ease;
}

.ranking-item:hover {
  background: #f0f0f0;
  transform: translateX(5px);
}

.ranking-item.top-three {
  background: linear-gradient(135deg, #fff7f0 0%, #fff 100%);
  border-left: 4px solid #f7b733;
}

.rank-badge {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 16px;
  font-weight: bold;
  background: #e8e8e8;
  margin-right: 15px;
}

.rank-1, .rank-2, .rank-3 {
  background: transparent;
  font-size: 24px;
}

.user-info {
  flex: 1;
}

.user-name {
  font-size: 16px;
  font-weight: bold;
  color: #303133;
}

.points-info {
  display: flex;
  align-items: baseline;
}

.points-value {
  font-size: 20px;
  font-weight: bold;
  color: #f56c6c;
}

.points-label {
  font-size: 14px;
  color: #999;
  margin-left: 5px;
}

.list-header {
  display: flex;
  align-items: center;
  padding: 15px;
  color: white;
  font-weight: bold;
  border-radius: 8px 8px 0 0;
  margin: -15px -15px 15px -15px;
}

.list-header.green {
  background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
}

.list-header.red {
  background: linear-gradient(135deg, #fc4a1a 0%, #f7b733 100%);
}

.list-header span {
  margin-left: 10px;
}

.mini-ranking {
  padding: 0 10px;
}

.mini-item {
  display: flex;
  align-items: center;
  padding: 10px 0;
  border-bottom: 1px solid #f0f0f0;
}

.mini-item:last-child {
  border-bottom: none;
}

.mini-rank {
  width: 28px;
  height: 28px;
  border-radius: 50%;
  background: #e8e8e8;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  font-weight: bold;
  margin-right: 12px;
}

.mini-name {
  flex: 1;
  font-size: 14px;
  color: #303133;
}

.mini-points {
  font-size: 16px;
  font-weight: bold;
  color: #67c23a;
}
</style>