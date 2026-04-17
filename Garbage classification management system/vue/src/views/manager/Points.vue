<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input v-model="data.userName" prefix-icon="Search" style="width: 240px; margin-right: 10px" placeholder="请输入用户名查询"></el-input>
      <el-select v-model="data.type" placeholder="选择类型" style="width: 150px; margin-right: 10px">
        <el-option label="签到" value="签到"></el-option>
        <el-option label="答题" value="答题"></el-option>
        <el-option label="兑换" value="兑换"></el-option>
      </el-select>
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-table stripe :data="data.tableData">
        <el-table-column prop="userName" label="用户名" />
        <el-table-column prop="points" label="积分变化">
          <template v-slot="scope">
            <span :style="{ color: scope.row.points > 0 ? '#67c23a' : '#f56c6c' }">{{ scope.row.points > 0 ? '+' : '' }}{{ scope.row.points }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="balance" label="当前余额" />
        <el-table-column prop="type" label="类型" />
        <el-table-column prop="description" label="描述" />
        <el-table-column prop="createTime" label="时间" />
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

const data = reactive({
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
  userName: null,
  type: null
})

const load = () => {
  request.get('/points/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      userName: data.userName,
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
  data.userName = null
  data.type = null
  load()
}

load()
</script>