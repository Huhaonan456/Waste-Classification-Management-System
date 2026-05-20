<template>
  <div class="feedback-container">
    <div class="page-title">用户反馈</div>
    
    <div class="feedback-form">
      <el-card title="提交反馈">
        <el-form :model="data.form" label-width="80px">
          <el-form-item prop="content" label="反馈内容">
            <el-input type="textarea" :rows="6" v-model="data.form.content" placeholder="请输入您的反馈内容，我们会尽快处理..."></el-input>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="submitFeedback">提交反馈</el-button>
          </el-form-item>
        </el-form>
      </el-card>
    </div>

    <div class="feedback-list">
      <el-card title="我的反馈记录">
        <div v-if="data.list.length === 0" class="empty-tip">暂无反馈记录</div>
        <el-timeline v-else>
          <el-timeline-item v-for="item in data.list" :key="item.id" :timestamp="formatTime(item.createTime)">
            <el-card :shadow="hover">
              <div class="feedback-content">{{ item.content }}</div>
              <div class="feedback-status">
                <el-tag :type="item.status === 'pending' ? 'warning' : 'success'">
                  {{ item.status === 'pending' ? '待处理' : '已处理' }}
                </el-tag>
              </div>
              <div v-if="item.reply" class="feedback-reply">
                <div class="reply-label">管理员回复：</div>
                <div class="reply-content">{{ item.reply }}</div>
                <div class="reply-time">{{ formatTime(item.replyTime) }}</div>
              </div>
            </el-card>
          </el-timeline-item>
        </el-timeline>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { reactive, onMounted } from "vue";
import request from "@/utils/request.js";
import { ElMessage } from "element-plus";

const data = reactive({
  form: {
    content: ''
  },
  list: []
})

const formatTime = (timeStr) => {
  if (!timeStr) return ''
  const date = new Date(timeStr)
  const year = date.getFullYear()
  const month = String(date.getMonth() + 1).padStart(2, '0')
  const day = String(date.getDate()).padStart(2, '0')
  const hours = String(date.getHours()).padStart(2, '0')
  const minutes = String(date.getMinutes()).padStart(2, '0')
  return `${year}-${month}-${day} ${hours}:${minutes}`
}

const submitFeedback = () => {
  if (!data.form.content.trim()) {
    ElMessage.warning('请输入反馈内容')
    return
  }
  
  const user = JSON.parse(localStorage.getItem('xm-user') || '{}')
  request.post('/feedback/add', {
    userId: user.id,
    username: user.username,
    content: data.form.content
  }).then(res => {
    if (res.code === '200') {
      ElMessage.success('反馈提交成功')
      data.form.content = ''
      loadMyFeedbacks()
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const loadMyFeedbacks = () => {
  const user = JSON.parse(localStorage.getItem('xm-user') || '{}')
  request.get('/feedback/selectAll', {
    params: {
      userId: user.id
    }
  }).then(res => {
    if (res.code === '200') {
      data.list = res.data || []
    }
  })
}

onMounted(() => {
  loadMyFeedbacks()
})
</script>

<style scoped>
.feedback-container {
  padding: 20px;
  max-width: 800px;
  margin: 0 auto;
}
.page-title {
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 20px;
  text-align: center;
  color: #333;
}
.feedback-form {
  margin-bottom: 30px;
}
.feedback-list {
  margin-top: 20px;
}
.empty-tip {
  text-align: center;
  color: #999;
  padding: 40px;
}
.feedback-content {
  color: #333;
  line-height: 1.6;
  margin-bottom: 10px;
}
.feedback-status {
  margin-bottom: 10px;
}
.feedback-reply {
  background: #f5f7fa;
  padding: 15px;
  border-radius: 4px;
  margin-top: 10px;
}
.reply-label {
  font-weight: bold;
  color: #666;
  margin-bottom: 5px;
}
.reply-content {
  color: #333;
  line-height: 1.6;
  margin-bottom: 5px;
}
.reply-time {
  color: #999;
  font-size: 12px;
}
</style>
