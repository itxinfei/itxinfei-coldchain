<template>
  <div class="app-container">
    <div class="topLable">
      <div class="tit"><span><i class="icon">&#xe610;</i> 实时报警</span> </div>
      <div class="info">
        <div class="butItem">
          <span class="label">设备编号</span>
          <el-input v-model="listQuery.metercode" @input="setNumber" size="mini" placeholder="请输入查询编号"></el-input>
        </div>
      </div>
    </div>
    <div class="content">
      <el-table v-loading="listLoading" :data="list" element-loading-text="Loading" style="width: 100%">
        <el-table-column label="仪表编号" prop="metercode"  width="120" />
        <el-table-column label="仪表名称" prop="metername"  width="120" />
        <el-table-column label="管理主机号" prop="hostcode"  width="120" />
        <el-table-column label="仓库名称" prop="housename"  width="120" />
        <el-table-column label="企业名称" prop="companyname" width="100" align="center" />

        <el-table-column label="采集日期"  width="150">
          <template #default="scope"> {{ scope.row.curtime }} </template>
        </el-table-column>
        <el-table-column label="温度" prop="tem">
          <template #default="scope" align="center">
            <span class="red" v-if="scope.row.temalert == 1">{{ scope.row.tem }} ℃</span>
            <span class="green" v-if="scope.row.temalert == 0">{{ scope.row.tem }} ℃</span>
            <span class="red" v-if="scope.row.temalert == -1">{{ scope.row.tem }} ℃</span>
          </template>
        </el-table-column>
        <el-table-column label="温度阈值" width="80">
          <template #default="scope"> {{ scope.row.mintem }} / {{ scope.row.maxtem }}</template>
        </el-table-column>
        <el-table-column label="温度级别" prop="temState"  align="center">
          <template #default="scope" align="center">
            <span class="red" v-if="scope.row.temalert == 1">高温报警</span>
            <span class="green" v-if="scope.row.temalert == 0">正常</span>
            <span class="red" v-if="scope.row.temalert == -1">低温报警</span>
          </template>
        </el-table-column>
        <el-table-column label="湿度" prop="hum"  align="center">
          <template #default="scope" align="center">
            <span class="red" v-if="scope.row.humalert == 1">{{ scope.row.hum }} %</span>
            <span class="green" v-if="scope.row.humalert == 0">{{ scope.row.hum }} %</span>
            <span class="red" v-if="scope.row.humalert == -1">{{ scope.row.hum }} %</span>
          </template>
        </el-table-column>
        <el-table-column label="湿度阈值" align="center" width="80">
          <template #default="scope"> {{ scope.row.minhum }} / {{ scope.row.maxhum }}</template>
        </el-table-column>
        <el-table-column label="湿度级别" prop="humState">
          <template #default="scope" align="center">
            <span class="red" v-if="scope.row.humalert == 1">高湿报警</span>
            <span class="green" v-if="scope.row.humalert == 0">正常</span>
            <span class="red" v-if="scope.row.humalert == -1">低湿报警</span>
          </template>
        </el-table-column>
        <el-table-column label="设备状态" width="80" align="center">
          <template #default="scope"> {{ scope.row.state == 0 ? '停用' : scope.row.state == 1 ? '启用' : '异常' }} </template>
        </el-table-column>
        <el-table-column label="操作" prop="" align="center"  width="180">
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
import { getWarningRealTimeList, getTemHumchart } from '@/api/warning'
import { IArticleData } from '@/api/types'
import LineChart from '@/components/Charts/LineChart.vue'

const list = ref<IArticleData[]>([])
const listLoading = ref(true)
const dialogFormVisible = ref(false)
const title = ref('温度曲线')
const total = ref(0)
const dataItem = ref({
  name: '温度',
  xAxis: [] as string[],
  data: [] as number[]
})
const listQuery = reactive({
  page: 1,
  pagesize: 10,
  nextpage: '',
  stTime: '',
  endTime: '',
  metercode: ''
})

onMounted(() => {
  getList()
})

async function getList() {
  listLoading.value = true
  const { data } = await getWarningRealTimeList(listQuery)
  list.value = data.items
  total.value = data.total
  listLoading.value = false
}

async function changeHandel(row: IArticleData, type: string) {
  dialogFormVisible.value = true
  listQuery.metercode = row.metercode
  listQuery.page = 1
  listQuery.pagesize = 10
  const { data } = await getTemHumchart(listQuery)

  if (type === 'tem') {
    title.value = '温度曲线'
    dataItem.value = {
      name: '温度',
      xAxis: data.xAxis,
      data: data.tem
    }
  } else {
    title.value = '湿度曲线'
    dataItem.value = {
      name: '湿度',
      xAxis: data.xAxis,
      data: data.hum
    }
  }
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
</script>

<style lang="scss" scoped>
  .el-input--mini{
    width: 180px !important;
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
        .butItem{
          margin-left: 10px;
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
      .red{
        color: red;
      }
      .green{
        color:green;
      }
      .pageList{
        text-align: right;
        margin: 10px 0;
      }
    }
  }
</style>
