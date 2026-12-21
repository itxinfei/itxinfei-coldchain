<template>
  <div class="app-container">
    <div class="topLable">
      <div class="tit"><span><i class="icon">&#xe610;</i> 仓储报警记录</span> </div>
      <div class="info">
        <div class="butItem">
          <span class="label">编号</span>
          <el-input v-model="listQuery.number" @input="setNumber" size="mini" placeholder="请输入编号"></el-input>
        </div>
      </div>
    </div>
    <div class="content">
      <el-table v-loading="listLoading" :data="list" element-loading-text="Loading" style="width: 100%">
        <el-table-column align="center" label="编号" width="80">
          <template #default="scope"> {{ scope.row.number }} </template>
        </el-table-column>
        <el-table-column label="企业名称" prop="company" />
        <el-table-column label="管理主机号" prop="hostCode" />
        <el-table-column label="仪表名称" prop="meterName" />
        <el-table-column label="温度" align="center" prop="tem" width="80" />
        <el-table-column label="湿度" align="center" prop="hum" width="80"/>
        <el-table-column label="采集日期" align="center" width="210">
          <template #default="scope"> {{ parseTime(scope.row.time) }}</template>
        </el-table-column>
        <el-table-column label="操作" prop="" align="center" width="160">
          <template #default="scope">
            <span class="action" @click="changeHandel(scope.row, 'tem')"> 温度曲线图 </span>
            <span class="action" @click="changeHandel(scope.row, 'hum')"> 湿度曲线图 </span>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination
        class="pageList"
        background
        layout="prev, pager, next"
        @current-change="handleCurrentChange"
        :total="Number(total)">
      </el-pagination>
    </div>
    <el-dialog class="meterAdd" :title="title" v-model="dialogFormVisible">
      <LineChart width="100%" :data="dataItem" />
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { getWarningList } from '@/api/log'
import { IArticleData } from '@/api/types'
import LineChart from '@/components/Charts/LineChart.vue'

const list = ref<IArticleData[]>([])
const listLoading = ref(true)
const dialogFormVisible = ref(false)
const total = ref(0)
const dataItem = ref({
  name: '温度',
  xAxis: [] as string[],
  data: [] as number[]
})
const title = ref('温度曲线')
const listQuery = reactive({
  page: 1,
  pagesize: 10,
  number: '',
  stTime: '',
  endTime: ''
})

onMounted(() => {
  getList()
})

function parseTime(timestamp: string) {
  const date = new Date(timestamp)
  return `${date.getFullYear()}-${date.getMonth() + 1}-${date.getDate()} ${date.getHours()}:${date.getMinutes()}:${date.getSeconds()}`
}

async function getList() {
  listLoading.value = true
  const { data } = await getWarningList(listQuery)
  list.value = data.items
  total.value = data.total
  listLoading.value = false
}

function handleCurrentChange(page: number) {
  listQuery.page = page
  getList()
}

function setNumber() {
  listQuery.page = 1
  listQuery.pagesize = 10
  getList()
}

function setStTime(time: string) {
  if (listQuery.endTime && time > listQuery.endTime) {
    listQuery.stTime = listQuery.endTime
  }
  if (listQuery.endTime) {
    listQuery.page = 1
    listQuery.pagesize = 10
    getList()
  }
}

function setEndTime(time: string) {
  if (listQuery.stTime && time < listQuery.stTime) {
    listQuery.endTime = listQuery.stTime
  }
  if (listQuery.stTime) {
    listQuery.page = 1
    listQuery.pagesize = 10
    getList()
  }
}

function changeHandel(row: IArticleData, type: string) {
  dialogFormVisible.value = true
  if (type === 'tem') {
    title.value = '温度曲线'
    dataItem.value = {
      name: '温度',
      xAxis: ['13:00', '13:05', '13:10', '13:15', '13:20', '13:25', '13:30', '13:35', '13:40', '13:45', '13:50', '13:55'],
      data: [12, 11, 12, 15, 12, 16, 12, 22, 18, 19, 13, 15]
    }
  } else {
    title.value = '湿度曲线'
    dataItem.value = {
      name: '湿度',
      xAxis: ['13:00', '13:05', '13:10', '13:15', '13:20', '13:25', '13:30', '13:35', '13:40', '13:45', '13:50', '13:55'],
      data: [120, 110, 125, 145, 122, 165, 122, 220, 182, 191, 134, 150]
    }
  }
}
</script>

<style lang="scss" scoped>
  .el-input--mini{
    width: 150px !important;
    margin-right: 0 !important;
  }
  .el-date-editor.el-input, .el-date-editor.el-input__inner{
    width: 135px !important;
  }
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
        .label{
          display: inline-block;
          padding: 0 10px;
          margin: 5px;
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
  }
</style>
