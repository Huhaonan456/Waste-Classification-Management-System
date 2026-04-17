<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input v-model="data.userName" prefix-icon="Search" style="width: 240px; margin-right: 10px" placeholder="请输入用户名查询"></el-input>
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>
    <div class="card" style="margin-bottom: 5px">
      <el-button type="primary" plain @click="handleAdd">登记垃圾重量</el-button>
      <el-button type="danger" plain @click="delBatch">批量删除</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-table stripe :data="data.tableData" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="userName" label="用户姓名" />
        <el-table-column prop="dryWeight" label="干垃圾(kg)" />
        <el-table-column prop="wetWeight" label="湿垃圾(kg)" />
        <el-table-column prop="recyclableWeight" label="可回收物(kg)" />
        <el-table-column prop="totalWeight" label="总重量(kg)" />
        <el-table-column prop="createTime" label="登记时间" />
        <el-table-column label="操作" width="100" fixed="right">
          <template v-slot="scope">
            <el-button type="danger" circle :icon="Delete" @click="del(scope.row.id)"></el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <div class="card" v-if="data.total">
      <el-pagination @current-change="load" background layout="prev, pager, next" :page-size="data.pageSize" v-model:current-page="data.pageNum" :total="data.total" />
    </div>

    <el-dialog title="登记垃圾重量" v-model="data.formVisible" width="45%" destroy-on-close>
      <el-form ref="form" :model="data.form" label-width="90px" style="padding: 20px">
        <el-form-item prop="userId" label="用户ID">
          <el-input type="number" v-model="data.form.userId" placeholder="请输入用户ID"></el-input>
        </el-form-item>
        <el-form-item prop="userName" label="用户姓名">
          <el-input v-model="data.form.userName" placeholder="请输入用户姓名"></el-input>
        </el-form-item>
        <el-form-item prop="dryWeight" label="干垃圾(kg)">
          <el-input type="number" step="0.01" v-model="data.form.dryWeight" placeholder="请输入干垃圾重量"></el-input>
        </el-form-item>
        <el-form-item prop="wetWeight" label="湿垃圾(kg)">
          <el-input type="number" step="0.01" v-model="data.form.wetWeight" placeholder="请输入湿垃圾重量"></el-input>
        </el-form-item>
        <el-form-item prop="recyclableWeight" label="可回收物(kg)">
          <el-input type="number" step="0.01" v-model="data.form.recyclableWeight" placeholder="请输入可回收物重量"></el-input>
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
import {reactive} from "vue";
import request from "@/utils/request.js";
import {ElMessage, ElMessageBox} from "element-plus";
import {Delete} from "@element-plus/icons-vue";

const data = reactive({
  formVisible: false,
  form: {},
  tableData: [],
  pageNum: 1,
  pageSize: 10,
  total: 0,
  userName: null,
  ids: []
})

const load = () => {
  request.get('/statistics/weight/selectPage', {
    params: {
      pageNum: data.pageNum,
      pageSize: data.pageSize,
      userName: data.userName
    }
  }).then(res => {
    if (res.code === '200') {
      data.tableData = res.data?.list || []
      data.total = res.data?.total
    }
  })
}

const handleAdd = () => {
  data.form = {}
  data.formVisible = true
}

const add = () => {
  request.post('/statistics/weight/add', data.form).then(res => {
    if (res.code === '200') {
      ElMessage.success('操作成功')
      data.formVisible = false
      load()
    } else {
      ElMessage.error(res.msg)
    }
  })
}

const save = () => {
  if (!data.form.userId) {
    ElMessage.warning('请输入用户ID')
    return
  }
  if (!data.form.userName) {
    ElMessage.warning('请输入用户姓名')
    return
  }
  if (!data.form.dryWeight && !data.form.wetWeight && !data.form.recyclableWeight) {
    ElMessage.warning('请至少输入一种垃圾重量')
    return
  }
  add()
}

const del = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete('/statistics/weight/delete/' + id).then(res => {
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

const delBatch = () => {
  if (!data.ids.length) {
    ElMessage.warning("请选择数据")
    return
  }
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete("/statistics/weight/delete/batch", {data: data.ids}).then(res => {
      if (res.code === '200') {
        ElMessage.success('操作成功')
        load()
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch(err => {
    console.error(err)
  })
}

const handleSelectionChange = (rows) => {
  data.ids = rows.map(v => v.id)
}

const reset = () => {
  data.userName = null
  load()
}

load()
</script>