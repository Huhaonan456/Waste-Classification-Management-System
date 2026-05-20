<template>
  <div class="knowledge-container">
    <div class="page-title">垃圾分类科普</div>
    <div class="knowledge-list">
      <el-card class="knowledge-card" v-for="item in data.list" :key="item.id">
        <div class="knowledge-content">
          <div v-if="item.image" class="knowledge-image">
            <el-image :src="item.image" fit="cover" />
          </div>
          <div class="knowledge-info">
            <div class="knowledge-title">{{ item.title }}</div>
            <div class="knowledge-text">{{ item.content }}</div>
            <div class="knowledge-time">{{ formatTime(item.createTime) }}</div>
          </div>
        </div>
      </el-card>
    </div>
    <div v-if="data.list.length === 0" class="empty-tip">暂无数据</div>
  </div>
</template>

<script setup>
import { reactive } from "vue";
import request from "@/utils/request.js";

const data = reactive({
  list: []
})

const formatTime = (timeStr) => {
  if (!timeStr) return ''
  const date = new Date(timeStr)
  const year = date.getFullYear()
  const month = String(date.getMonth() + 1).padStart(2, '0')
  const day = String(date.getDate()).padStart(2, '0')
  return `${year}-${month}-${day}`
}

const load = () => {
  request.get('/garbageKnowledge/selectAll').then(res => {
    if (res.code === '200') {
      data.list = res.data || []
    }
  })
}

load()
</script>

<style scoped>
.knowledge-container {
  padding: 20px;
}
.page-title {
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 20px;
  text-align: center;
  color: #333;
}
.knowledge-list {
  max-width: 900px;
  margin: 0 auto;
}
.knowledge-card {
  margin-bottom: 20px;
}
.knowledge-content {
  display: flex;
  gap: 20px;
}
.knowledge-image {
  width: 200px;
  height: 150px;
  flex-shrink: 0;
}
.knowledge-image :deep(.el-image) {
  width: 100%;
  height: 100%;
}
.knowledge-info {
  flex: 1;
}
.knowledge-title {
  font-size: 18px;
  font-weight: bold;
  color: #333;
  margin-bottom: 10px;
}
.knowledge-text {
  color: #666;
  line-height: 1.8;
  margin-bottom: 10px;
}
.knowledge-time {
  color: #999;
  font-size: 14px;
}
.empty-tip {
  text-align: center;
  color: #999;
  padding: 50px;
}
</style>
