<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input v-model="data.userName" prefix-icon="Search" style="width: 240px; margin-right: 10px" placeholder="请输入用户名查询"></el-input>
      <el-select v-model="data.status" placeholder="选择状态" style="width: 150px; margin-right: 10px">
        <el-option label="待审核" :value="0"></el-option>
        <el-option label="已兑换" :value="1"></el-option>
        <el-option label="已取消" :value="2"></el-option>
      </el-select>
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-table stripe :data="data.tableData">
        <el-table-column prop="userName" label="用户名" />
        <el-table-column prop="prizeName" label="奖品名称" />
        <el-table-column prop="points" label="消耗积分" />
        <el-table-column prop="address" label="收货地址" />
        <el-table-column prop="status" label="状态">
          <template v-slot="scope">
            <el-tag :type="getStatusType(scope.row.status)">{{ getStatusText(scope.row.status) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="兑换时间" />
        <el-table-column label="操作" width="150" fixed="right">
          <template v-slot="scope">
            <el-button v-if="scope.row.status === 0" type="success" circle :icon="Check" @click="approve(scope.row)"></el-button>
            <el-button v-if="scope.row.status === 0" type="danger" circle :icon="Close" @click="cancel(scope.row)"></el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="card" v-if="data.total">
      <el-pagination @current-change="load" background layout="prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>
  </div>
</template>

<script setup>
import {reactive} from "vue";
import request from "@/utils/request.js";
import {ElMessage} from "element-plus";
import {Check, Close} from "@element-plus/icons-vue";

const data = reactive({
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
  userName: null,
  status: null
})

const load = () => {
  request.get('/exchange/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      userName: data.userName,
      status: data.status
    }
  }).then(res => {
    if (res.code === '200') {
      data.tableData = res.data?.list || []
      data.total = res.data?.total
    }
  })
}

const reset = () => {
  data.userName = null
  data.status = null
  load()
}

const getStatusText = (status) => {
  const map = { 0: '待审核', 1: '已兑换', 2: '已取消' }
  return map[status] || '未知'
}

const getStatusType = (status) => {
  const map = { 0: 'warning', 1: 'success', 2: 'danger' }
  return map[status] || 'info'
}

const approve = (row) => {
  row.status = 1
  request.put('/exchange/update', row).then(res => {
    if (res.code === '200') {
      ElMessage.success('已通过')
      load()
    }
  })
}

const cancel = (row) => {
  row.status = 2
  request.put('/exchange/update', row).then(res => {
    if (res.code === '200') {
      ElMessage.success('已取消')
      load()
    }
  })
}

load()
</script>