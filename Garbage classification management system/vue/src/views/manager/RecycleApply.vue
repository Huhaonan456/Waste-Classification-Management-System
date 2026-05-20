<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-select v-model="data.status" placeholder="请选择状态" clearable style="width: 150px; margin-right: 10px">
        <el-option label="待审核" value="待审核" />
        <el-option label="通过" value="通过" />
        <el-option label="拒绝" value="拒绝" />
      </el-select>
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>

    <div class="card">
      <h3>回收申请审核</h3>
      <div v-if="data.applyList.length === 0" class="empty-tip">暂无申请记录</div>
      <el-table v-else stripe :data="data.applyList">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="userName" label="用户" />
        <el-table-column prop="garbageType" label="垃圾类型" />
        <el-table-column prop="quantity" label="数量" />
        <el-table-column prop="expectedPoints" label="预计积分" />
        <el-table-column prop="mediaUrl" label="媒体文件" width="200">
          <template v-slot="scope">
            <div class="media-preview">
              <el-image 
                v-if="scope.row.mediaType === 'image'"
                :src="scope.row.mediaUrl" 
                :preview-src-list="[scope.row.mediaUrl]"
                class="preview-image"
              />
              <video v-else :src="scope.row.mediaUrl" controls class="preview-video" />
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="description" label="描述" />
        <el-table-column prop="status" label="状态" width="100">
          <template v-slot="scope">
            <el-tag :type="getStatusType(scope.row.status)">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="reviewComment" label="审核意见" />
        <el-table-column prop="actualPoints" label="获得积分" />
        <el-table-column prop="createTime" label="申请时间" width="180" />
        <el-table-column label="操作" width="250" fixed="right">
          <template v-slot="scope">
            <el-button v-if="scope.row.status === '待审核'" type="primary" size="small" @click="openReview(scope.row)">审核</el-button>
            <el-button type="danger" size="small" @click="del(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <el-dialog title="审核申请" v-model="data.reviewVisible" width="50%" destroy-on-close>
      <div v-if="data.currentApply" class="review-content">
        <div class="review-info">
          <p><strong>申请人：</strong>{{ data.currentApply.userName }}</p>
          <p><strong>垃圾类型：</strong>{{ data.currentApply.garbageType }}</p>
          <p><strong>数量：</strong>{{ data.currentApply.quantity }}</p>
          <p><strong>预计积分：</strong>{{ data.currentApply.expectedPoints }}分</p>
          <p><strong>描述：</strong>{{ data.currentApply.description }}</p>
        </div>
        
        <div class="media-container">
          <el-image 
            v-if="data.currentApply.mediaType === 'image'"
            :src="data.currentApply.mediaUrl" 
            class="review-image"
            fit="contain"
          />
          <video v-else :src="data.currentApply.mediaUrl" controls class="review-video" />
        </div>

        <el-form :model="data.reviewForm" label-width="80px" style="margin-top: 20px;">
          <el-form-item label="审核结果">
            <el-radio-group v-model="data.reviewForm.status">
              <el-radio label="通过" />
              <el-radio label="拒绝" />
            </el-radio-group>
          </el-form-item>
          
          <el-form-item label="实际积分" v-if="data.reviewForm.status === '通过'">
            <el-input-number v-model="data.reviewForm.actualPoints" :min="0" :max="data.currentApply.expectedPoints" />
          </el-form-item>
          
          <el-form-item label="审核意见">
            <el-input type="textarea" :rows="3" v-model="data.reviewForm.comment"></el-input>
          </el-form-item>
        </el-form>
      </div>
      
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.reviewVisible = false">取 消</el-button>
          <el-button type="primary" @click="submitReview">确 定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { reactive, onMounted } from "vue";
import request from "@/utils/request.js";
import { ElMessage, ElMessageBox } from "element-plus";

const data = reactive({
  applyList: [],
  status: '',
  reviewVisible: false,
  currentApply: {},
  reviewForm: {
    status: '',
    actualPoints: 0,
    comment: ''
  }
})

const getStatusType = (status) => {
  const map = {
    '待审核': 'warning',
    '通过': 'success',
    '拒绝': 'danger'
  }
  return map[status] || 'default'
}

const load = () => {
  request.get('/recycleApply/selectAll', {
    params: {
      status: data.status || null
    }
  }).then(res => {
    if (res.code === '200') {
      data.applyList = res.data || []
    }
  })
}

const openReview = (apply) => {
  data.currentApply = apply
  data.reviewForm = {
    status: '',
    actualPoints: apply.expectedPoints,
    comment: ''
  }
  data.reviewVisible = true
}

const submitReview = () => {
  if (!data.reviewForm.status) {
    ElMessage.warning('请选择审核结果')
    return
  }
  
  if (data.reviewForm.status === '通过' && (!data.reviewForm.actualPoints || data.reviewForm.actualPoints <= 0)) {
    ElMessage.warning('请输入实际积分')
    return
  }

  request.post('/recycleApply/review', {
    id: data.currentApply.id,
    status: data.reviewForm.status,
    actualPoints: data.reviewForm.status === '通过' ? data.reviewForm.actualPoints : 0,
    comment: data.reviewForm.comment
  }).then(res => {
    if (res.code === '200') {
      ElMessage.success('审核完成')
      data.reviewVisible = false
      load()
    } else {
      ElMessage.error(res.msg || '审核失败')
    }
  }).catch(err => {
    ElMessage.error('请求失败')
  })
}

const del = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete('/recycleApply/delete/' + id).then(res => {
      if (res.code === '200') {
        ElMessage.success("删除成功")
        load()
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch(err => {
    console.error(err)
  })
}

const reset = () => {
  data.status = ''
  load()
}

onMounted(() => {
  load()
})
</script>

<style scoped>
.card {
  background: white;
  border-radius: 8px;
  padding: 20px;
  margin-bottom: 20px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.card h3 {
  margin-bottom: 20px;
  color: #303133;
}

.empty-tip {
  text-align: center;
  color: #999;
  padding: 40px;
}

.media-preview {
  max-width: 150px;
}

.preview-image {
  width: 100%;
  max-height: 80px;
  object-fit: cover;
}

.preview-video {
  width: 100%;
  max-height: 80px;
}

.review-content {
  padding: 10px;
}

.review-info {
  margin-bottom: 20px;
}

.review-info p {
  margin: 8px 0;
}

.media-container {
  max-width: 100%;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  padding: 10px;
  background: #fafafa;
}

.review-image {
  max-width: 100%;
  max-height: 300px;
}

.review-video {
  max-width: 100%;
  max-height: 300px;
}
</style>