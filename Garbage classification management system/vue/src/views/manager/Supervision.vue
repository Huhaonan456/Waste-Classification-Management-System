<template>
  <div>
    <div class="card" style="margin-bottom: 5px">
      <el-input v-model="data.userName" prefix-icon="Search" style="width: 240px; margin-right: 10px" placeholder="请输入用户名查询"></el-input>
      <el-select v-model="data.type" placeholder="选择类型" style="width: 150px; margin-right: 10px">
        <el-option label="分类成功" value="分类成功"></el-option>
        <el-option label="分类失败" value="分类失败"></el-option>
        <el-option label="违规" value="违规"></el-option>
        <el-option label="其他" value="其他"></el-option>
      </el-select>
      <el-button type="info" plain @click="load">查询</el-button>
      <el-button type="warning" plain style="margin: 0 10px" @click="reset">重置</el-button>
    </div>
    <div class="card" style="margin-bottom: 5px">
      <el-button type="primary" plain @click="handleAdd">新增督导记录</el-button>
      <el-button type="danger" plain @click="delBatch">批量删除</el-button>
    </div>

    <div class="card" style="margin-bottom: 5px">
      <el-table stripe :data="data.tableData" @selection-change="handleSelectionChange">
        <el-table-column type="selection" width="55" />
        <el-table-column prop="supervisorName" label="督导员" />
        <el-table-column prop="userName" label="被督导用户" />
        <el-table-column prop="points" label="积分变化">
          <template v-slot="scope">
            <span :style="{ color: scope.row.points > 0 ? '#67c23a' : '#f56c6c' }">{{ scope.row.points > 0 ? '+' : '' }}{{ scope.row.points }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="type" label="记录类型">
          <template v-slot="scope">
            <el-tag :type="getTypeTag(scope.row.type)">{{ scope.row.type }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="description" label="督导描述" />
        <el-table-column prop="createTime" label="记录时间" />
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

    <el-dialog title="新增督导记录" v-model="data.formVisible" width="45%" destroy-on-close>
      <el-form ref="form" :model="data.form" label-width="80px" style="padding: 20px">
        <el-form-item prop="userId" label="用户ID">
          <el-input type="number" v-model="data.form.userId" placeholder="请输入用户ID"></el-input>
        </el-form-item>
        <el-form-item prop="userName" label="用户姓名">
          <el-input v-model="data.form.userName" placeholder="请输入用户姓名"></el-input>
        </el-form-item>
        <el-form-item prop="type" label="记录类型">
          <el-select v-model="data.form.type" placeholder="请选择类型">
            <el-option label="分类成功" value="分类成功"></el-option>
            <el-option label="分类失败" value="分类失败"></el-option>
            <el-option label="违规" value="违规"></el-option>
            <el-option label="其他" value="其他"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item prop="points" label="积分变化">
          <el-input type="number" v-model="data.form.points" placeholder="正数为增加，负数为减少"></el-input>
        </el-form-item>
        <el-form-item prop="description" label="督导描述">
          <el-input type="textarea" v-model="data.form.description" placeholder="请输入督导描述或备注"></el-input>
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
  type: null,
  ids: []
})

const user = JSON.parse(localStorage.getItem('xm-user') || '{}')

const load = () => {
  request.get('/supervision/selectPage', {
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

const handleAdd = () => {
  data.form = {}
  data.formVisible = true
}

const add = () => {
  data.form.supervisorId = user.id
  data.form.supervisorName = user.name
  request.post('/supervision/add', data.form).then(res => {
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
  if (!data.form.type) {
    ElMessage.warning('请选择记录类型')
    return
  }
  if (data.form.points === undefined || data.form.points === null) {
    ElMessage.warning('请输入积分变化')
    return
  }
  add()
}

const del = (id) => {
  ElMessageBox.confirm('删除后数据无法恢复，您确定删除吗？', '删除确认', { type: 'warning' }).then(res => {
    request.delete('/supervision/delete/' + id).then(res => {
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
    request.delete("/supervision/delete/batch", {data: data.ids}).then(res => {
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
  data.type = null
  load()
}

const getTypeTag = (type) => {
  const map = {
    '分类成功': 'success',
    '分类失败': 'warning',
    '违规': 'danger',
    '其他': 'info'
  }
  return map[type] || 'info'
}

load()
</script>