<template>
  <div class="app-container">
    <div class="topLable">
      <div class="tit"><span><i class="icon">&#xe610;</i> 任务管理</span> </div>
      <div class="info">
        <div class="butItem" @click="addOrUpdateHandle()">新增</div>
        <div class="butItem" @click="logHandle()">日志</div>
        <el-input class="seach" v-model="listQuery.beanName" @input="getDataList" size="mini" placeholder="请输入bean名称"></el-input>
      </div>
    </div>
    <div class="content">
      <el-table
        :data="dataList"
        v-loading="dataListLoading"
        @selection-change="selectionChangeHandle"
        style="width: 100%;">
        <el-table-column
          prop="jobId"
          header-align="center"
          align="center"
          width="80"
          label="ID">
        </el-table-column>
        <el-table-column
          prop="beanName"
          header-align="center"
          align="center"
          label="bean名称">
        </el-table-column>
        <el-table-column
          prop="methodName"
          header-align="center"
          align="center"
          label="方法名称">
        </el-table-column>
        <el-table-column
          prop="params"
          header-align="center"
          align="center"
          label="参数">
        </el-table-column>
        <el-table-column
          prop="cronExpression"
          header-align="center"
          align="center"
          label="cron表达式">
        </el-table-column>
        <el-table-column
          prop="remark"
          header-align="center"
          align="center"
          label="备注">
        </el-table-column>
        <el-table-column
          prop="status"
          header-align="center"
          align="center"
          label="状态">
          <template #default="scope">
            <el-tag v-if="scope.row.status === 0" size="small">正常</el-tag>
            <el-tag v-else size="small" type="danger">暂停</el-tag>
          </template>
        </el-table-column>
        <el-table-column
          fixed="right"
          header-align="center"
          align="center"
          width="150"
          label="操作">
          <template #default="scope">
            <el-button type="text" size="small" @click="addOrUpdateHandle(scope.row.jobId)">修改</el-button>
            <el-button type="text" size="small" @click="deleteHandle(scope.row.jobId)">删除</el-button>
            <el-button type="text" size="small" @click="pauseHandle(scope.row.jobId)">暂停</el-button>
            <el-button type="text" size="small" @click="resumeHandle(scope.row.jobId)">恢复</el-button>
            <el-button type="text" size="small" @click="runHandle(scope.row.jobId)">立即执行</el-button>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
        class="pageList"
        background
        layout="prev, pager, next"
        @current-change="currentChangeHandle"
        :total="Number(totalPage)">
      </el-pagination>
    </div>

    <AddOrUpdate v-if="addOrUpdateVisible" ref="addOrUpdateRef" @refreshDataList="getDataList" />
    <Log v-if="logVisible" ref="logRef" />
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import AddOrUpdate from './schedule-add-or-update.vue'
import Log from './schedule-log.vue'
import { getJobList, deleteJob, runJob, pauseJob, resumeJob } from '@/api/admin'

const dataForm = reactive({
  beanName: ''
})
const dataList = ref<unknown[]>([])
const pageIndex = ref(1)
const pageSize = ref(10)
const totalPage = ref(0)
const dataListLoading = ref(false)
const dataListSelections = ref<{ jobId: number }[]>([])
const addOrUpdateVisible = ref(false)
const logVisible = ref(false)
const addOrUpdateRef = ref()
const logRef = ref()
const listQuery = reactive({
  beanName: '',
  page: 1,
  pagesize: 10
})

function getDataList() {
  dataListLoading.value = true
  getJobList({
    page: pageIndex.value,
    limit: pageSize.value,
    beanName: dataForm.beanName
  }).then((res) => {
    const data = res.data
    if (data) {
      if (data.code === 0) {
        dataList.value = data.page.list
        totalPage.value = data.page.totalCount
      } else {
        dataList.value = []
        totalPage.value = 0
      }
      dataListLoading.value = false
    }
  }).catch(() => {})
}

function sizeChangeHandle(val: number) {
  pageSize.value = val
  pageIndex.value = 1
  getDataList()
}

function currentChangeHandle(val: number) {
  pageIndex.value = val
  getDataList()
}

function selectionChangeHandle(val: { jobId: number }[]) {
  dataListSelections.value = val
}

function addOrUpdateHandle(id?: number) {
  addOrUpdateVisible.value = true
  if (id !== undefined) {
    listQuery.beanName = ''
  }
  setTimeout(() => {
    addOrUpdateRef.value?.init(id ?? 0)
  })
}

function deleteHandle(id?: number) {
  const ids = id ? [id] : dataListSelections.value.map((item) => item.jobId)
  ElMessageBox.confirm(`确定对[id=${ids.join(',')}]进行[${id ? '删除' : '批量删除'}]操作?`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    deleteJob(ids).then((res) => {
      if (res) {
        if (res.data.code === 0) {
          ElMessage({
            message: '操作成功',
            type: 'success',
            duration: 1500,
            onClose: () => {
              getDataList()
            }
          })
        } else {
          ElMessage.error(res.msg)
        }
      }
    })
  }).catch(() => {})
}

function pauseHandle(id?: number) {
  const ids = id ? [id] : dataListSelections.value.map((item) => item.jobId)
  ElMessageBox.confirm(`确定对[id=${ids.join(',')}]进行[${id ? '暂停' : '批量暂停'}]操作?`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    pauseJob(ids).then((res) => {
      if (res.data.code === 0) {
        ElMessage({
          message: '操作成功',
          type: 'success',
          duration: 1500,
          onClose: () => {
            getDataList()
          }
        })
      } else {
        ElMessage.error(res.data.msg)
      }
    })
  }).catch(() => {})
}

function resumeHandle(id?: number) {
  const ids = id ? [id] : dataListSelections.value.map((item) => item.jobId)
  ElMessageBox.confirm(`确定对[id=${ids.join(',')}]进行[${id ? '恢复' : '批量恢复'}]操作?`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    resumeJob(ids).then((res) => {
      if (res.data.code === 0) {
        ElMessage({
          message: '操作成功',
          type: 'success',
          duration: 1500,
          onClose: () => {
            getDataList()
          }
        })
      } else {
        ElMessage.error(res.msg)
      }
    })
  }).catch(() => {})
}

function runHandle(id?: number) {
  const ids = id ? [id] : dataListSelections.value.map((item) => item.jobId)
  ElMessageBox.confirm(`确定对[id=${ids.join(',')}]进行[${id ? '立即执行' : '批量立即执行'}]操作?`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    runJob(ids).then((res) => {
      if (res.data.code === 0) {
        ElMessage({
          message: '操作成功',
          type: 'success',
          duration: 1500,
          onClose: () => {
            getDataList()
          }
        })
      } else {
        ElMessage.error(res.data.msg)
      }
    })
  }).catch(() => {})
}

function logHandle() {
  logVisible.value = true
  setTimeout(() => {
    logRef.value?.init()
  })
}

onMounted(() => {
  getDataList()
})
</script>

<style lang="scss" scoped>
  .app-container{
    border-top: solid 1px #6fa5e7;
    .topLable{
      margin-bottom: 15px;
      position: relative;
      display: flex;
      justify-content: space-between;
      position: relative;
      color:#fff;
      font-size: 14px;
      .tit{
        font-weight: bold;
        font-size: 16px;
        line-height: 30px;
      }
      .info{
        color:#fff;
        display: flex;
        text-align: center;
        font-size: 12px;
        line-height: 1.5;
        .butItem{
          width: 90px;
          padding: 4px 15px;
          margin: 0 5px;
          border: solid 1px #fff;
          border-radius: 3px;
        }
        .seach{
          margin-left: 5px;
        }
      }
    }
    .content{
      background: #fff;
      padding: 15px;
      border-radius: 5px;
      min-height: 610px;
      .action{
        color:#186bd0 !important;
        cursor: pointer;
      }
      .pageList{
        text-align: right;
        margin: 10px 0;
      }
    }
    .itemList{
      display: flex;
    }
    .add{
      display: block;
      width: 555px;
    }
  }
</style>
