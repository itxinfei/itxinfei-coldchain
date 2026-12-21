<template>
  <div class="app-container">
    <div class="topLable">
      <div class="tit"><span><i class="icon">&#xe610;</i> 企业管理</span> </div>
      <div class="info">
        <div class="butItem" @click="changeHandel()">+新增</div>
        <el-input class="seach" v-model="listQuery.company" @input="getList" size="mini" placeholder="请输入企业名称"></el-input>
      </div>
    </div>
    <div class="content">
      <el-table v-loading="listLoading" :data="list" element-loading-text="Loading" style="width: 100%">
        <el-table-column align="center" label="序号" width="50">
          <template #default="scope"> {{ scope.$index + 1 }} </template>
        </el-table-column>
        <el-table-column label="企业全称" align="center" prop="company" />
        <el-table-column label="企业简称" align="center" prop="abbreviation" />
        <el-table-column label="质量管理员" align="center" prop="managementName">
          <template #default="scope">
            {{ scope.row.managementname ? scope.row.managementname : '--' }}
          </template>
        </el-table-column>
        <el-table-column label="联系电话" align="center"  prop="temInterval">
          <template #default="scope">
            {{ scope.row.managementphone ? scope.row.managementphone : '--' }}
          </template>
        </el-table-column>
        <el-table-column label="操作" prop="" align="center" width="180px">
          <template #default="scope">
            <span class="action" > <router-link :to="{ path: '/admin/storehouse' }"> 库房 </router-link> </span>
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
      <el-form :model="form" :inline="false" :rules="rules" ref="formRef"  size="mini">
        <div class="itemList">
          <el-form-item label="企业名称" size="mini" prop="company" :label-width="formLabelWidth">
            <el-input v-model="form.company" autocomplete="off" placeholder="请输入"></el-input>
          </el-form-item>
          <el-form-item label="企业简称" size="mini" prop="abbreviation" :label-width="formLabelWidth">
            <el-input v-model="form.abbreviation" autocomplete="off" placeholder="请输入"></el-input>
          </el-form-item>
        </div>
        <div class="itemList add">
          <el-form-item label="地址" size="mini" prop="companyaddress"  :label-width="formLabelWidth">
            <el-input type="textarea" v-model="form.companyaddress" autocomplete="off" placeholder="请输入"></el-input>
          </el-form-item>
        </div>
        <div class="itemList">
          <el-form-item label="企业类型" size="mini" prop="companytype" :label-width="formLabelWidth">
            <el-input v-model="form.companytype" autocomplete="off" placeholder="请输入"></el-input>
          </el-form-item>
          <el-form-item label="公司电话" size="mini" prop="companyphone" :label-width="formLabelWidth">
            <el-input v-model="form.companyphone" autocomplete="off" placeholder="请输入"></el-input>
          </el-form-item>
        </div>
        <div class="itemList">
          <el-form-item label="质管人员" size="mini" :label-width="formLabelWidth">
            <el-input v-model="form.managementname" autocomplete="off" placeholder="请输入"></el-input>
          </el-form-item>
          <el-form-item label="质管人电话" size="mini" :label-width="formLabelWidth">
            <el-input v-model="form.managementphone" autocomplete="off" placeholder="请输入"></el-input>
          </el-form-item>
        </div>
        <div class="itemList">
          <el-form-item label="公司负责人" size="mini" :label-width="formLabelWidth">
            <el-input v-model="form.leader" autocomplete="off" placeholder="请输入"></el-input>
          </el-form-item>
          <el-form-item label="负责人电话" size="mini" :label-width="formLabelWidth">
            <el-input v-model="form.leaderphone" autocomplete="off" placeholder="请输入"></el-input>
          </el-form-item>
        </div>
        <div class="itemList">
          <el-form-item label="备注信息" size="mini" :label-width="formLabelWidth">
            <el-input v-model="form.message" autocomplete="off" placeholder="请输入"></el-input>
          </el-form-item>
          <el-form-item label="网址" size="mini" :label-width="formLabelWidth">
            <el-input v-model="form.webaddress" autocomplete="off" placeholder="请输入"></el-input>
          </el-form-item>
        </div>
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
import { ElMessage } from 'element-plus'
import { getCompanyList, addCompany, putCompany, delCompany } from '@/api/admin'
import { IArticleData } from '@/api/types'

const list = ref<IArticleData[]>([])
const listLoading = ref(true)
const dialogFormVisible = ref(false)
const title = ref('新增企业')
const total = ref(0)
const sub = ref('')
const listQuery = reactive({
  company: '',
  page: 1,
  pagesize: 10
})
const initForm = {
  company: '',
  abbreviation: '',
  companyaddress: '',
  companyphone: '',
  managementname: '',
  managementphone: '',
  companytype: '',
  leader: '',
  leaderphone: '',
  message: '',
  webaddress: ''
}
const form = reactive({ ...initForm })
const rules = {
  company: [
    { required: true, message: '请输入企业名称', trigger: 'blur' }
  ],
  abbreviation: [
    { required: true, message: '请输入企业简称', trigger: 'blur' }
  ]
}
const formLabelWidth = '120px'
const formRef = ref<FormInstance>()

onMounted(() => {
  getList()
})

async function getList() {
  listLoading.value = true
  const { data } = await getCompanyList(listQuery)
  list.value = data.items
  total.value = data.total
  listLoading.value = false
}

function changeHandel(row?: IArticleData) {
  dialogFormVisible.value = true
  if (row) {
    title.value = '修改企业'
    sub.value = 'put'
    Object.assign(form, initForm, row)
  } else {
    title.value = '新增企业'
    sub.value = 'add'
    Object.assign(form, initForm)
  }
}

async function submitHandle() {
  await formRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      if (sub.value == 'add') {
        const res = await addCompany(form)
        if (res.status === 200) {
          ElMessage({
            type: 'success',
            message: '添加成功!'
          })
          getList()
        }
      } else if (sub.value === 'put') {
        const res = await putCompany(form)
        if (res && res.status === 200) {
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
  const res = await delCompany({ id })
  if (res.hasOwnProperty('status')) {
    if (res.status == 200) {
      ElMessage({
        type: 'success',
        message: '删除成功!'
      })
      getList()
    }
  }
}

function handleCurrentChange(page: number) {
  listQuery.page = page
  getList()
}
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
