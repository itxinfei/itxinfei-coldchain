<template>
  <div class="app-container">
    <div class="topLable">
      <div class="tit"><span><i class="icon">&#xe610;</i> 仪表管理</span> </div>
      <div class="info">
        <div class="butItem" @click="changeHandel()">+新增</div>
        <el-input class="seach" v-model="listQuery.housename" @input="getList" size="mini" placeholder="请输入仓库名称"></el-input>
      </div>
    </div>
    <div class="content">
      <el-table v-loading="listLoading" :data="list" element-loading-text="Loading" style="width: 100%">
        <el-table-column align="center" label="ID" width="50">
          <template #default="scope"> {{ scope.$index + 1 }} </template>
        </el-table-column>
        <el-table-column label="仪表编号" prop="metercode" />
        <el-table-column label="仪表名称" prop="metername" />
        <el-table-column label="主机名称" prop="hostname" />
        <el-table-column label="库房名称" prop="housename" />
        <el-table-column label="企业名称" prop="companyname" />
        <el-table-column label="温度阈值" align="center" width="100">
          <template #default="scope"> {{ scope.row.mintem }} / {{ scope.row.maxtem }}</template>
        </el-table-column>
        <el-table-column label="湿度阈值" align="center" width="100">
          <template #default="scope"> {{ scope.row.minhum }} / {{ scope.row.maxhum }}</template>
        </el-table-column>
        <el-table-column label="采集间隔" align="center" width="80">
          <template #default="scope"> {{ scope.row.meterinterval }} s</template>
        </el-table-column>
        <el-table-column label="状态" width="50">
          <template #default="scope"> {{ scope.row.meterstatus == 0 ? '停用' : scope.row.meterstatus == 1 ? '启用' : '异常' }} </template>
        </el-table-column>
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
      <el-form :model="form" :rules="rules" ref="formRef" :inline="true"  size="mini">
        <el-form-item style="display: none;">
          <el-input type="hidden" v-model="form.companyname" autocomplete="off"></el-input>
          <el-input type="hidden" v-model="form.housecode" autocomplete="off"></el-input>
          <el-input type="hidden" v-model="form.housename" autocomplete="off"></el-input>
          <el-input type="hidden" v-model="form.hostcode" autocomplete="off"></el-input>
          <el-input type="hidden" v-model="form.hostname" autocomplete="off"></el-input>
        </el-form-item>

        <el-form-item label="仪表名称:" prop="metername" :label-width="formLabelWidth">
          <el-input v-model="form.metername" autocomplete="off" placeholder="请输入仪表名称"></el-input>
        </el-form-item>
        <el-form-item label="仪表编号:" prop="metercode" :label-width="formLabelWidth">
          <el-input v-model="form.metercode" autocomplete="off" placeholder="请输入仪表编号"></el-input>
        </el-form-item>
        <el-form-item label="企业名称:" prop="companyid" size="mini" :label-width="formLabelWidth">
          <el-select v-model="form.companyid" placeholder="请选择企业">
            <el-option v-for="item in companyList" :key="item.id" :label="item.company" :value="item.id" @click="companyChange(item)"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="仓库名称:" prop="houseid" :label-width="formLabelWidth">
          <el-select v-model="form.houseid" placeholder="请选择库房">
            <el-option v-for="item in storehouseList" :key="item.id" :label="item.housename" :value="item.id" @click="houseChange(item)"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="管理主机:" prop="hostid" :label-width="formLabelWidth">
          <el-select v-model="form.hostid" placeholder="请选择管理主机">
            <el-option v-for="item in hostList" :key="item.id" :label="item.hostname" :value="item.id" @click="hostChange(item)"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="仪表状态:" prop="meterstatus" :label-width="formLabelWidth">
          <el-select v-model="form.meterstatus" placeholder="请选择仪表状态">
            <el-option label="在用" value="1"></el-option>
            <el-option label="停用" value="0"></el-option>
            <el-option label="异常" value="2"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="温度上限" prop="maxtem" :label-width="formLabelWidth">
          <el-input v-model="form.maxtem" autocomplete="off" placeholder="请输入"></el-input>
        </el-form-item>
        <el-form-item label="温度下限" prop="mintem" :label-width="formLabelWidth">
          <el-input v-model="form.mintem" autocomplete="off" placeholder="请输入"></el-input>
        </el-form-item>
        <el-form-item label="湿度上限" prop="maxhum" :label-width="formLabelWidth">
          <el-input v-model="form.maxhum" autocomplete="off" placeholder="请输入"></el-input>
        </el-form-item>
        <el-form-item label="湿度下限" prop="minhum" :label-width="formLabelWidth">
          <el-input v-model="form.minhum" autocomplete="off" placeholder="请输入"></el-input>
        </el-form-item>
        <el-form-item label="采集间隔" prop="meterinterval" :label-width="formLabelWidth">
          <el-input v-model="form.meterinterval" autocomplete="off" placeholder="请输入"></el-input>
        </el-form-item>
        <el-form-item label="备注信息" :label-width="formLabelWidth">
          <el-input v-model="form.remarks" autocomplete="off" placeholder="请输入"></el-input>
        </el-form-item>
      </el-form>
      <template #footer class="dialog-footer">
        <el-button size="mini" @click="dialogFormVisible = false">取 消</el-button>
        <el-button size="mini" type="primary" @click="submitHandle">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import type { FormInstance } from 'element-plus'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getMeterList, addMeter, putMeter, delMeter, getCompanyList, getHostList, getStorehouseList } from '@/api/admin'
import { IArticleData } from '@/api/types'

const list = ref<IArticleData[]>([])
const listLoading = ref(true)
const dialogFormVisible = ref(false)
const title = ref('新增仪表')
const total = ref(0)
const sub = ref('')
const companyList = ref<IArticleData[]>([])
const storehouseList = ref<IArticleData[]>([])
const hostList = ref<IArticleData[]>([])
const listQuery = reactive({
  page: 1,
  pagesize: 10,
  housename: ''
})
const getListQuery = reactive({
  page: 1,
  pagesize: 100
})
const initForm = {
  metercode: '',
  metername: '',
  hostid: '',
  hostcode: '',
  hostname: '',
  houseid: '',
  housecode: '',
  housename: '',
  companyid: '',
  companyname: '',
  meterinterval: '',
  meterstatus: '',
  mintem: '',
  maxtem: '',
  minhum: '',
  maxhum: '',
  remarks: ''
}
const form = reactive({ ...initForm })
const formLabelWidth = '120px'
const rules = {
  metercode: [
    { required: true, message: '请输入仪表编号', trigger: 'blur' }
  ],
  metername: [
    { required: true, message: '请输入仪表名', trigger: 'blur' }
  ],
  hostid: [
    { required: true, message: '请选择主机', trigger: 'change' }
  ],
  houseid: [
    { required: true, message: '请选择库房', trigger: 'change' }
  ],
  companyid: [
    { required: true, message: '请选择使用企业', trigger: 'change' }
  ],
  meterstatus: [
    { required: true, message: '请选择仪表状态', trigger: 'change' }
  ],
  mintem: [
    { required: true, message: '请输入温度下限', trigger: 'blur' }
  ],
  maxtem: [
    { required: true, message: '请输入温度上限', trigger: 'blur' }
  ],
  minhum: [
    { required: true, message: '请输入湿度下限', trigger: 'blur' }
  ],
  maxhum: [
    { required: true, message: '请输入湿度上限', trigger: 'blur' }
  ],
  meterinterval: [
    { required: true, message: '请输入采集间隔', trigger: 'blur' }
  ]
}
const formRef = ref<FormInstance>()

onMounted(() => {
  getList()
  getCompanyList()
  getStorehouseList()
  getHostList()
})

function companyChange(data: IArticleData) {
  form.companyname = data.company
}

function houseChange(data: IArticleData) {
  form.housecode = data.housecode
  form.housename = data.housename
}

function hostChange(data: IArticleData) {
  form.hostcode = data.hostcode
  form.hostname = data.hostname
}

async function getCompanyList() {
  const { data } = await getCompanyList(getListQuery)
  companyList.value = data.items
}

async function getStorehouseList() {
  const { data } = await getStorehouseList(getListQuery)
  storehouseList.value = data.items
}

async function getHostList() {
  const { data } = await getHostList(getListQuery)
  hostList.value = data.items
}

async function getList() {
  listLoading.value = true
  const { data } = await getMeterList(listQuery)
  list.value = data.items
  total.value = data.total
  listLoading.value = false
}

function changeHandel(row?: IArticleData) {
  dialogFormVisible.value = true
  if (row) {
    title.value = '修改仪表'
    sub.value = 'put'
    Object.assign(form, initForm, row)
  } else {
    title.value = '新增仪表'
    sub.value = 'add'
    Object.assign(form, initForm)
  }
}

async function submitHandle() {
  await formRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      if (sub.value === 'add') {
        const res = await addMeter(form)
        if (res.status === 200) {
          ElMessage({
            type: 'success',
            message: '添加成功!'
          })
          getList()
        }
      } else {
        const res = await putMeter(form)
        if (res.status === 200) {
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
    await ElMessageBox.confirm('确定要删除该仪表？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    const res = delMeter({ id })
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

<style lang="scss">
  .meterAdd .el-form-item--mini .el-form-item__content{
    width: 150px !important;
  }
</style>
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
          padding: 4px 15px;
          margin: 0 5px;
          border: solid 1px #fff;
          border-radius: 3px;
        }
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
  }
</style>
