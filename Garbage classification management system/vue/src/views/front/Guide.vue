<template>
  <div class="guide-container">
    <div class="page-title">垃圾分类引导</div>
    
    <div class="search-box">
      <el-input v-model="data.name" prefix-icon="Search" style="width: 200px; margin-right: 10px" placeholder="请输入垃圾名称查询"></el-input>
      <el-select v-model="data.type" placeholder="请选择垃圾类型" clearable style="width: 150px; margin-right: 10px">
        <el-option label="可回收物" value="可回收物" />
        <el-option label="有害垃圾" value="有害垃圾" />
        <el-option label="湿垃圾" value="湿垃圾" />
        <el-option label="干垃圾" value="干垃圾" />
      </el-select>
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>

    <div class="table-box">
      <el-table stripe :data="data.tableData">
        <el-table-column prop="name" label="垃圾名称" />
        <el-table-column prop="type" label="垃圾类型" width="120">
          <template v-slot="scope">
            <el-tag :type="getTypeColor(scope.row.type)">{{ scope.row.type }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="description" label="说明" show-overflow-tooltip />
        <el-table-column label="创建时间" width="180">
          <template v-slot="scope">
            {{ formatTime(scope.row.createTime) }}
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="pagination-box" v-if="data.total">
      <el-pagination @current-change="load" background layout="prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>
    <div v-if="data.tableData.length === 0" class="empty-tip">暂无数据</div>
  </div>
</template>

<script setup>
import {reactive} from "vue";
import request from "@/utils/request.js";

const data = reactive({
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
    '可回收物': 'success',
    '有害垃圾': 'danger',
    '湿垃圾': 'warning',
    '干垃圾': 'info'
  }
  return map[type] || ''
}

const load = () => {
  request.get('/garbageGuide/selectPage', {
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

const reset = () => {
  data.name = null
  data.type = null
  load()
}

load()
</script>

<style scoped>
.guide-container {
  padding: 20px;
}
.page-title {
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 20px;
  text-align: center;
  color: #333;
}
.search-box {
  max-width: 800px;
  margin: 0 auto 20px;
  text-align: center;
}
.table-box {
  max-width: 1000px;
  margin: 0 auto;
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  padding: 20px;
}
.pagination-box {
  max-width: 1000px;
  margin: 20px auto 0;
  text-align: right;
}
.empty-tip {
  text-align: center;
  color: #999;
  padding: 50px;
}
</style>
