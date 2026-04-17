<template>
  <div class="main-content">
    <div class="ranking-header">
      <h2>积分排行榜</h2>
      <div class="my-rank" v-if="data.myRank">
        <span>我的排名：第 {{ data.myRank.rank }} 名</span>
        <span class="my-points">积分：{{ data.myRank.points }}</span>
      </div>
    </div>

    <div class="podium">
      <div class="podium-item second" v-if="data.rankingList.length >= 2">
        <div class="podium-avatar">🥈</div>
        <div class="podium-name">{{ data.rankingList[1].userName }}</div>
        <div class="podium-points">{{ data.rankingList[1].points }} 积分</div>
        <div class="podium-stand">2</div>
      </div>
      <div class="podium-item first" v-if="data.rankingList.length >= 1">
        <div class="podium-avatar">🥇</div>
        <div class="podium-name">{{ data.rankingList[0].userName }}</div>
        <div class="podium-points">{{ data.rankingList[0].points }} 积分</div>
        <div class="podium-stand">1</div>
      </div>
      <div class="podium-item third" v-if="data.rankingList.length >= 3">
        <div class="podium-avatar">🥉</div>
        <div class="podium-name">{{ data.rankingList[2].userName }}</div>
        <div class="podium-points">{{ data.rankingList[2].points }} 积分</div>
        <div class="podium-stand">3</div>
      </div>
    </div>

    <div class="ranking-card">
      <h3>完整排行榜</h3>
      <div v-if="data.rankingList.length === 0" class="empty-tip">暂无排行数据</div>
      <div v-else class="ranking-list">
        <div 
          v-for="item in data.rankingList" 
          :key="item.userId" 
          class="ranking-item"
          :class="{ 'is-me': item.userId === user.id }"
        >
          <span class="rank-num" :class="'rank-' + item.rank">
            <template v-if="item.rank === 1">🥇</template>
            <template v-else-if="item.rank === 2">🥈</template>
            <template v-else-if="item.rank === 3">🥉</template>
            <template v-else>{{ item.rank }}</template>
          </span>
          <div class="user-info">
            <span class="user-name">{{ item.userName }}</span>
            <span v-if="item.userId === user.id" class="is-me-tag">我</span>
          </div>
          <span class="user-points">{{ item.points }} 积分</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import {reactive, onMounted, computed} from "vue";
import request from "@/utils/request.js";

const data = reactive({
  rankingList: [],
  myRank: null
})

const user = JSON.parse(localStorage.getItem('xm-user') || '{}')

const loadRanking = () => {
  request.get('/statistics/ranking').then(res => {
    if (res.code === '200') {
      data.rankingList = res.data || []
      if (user.id) {
        data.myRank = data.rankingList.find(item => item.userId === user.id)
      }
    }
  })
}

onMounted(() => {
  loadRanking()
})
</script>

<style scoped>
.main-content {
  padding: 20px;
  max-width: 800px;
  margin: 0 auto;
}

.ranking-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
}

.ranking-header h2 {
  font-size: 24px;
  color: #303133;
}

.my-rank {
  display: flex;
  align-items: center;
  gap: 15px;
  padding: 10px 20px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 25px;
  color: white;
  font-size: 14px;
}

.my-points {
  font-weight: bold;
}

.podium {
  display: flex;
  justify-content: center;
  align-items: flex-end;
  gap: 30px;
  margin-bottom: 30px;
  padding: 20px;
  background: white;
  border-radius: 12px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.podium-item {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.podium-avatar {
  font-size: 48px;
  margin-bottom: 10px;
}

.podium-name {
  font-size: 16px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 5px;
}

.podium-points {
  font-size: 14px;
  color: #666;
  margin-bottom: 10px;
}

.podium-stand {
  width: 80px;
  border-radius: 8px 8px 0 0;
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: bold;
  color: white;
}

.podium-item.first .podium-stand {
  height: 80px;
  background: linear-gradient(135deg, #ffd700 0%, #ffb700 100%);
}

.podium-item.second .podium-stand {
  height: 65px;
  background: linear-gradient(135deg, #c0c0c0 0%, #a8a8a8 100%);
}

.podium-item.third .podium-stand {
  height: 50px;
  background: linear-gradient(135deg, #cd7f32 0%, #b87333 100%);
}

.ranking-card {
  background: white;
  border-radius: 12px;
  padding: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.ranking-card h3 {
  margin: 0 0 20px 0;
  font-size: 18px;
  color: #303133;
}

.empty-tip {
  text-align: center;
  color: #999;
  padding: 40px;
}

.ranking-list {
  padding: 0 10px;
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
}

.ranking-item.is-me {
  background: linear-gradient(135deg, #e8f4fd 0%, #f0f7ff 100%);
  border: 2px solid #409eff;
}

.rank-num {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background: #e8e8e8;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  font-weight: bold;
  margin-right: 15px;
}

.rank-1, .rank-2, .rank-3 {
  background: transparent;
  font-size: 20px;
}

.user-info {
  flex: 1;
  display: flex;
  align-items: center;
  gap: 10px;
}

.user-name {
  font-size: 16px;
  color: #303133;
}

.is-me-tag {
  padding: 2px 8px;
  background: #409eff;
  color: white;
  border-radius: 10px;
  font-size: 12px;
}

.user-points {
  font-size: 16px;
  font-weight: bold;
  color: #f56c6c;
}
</style>