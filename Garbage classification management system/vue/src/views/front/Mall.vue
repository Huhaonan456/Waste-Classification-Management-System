<template>
  <div class="main-content">
    <div class="mall-header">
      <h2>积分商城</h2>
      <div class="user-points">
        <span>我的积分：</span>
        <span class="points-value">{{ data.totalPoints }}</span>
      </div>
    </div>

    <div class="prize-grid">
      <el-card v-for="prize in data.prizeList" :key="prize.id" class="prize-card">
        <div class="prize-image">
          <el-image :src="prize.image || 'https://neeko-copilot.bytedance.net/api/text_to_image?prompt=prize%20gift%20box%20with%20ribbon%20colorful&image_size=square'" fit="cover"></el-image>
        </div>
        <div class="prize-info">
          <h3>{{ prize.name }}</h3>
          <p class="prize-desc">{{ prize.description }}</p>
          <div class="prize-footer">
            <div class="prize-points">
              <span class="points-icon">积分</span>
              <span class="points-num">{{ prize.points }}</span>
            </div>
            <div class="prize-stock">库存：{{ prize.stock }}</div>
          </div>
          <el-button 
            :disabled="data.totalPoints < prize.points || prize.stock <= 0" 
            type="primary" 
            @click="handleExchange(prize)"
            class="exchange-btn"
          >
            {{ data.totalPoints < prize.points ? '积分不足' : (prize.stock <= 0 ? '库存不足' : '立即兑换') }}
          </el-button>
        </div>
      </el-card>
    </div>

    <el-dialog title="兑换确认" v-model="data.exchangeVisible" width="40%" destroy-on-close>
      <div v-if="data.selectedPrize">
        <div class="exchange-info">
          <p><strong>奖品：</strong>{{ data.selectedPrize.name }}</p>
          <p><strong>所需积分：</strong>{{ data.selectedPrize.points }}</p>
          <p><strong>当前积分：</strong>{{ data.totalPoints }}</p>
        </div>
        <el-form :model="data.exchangeForm" label-width="70px" style="margin-top: 20px">
          <el-form-item label="收货地址">
            <el-input v-model="data.exchangeForm.address" placeholder="请输入收货地址"></el-input>
          </el-form-item>
        </el-form>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.exchangeVisible = false">取 消</el-button>
          <el-button type="primary" @click="confirmExchange">确 认 兑 换</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import {reactive, onMounted} from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";

const data = reactive({
  totalPoints: 0,
  prizeList: [],
  exchangeVisible: false,
  selectedPrize: null,
  exchangeForm: {
    address: ''
  }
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

const loadPrizes = () => {
  request.get('/prize/active').then(res => {
    if (res.code === '200') {
      data.prizeList = res.data || []
    }
  })
}

const handleExchange = (prize) => {
  data.selectedPrize = prize
  data.exchangeForm.address = ''
  data.exchangeVisible = true
}

const confirmExchange = () => {
  if (!data.exchangeForm.address) {
    ElMessage.warning('请输入收货地址')
    return
  }
  const exchangeRecord = {
    userId: user.id,
    userName: user.name,
    prizeId: data.selectedPrize.id,
    address: data.exchangeForm.address
  }
  request.post('/exchange/add', exchangeRecord).then(res => {
    if (res.code === '200') {
      ElMessage.success('兑换成功，等待审核')
      data.exchangeVisible = false
      loadPoints()
      loadPrizes()
    } else {
      ElMessage.error(res.msg)
    }
  })
}

onMounted(() => {
  loadPoints()
  loadPrizes()
})
</script>

<style scoped>
.main-content {
  padding: 20px;
}

.mall-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.mall-header h2 {
  font-size: 24px;
  color: #303133;
}

.user-points {
  font-size: 18px;
  color: #666;
}

.points-value {
  font-size: 24px;
  font-weight: bold;
  color: #409eff;
  margin-left: 5px;
}

.prize-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 20px;
}

.prize-card {
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.prize-image {
  height: 200px;
  overflow: hidden;
}

.prize-image img {
  width: 100%;
  height: 100%;
}

.prize-info {
  padding: 15px;
}

.prize-info h3 {
  margin: 0 0 10px 0;
  font-size: 18px;
  color: #303133;
}

.prize-desc {
  margin: 0 0 15px 0;
  color: #999;
  font-size: 14px;
  line-height: 1.5;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.prize-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 15px;
}

.prize-points {
  display: flex;
  align-items: center;
}

.points-icon {
  font-size: 14px;
  color: #999;
  margin-right: 5px;
}

.points-num {
  font-size: 20px;
  font-weight: bold;
  color: #f56c6c;
}

.prize-stock {
  font-size: 14px;
  color: #999;
}

.exchange-btn {
  width: 100%;
}

.exchange-info {
  padding: 10px;
  background: #f9f9f9;
  border-radius: 8px;
}

.exchange-info p {
  margin: 5px 0;
  color: #666;
}
</style>