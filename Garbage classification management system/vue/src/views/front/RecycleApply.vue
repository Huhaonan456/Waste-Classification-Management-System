<template>
  <div class="main-content">
    <div class="points-card">
      <h2 style="text-align: center; margin-bottom: 20px;">回收申请</h2>
      <p style="text-align: center; color: #666; margin-bottom: 30px;">上传您投放垃圾的照片或视频，经管理员审核后可获得积分</p>

      <el-form :model="data.form" label-width="100px">
        <el-form-item label="垃圾类型" required>
          <el-select v-model="data.form.garbageType" placeholder="请选择垃圾类型">
            <el-option label="瓶子" value="瓶子" />
            <el-option label="电池" value="电池" />
            <el-option label="衣服" value="衣服" />
          </el-select>
        </el-form-item>

        <el-form-item label="投放数量" required>
          <el-input-number v-model="data.form.quantity" :min="1" :max="100" placeholder="请输入数量" />
        </el-form-item>

        <el-form-item label="预计积分">
          <div class="points-info">
            <span>{{ data.form.quantity || 0 }} x {{ pointsPerItem }}分 = <strong>{{ expectedPoints }}</strong>分</span>
          </div>
        </el-form-item>

        <el-form-item label="上传媒体">
          <div class="upload-area">
            <el-upload
              class="upload-demo"
              :action="uploadUrl"
              :headers="uploadHeaders"
              :file-list="data.fileList"
              :accept="'.jpg,.jpeg,.png,.mp4,.mov,.avi'"
              :limit="1"
              :on-success="handleUploadSuccess"
              :on-error="handleUploadError"
              :before-upload="beforeUpload"
            >
              <el-button size="small" type="primary">点击上传图片或视频</el-button>
              <div slot="tip" class="el-upload__tip">支持 jpg、png、mp4、mov 格式，最大50MB</div>
            </el-upload>
          </div>
        </el-form-item>

        <el-form-item label="描述">
          <el-input type="textarea" :rows="3" v-model="data.form.description" placeholder="请描述您的投放情况（可选）"></el-input>
        </el-form-item>

        <el-form-item>
          <el-button type="primary" @click="submitApply" :disabled="!canSubmit">提交申请</el-button>
          <el-button @click="resetForm">重置</el-button>
        </el-form-item>
      </el-form>
    </div>

    <div class="points-card">
      <h3>我的申请记录</h3>
      <div v-if="data.applyList.length === 0" class="empty-tip">暂无申请记录</div>
      <el-table v-else stripe :data="data.applyList">
        <el-table-column prop="garbageType" label="垃圾类型" />
        <el-table-column prop="quantity" label="数量" />
        <el-table-column prop="expectedPoints" label="预计积分" />
        <el-table-column prop="status" label="状态">
          <template v-slot="scope">
            <el-tag :type="getStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="actualPoints" label="获得积分">
          <template v-slot="scope">
            {{ scope.row.actualPoints || '-' }}
          </template>
        </el-table-column>
        <el-table-column prop="reviewComment" label="审核意见" />
        <el-table-column prop="createTime" label="申请时间" />
      </el-table>
    </div>
  </div>
</template>

<script setup>
import { reactive, computed, onMounted } from "vue";
import request from "@/utils/request.js";
import { ElMessage } from "element-plus";

const data = reactive({
  form: {
    garbageType: '',
    quantity: 1,
    description: ''
  },
  fileList: [],
  applyList: [],
  mediaUrl: ''
})

const user = JSON.parse(localStorage.getItem('xm-user') || '{}')

const uploadUrl = '/files/upload'

const uploadHeaders = computed(() => {
  const token = localStorage.getItem('xm-token')
  return {
    'token': token || ''
  }
})

const pointsPerItem = computed(() => {
  const map = {
    '瓶子': 3,
    '电池': 5,
    '衣服': 10
  }
  return map[data.form.garbageType] || 3
})

const expectedPoints = computed(() => {
  return (data.form.quantity || 0) * pointsPerItem.value
})

const canSubmit = computed(() => {
  return data.form.garbageType && data.form.quantity && data.mediaUrl
})

const handleUploadSuccess = (response) => {
  if (response.code === '200') {
    data.mediaUrl = response.data
    ElMessage.success('上传成功')
  } else {
    ElMessage.error('上传失败')
  }
}

const handleUploadError = (err) => {
  console.error('上传错误:', err)
  if (err && err.response) {
    ElMessage.error('上传失败: ' + (err.response.data?.msg || err.message || '网络错误'))
  } else {
    ElMessage.error('上传失败: ' + (err?.message || '未知错误'))
  }
}

const beforeUpload = (file) => {
  const isImage = file.type.startsWith('image/')
  const isVideo = file.type.startsWith('video/')
  const isLt50M = file.size / 1024 / 1024 < 50

  if (!isImage && !isVideo) {
    ElMessage.error('只能上传图片或视频文件')
    return false
  }
  if (!isLt50M) {
    ElMessage.error('文件大小不能超过50MB')
    return false
  }
  return true
}

const submitApply = () => {
  if (!canSubmit.value) {
    ElMessage.warning('请填写完整信息')
    return
  }

  const applyData = {
    userId: user.id,
    userName: user.username,
    garbageType: data.form.garbageType,
    quantity: data.form.quantity,
    mediaUrl: data.mediaUrl,
    mediaType: data.mediaUrl.includes('.mp4') || data.mediaUrl.includes('.mov') ? 'video' : 'image',
    description: data.form.description
  }

  request.post('/recycleApply/add', applyData).then(res => {
    if (res.code === '200') {
      ElMessage.success('申请提交成功，等待管理员审核')
      resetForm()
      loadApplyList()
    } else {
      ElMessage.error(res.msg || '提交失败')
    }
  }).catch(err => {
    ElMessage.error('请求失败')
  })
}

const resetForm = () => {
  data.form = {
    garbageType: '',
    quantity: 1,
    description: ''
  }
  data.fileList = []
  data.mediaUrl = ''
}

const getStatusType = (status) => {
  const map = {
    '待审核': 'warning',
    '通过': 'success',
    '拒绝': 'danger'
  }
  return map[status] || 'default'
}

const loadApplyList = () => {
  if (!user.id) return
  request.get('/recycleApply/selectByUserId/' + user.id).then(res => {
    if (res.code === '200') {
      data.applyList = res.data || []
    }
  })
}

onMounted(() => {
  loadApplyList()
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

.points-card h2, .points-card h3 {
  margin-bottom: 20px;
  color: #303133;
}

.points-info {
  padding: 10px;
  background: #f5f7fa;
  border-radius: 8px;
  color: #666;
}

.points-info strong {
  color: #409eff;
  font-size: 18px;
}

.upload-area {
  border: 1px dashed #d9d9d9;
  border-radius: 6px;
  padding: 20px;
  text-align: center;
}

.empty-tip {
  text-align: center;
  color: #999;
  padding: 40px;
}
</style>