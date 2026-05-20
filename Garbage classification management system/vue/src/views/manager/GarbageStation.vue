<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input v-model="data.name" prefix-icon="Search" style="width: 200px; margin-right: 10px" placeholder="请输入站点名称查询"></el-input>
      <el-select v-model="data.type" placeholder="请选择站点类型" clearable style="width: 150px; margin-right: 10px">
        <el-option label="综合投放" value="综合投放" />
        <el-option label="可回收物" value="可回收物" />
        <el-option label="有害垃圾" value="有害垃圾" />
        <el-option label="湿垃圾" value="湿垃圾" />
        <el-option label="干垃圾" value="干垃圾" />
        <el-option label="瓶子回收" value="瓶子回收" />
        <el-option label="衣物回收" value="衣物回收" />
        <el-option label="电池回收" value="电池回收" />
      </el-select>
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
      <el-button type="primary" plain @click="openAdd">添加投放点</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-table stripe :data="data.tableData">
        <el-table-column prop="id" label="ID" width="80" />
        <el-table-column prop="name" label="站点名称" />
        <el-table-column prop="address" label="详细地址" />
        <el-table-column prop="latitude" label="纬度" width="120" />
        <el-table-column prop="longitude" label="经度" width="120" />
        <el-table-column prop="type" label="站点类型" width="100">
          <template v-slot="scope">
            <el-tag :type="getTypeColor(scope.row.type)">{{ scope.row.type }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="description" label="描述" show-overflow-tooltip />
        <el-table-column prop="createTime" label="创建时间" width="180">
          <template v-slot="scope">
            {{ formatTime(scope.row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" fixed="right">
          <template v-slot="scope">
            <el-button type="primary" circle :icon="Edit" @click="openEdit(scope.row)"></el-button>
            <el-button type="danger" circle :icon="Delete" @click="del(scope.row.id)"></el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="card" v-if="data.total">
      <el-pagination @current-change="load" background layout="prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>

    <el-dialog title="添加投放点" v-model="data.formVisible" width="40%" destroy-on-close>
      <el-form :model="data.form" label-width="80px" style="padding: 20px">
        <el-form-item prop="name" label="站点名称">
          <el-input v-model="data.form.name"></el-input>
        </el-form-item>
        <el-form-item prop="address" label="详细地址">
          <el-input v-model="data.form.address"></el-input>
        </el-form-item>
        <el-form-item prop="latitude" label="纬度">
          <el-input v-model="data.form.latitude" placeholder="如：31.2304"></el-input>
        </el-form-item>
        <el-form-item prop="longitude" label="经度">
          <el-input v-model="data.form.longitude" placeholder="如：121.4737"></el-input>
        </el-form-item>
        <el-form-item prop="type" label="站点类型">
          <el-select v-model="data.form.type">
            <el-option label="综合投放" value="综合投放" />
            <el-option label="可回收物" value="可回收物" />
            <el-option label="有害垃圾" value="有害垃圾" />
            <el-option label="湿垃圾" value="湿垃圾" />
            <el-option label="干垃圾" value="干垃圾" />
            <el-option label="瓶子回收" value="瓶子回收" />
            <el-option label="衣物回收" value="衣物回收" />
            <el-option label="电池回收" value="电池回收" />
          </el-select>
        </el-form-item>
        <el-form-item prop="description" label="描述">
          <el-input type="textarea" :rows="3" v-model="data.form.description"></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="data.formVisible = false">取 消</el-button>
          <el-button type="primary" @click="save">确 定</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { reactive } from "vue";
import request from "@/utils/request.js";
import { ElMessage, ElMessageBox } from "element-plus";
import { Delete, Edit } from "@element-plus/icons-vue";

const data = reactive({
  formVisible: false,
  form: {},
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
  name: null,
  type: null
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

const getTypeColor = (type) => {
  const map = {
    '综合投放': 'success',
    '可回收物': 'info',
    '有害垃圾': 'danger',
    '湿垃圾': 'warning',
    '干垃圾': 'primary',
    '瓶子回收': 'info',
    '衣物回收': 'success',
    '电池回收': 'danger'
  }
  return map[type] || 'default'
}

const load = () => {
  request.get('/garbageStation/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      name: data.name,
      type: data.type
    }
  }).then(res => {
    if (res.code === '200') {
      data.tableData = res.data?.list || []
      data.total = res.data?.total
    }
  })
}

const openAdd = () => {
  data.form = {}
  data.formVisible = true
}

const openEdit = (row) => {
  data.form = JSON.parse(JSON.stringify(row))
  data.formVisible = true
}

const save = () => {
  if (!data.form.name) {
    ElMessage.warning('请输入站点名称')
    return
  }
  if (!data.form.address) {
    ElMessage.warning('请输入详细地址')
    return
  }
  if (!data.form.latitude && !data.form.longitude) {
    ElMessage.warning('请输入经纬度')
    return
  }
  if (!data.form.type) {
    ElMessage.warning('请选择站点类型')
    return
  }
  
  const formData = { ...data.form }
  if (typeof formData.latitude === 'string') {
    formData.latitude = parseFloat(formData.latitude)
  }
  if (typeof formData.longitude === 'string') {
    formData.longitude = parseFloat(formData.longitude)
  }
  
  const url = data.form.id ? '/garbageStation/update' : '/garbageStation/add'
  const method = data.form.id ? 'put' : 'post'
  request[method](url, formData).then(res => {
    if (res.code === '200') {
      ElMessage.success(data.form.id ? '修改成功' : '添加成功')
      data.formVisible = false
      load()
    } else {
      ElMessage.error(res.msg || '操作失败')
    }
  }).catch(err => {
    console.error(err)
    ElMessage.error('请求失败，请检查网络或后端服务')
  })
}

const del = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete('/garbageStation/delete/' + id).then(res => {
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
  data.name = null
  data.type = null
  load()
}

load()
</script>
