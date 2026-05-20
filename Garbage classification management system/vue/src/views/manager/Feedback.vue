<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input v-model="data.username" prefix-icon="Search" style="width: 200px; margin-right: 10px" placeholder="请输入用户名查询"></el-input>
      <el-select v-model="data.status" placeholder="请选择状态" clearable style="width: 150px; margin-right: 10px">
        <el-option label="待处理" value="pending" />
        <el-option label="已处理" value="resolved" />
      </el-select>
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-table stripe :data="data.tableData">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="username" label="用户名" />
        <el-table-column prop="content" label="反馈内容" show-overflow-tooltip />
        <el-table-column prop="status" label="状态" width="100">
          <template v-slot="scope">
            <el-tag :type="scope.row.status === 'pending' ? 'warning' : 'success'">
              {{ scope.row.status === 'pending' ? '待处理' : '已处理' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="reply" label="回复内容" show-overflow-tooltip />
        <el-table-column prop="createTime" label="提交时间" width="180">
          <template v-slot="scope">
            {{ formatTime(scope.row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="replyTime" label="回复时间" width="180">
          <template v-slot="scope">
            {{ formatTime(scope.row.replyTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120" fixed="right">
          <template v-slot="scope">
            <el-button type="primary" circle :icon="Message" @click="handleReply(scope.row)" v-if="scope.row.status === 'pending'"></el-button>
            <el-button type="danger" circle :icon="Delete" @click="del(scope.row.id)"></el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="card" v-if="data.total">
      <el-pagination @current-change="load" background layout="prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>

    <el-dialog title="回复反馈" v-model="data.formVisible" width="40%" destroy-on-close>
      <el-form :model="data.form" label-width="80px" style="padding: 20px">
        <el-form-item label="反馈内容">
          <el-input type="textarea" :rows="4" :value="data.form.content" disabled></el-input>
        </el-form-item>
        <el-form-item prop="reply" label="回复内容">
          <el-input type="textarea" :rows="4" v-model="data.form.reply" placeholder="请输入回复内容"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.formVisible = false">取 消</el-button>
          <el-button type="primary" @click="saveReply">确 定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { reactive } from "vue";
import request from "@/utils/request.js";
import { ElMessage, ElMessageBox } from "element-plus";
import { Delete, Message } from "@element-plus/icons-vue";

const data = reactive({
  formVisible: false,
  form: {},
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
  username: null,
  status: null
})

const formatTime = (timeStr) => {
  if (!timeStr) return ''
  const date = new Date(timeStr)
  const year = date.getFullYear()
  const month = String(date.getMonth() + 1).padStart(2, '0')
  const day = String(date.getDate()).padStart(2, '0')
  const hours = String(date.getHours()).padStart(2, '0')
  const minutes = String(date.getMinutes()).padStart(2, '0')
  const seconds = String(date.getSeconds()).padStart(2, '0')
  return `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`
}

const load = () => {
  request.get('/feedback/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      username: data.username,
      status: data.status
    }
  }).then(res => {
    if (res.code === '200') {
      data.tableData = res.data?.list || []
      data.total = res.data?.total
    }
  })
}

const handleReply = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.formVisible = true
}

const saveReply = () => {
  if (!data.form.reply.trim()) {
    ElMessage.warning('请输入回复内容')
    return
  }
  request.put('/feedback/reply', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('回复成功')
      data.formVisible = false
      load()
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const del = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete('/feedback/delete/' + id).then(res => {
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
  data.username = null
  data.status = null
  load()
}

load()
</script>
