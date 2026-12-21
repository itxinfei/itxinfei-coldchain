<template>
  <div class="app-container">
    <div class="topLable">
      <div class="tit"><span><i class="icon">&#xe610;</i> 报警配置</span> </div>
      <div class="info">
        <div class="butItem" @click="changeHandel()">+新增</div>
        <el-input class="seach" v-model="listQuery.username" @input="getList" size="mini" placeholder="请输入编号查询"></el-input>
      </div>
    </div>
    <div class="content">
      <el-table v-loading="listLoading" :data="list" align="center" element-loading-text="Loading" style="width: 100%">
        <el-table-column label="人员姓名" prop="username" align="center" />
        <el-table-column label="人员电话" prop="userphone" align="center" />
        <el-table-column label="监控主机" prop="hostname" align="center" />
        <el-table-column label="操作" prop="" align="center">
          <template #default="scope">
            <span class="action" @click="changeHandel(scope.row)"> 修改 </span>
            <span class="action" @click="delHandel(scope.row.id)"> 删除 </span>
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
      <el-form :model="formData" :rules="rules" ref="formDataRef" :inline="true"  size="mini">
        <el-form-item style="display: none;">
          <el-input type="hidden" v-model="formData.hostcode" autocomplete="off"></el-input>
          <el-input type="hidden" v-model="formData.hostname" autocomplete="off"></el-input>
        </el-form-item>

        <el-form-item label="人员姓名" :label-width="formLabelWidth" prop="username">
          <el-input v-model="formData.username" autocomplete="off" placeholder="请输入姓名"></el-input>
        </el-form-item>
        <el-form-item label="手机号" :label-width="formLabelWidth" prop="userphone">
          <el-input v-model="formData.userphone" autocomplete="off" placeholder="请输入手机号"></el-input>
        </el-form-item>
        <el-form-item label="监控类型" :label-width="formLabelWidth">
          <el-radio-group v-model="formData.monitorstate">
            <el-radio label="0">温湿度</el-radio>
            <el-radio label="1">温度</el-radio>
            <el-radio label="2">湿度</el-radio>
          </el-radio-group>
        </el-form-item>

        <el-form-item label="预警主机:" prop="hostid" :label-width="formLabelWidth">
          <el-select v-model="formData.hostid" placeholder="请选择预警的主机">
            <el-option v-for="item in hostList" :key="item.id" :label="item.hostname" :value="item.id" @click="hostChange(item)"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取 消</el-button>
        <el-button type="primary" @click="submitHandle">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import type { FormInstance } from 'element-plus'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getWarningsetList, addWarningset, putWarningset, delWarningset } from '@/api/warning'
import { getHostList } from '@/api/admin'
import { IArticleData } from '@/api/types'

const list = ref<IArticleData[]>([])
const listLoading = ref(true)
const dialogFormVisible = ref(false)
const title = ref('新增报警配置人员')
const total = ref(0)
const sub = ref('')
const hostList = ref<IArticleData[]>([])
const listQuery = reactive({
  page: 1,
  pagesize: 10,
  username: ''
})
const initForm = {
  username: '',
  userphone: '',
  monitorstate: '0',
  hostid: '',
  hostcode: '',
  hostname: ''
}
const rules = {
  username: [
    { required: true, message: '请输入活动名称', trigger: 'blur' }
  ],
  userphone: [
    { required: true, message: '请输入正确的手机号', trigger: 'blur' },
    { min: 11, max: 11, message: '请输入11位手机号', trigger: 'blur' }
  ]
}
const formData = reactive({ ...initForm })
const formLabelWidth = '120px'
const formDataRef = ref<FormInstance>()

onMounted(() => {
  getList()
  getHostList()
})

async function getList() {
  listLoading.value = true
  const { data } = await getWarningsetList(listQuery)
  list.value = data.items
  total.value = data.total
  listLoading.value = false
}

async function getHostList() {
  const { data } = await getHostList(listQuery)
  hostList.value = data.items
}

function hostChange(data: IArticleData) {
  formData.hostcode = data.hostcode
  formData.hostname = data.hostname
}

function changeHandel(row?: IArticleData) {
  dialogFormVisible.value = true
  if (row) {
    title.value = '修改报警配置人员'
    sub.value = 'put'
    Object.assign(formData, initForm, row)
  } else {
    title.value = '新增报警配置人员'
    sub.value = 'add'
    Object.assign(formData, initForm)
  }
}

async function submitHandle() {
  await formDataRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      if (sub.value === 'add') {
        const { data } = await addWarningset(formData)
        if (data) {
          ElMessage({
            type: 'success',
            message: '添加成功!'
          })
          getList()
        }
      } else {
        const { data } = await putWarningset(formData)
        if (data) {
          ElMessage({
            type: 'success',
            message: '修改成功!'
          })
          getList()
        }
      }
      dialogFormVisible.value = false
    }
  })
}

async function delHandel(id: number) {
  try {
    await ElMessageBox.confirm('确定要删除该配置人员？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    const res = delWarningset({ id })
    if (res) {
      ElMessage({
        type: 'success',
        message: '删除成功!'
      })
      getList()
    }
  } catch {
    ElMessage({
      type: 'info',
      message: '已取消删除'
    })
  }
}

function handleCurrentChange(page: number) {
  listQuery.page = page
  getList()
}
</script>

<style lang="scss" scoped>
  .el-input{
    width: 200px !important;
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
        .butItem{
          display: inline-block;
          padding: 4px 15px;
          margin: 0 5px;
          border: solid 1px #fff;
          border-radius: 3px;
          width: 90px;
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
