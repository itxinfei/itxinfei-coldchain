<template>
  <el-dialog
    :title="!dataForm.id ? '新增' : '修改'"
    :close-on-click-modal="false"
    v-model="visible">
    <el-form :model="dataForm" :rules="dataRule" ref="dataFormRef" @keyup.enter="dataFormSubmit()" label-width="100px">
      <el-form-item label="bean名称" prop="beanName">
        <el-input v-model="dataForm.beanName" placeholder="spring bean名称, 如: testTask"></el-input>
      </el-form-item>
      <el-form-item label="方法名称" prop="methodName">
        <el-input v-model="dataForm.methodName" placeholder="方法名称"></el-input>
      </el-form-item>
      <el-form-item label="参数" prop="params">
        <el-input v-model="dataForm.params" placeholder="参数"></el-input>
      </el-form-item>
      <el-form-item label="cron表达式" prop="cronExpression">
        <el-input v-model="dataForm.cronExpression" placeholder="如: 0 0 12 * * ?"></el-input>
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input v-model="dataForm.remark" placeholder="备注"></el-input>
      </el-form-item>
    </el-form>
    <template #footer class="dialog-footer">
      <el-button @click="visible = false">取消</el-button>
      <el-button type="primary" @click="dataFormSubmit()">确定</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { getJob, saveJob } from '@/api/admin'

const emit = defineEmits<{
  (e: 'refreshDataList'): void
}>()

const visible = ref(false)
const dataFormRef = ref()
const dataForm = reactive({
  id: 0,
  beanName: '',
  methodName: '',
  params: '',
  cronExpression: '',
  remark: '',
  status: 0
})
const dataRule = {
  beanName: [
    { required: true, message: '用户名不能为空', trigger: 'blur' }
  ],
  methodName: [
    { required: true, message: '方法名称不能为空', trigger: 'blur' }
  ],
  cronExpression: [
    { required: true, message: 'cron表达式不能为空', trigger: 'blur' }
  ]
}

function init(id: number) {
  dataForm.id = id || 0
  visible.value = true
  dataFormRef.value?.resetFields()
  if (dataForm.id) {
    getJob(dataForm.id).then((res) => {
      if (res && res.data.code === 0) {
        dataForm.beanName = res.data.schedule.beanName
        dataForm.methodName = res.data.schedule.methodName
        dataForm.params = res.data.schedule.params
        dataForm.cronExpression = res.data.schedule.cronExpression
        dataForm.remark = res.data.schedule.remark
        dataForm.status = res.data.schedule.status
      }
    })
  }
}

function dataFormSubmit() {
  dataFormRef.value?.validate((valid: boolean) => {
    if (valid) {
      const params = {
        jobId: dataForm.id || undefined,
        beanName: dataForm.beanName,
        methodName: dataForm.methodName,
        params: dataForm.params,
        cronExpression: dataForm.cronExpression,
        remark: dataForm.remark,
        status: !dataForm.id ? undefined : dataForm.status
      }
      saveJob(params).then((res) => {
        if (res && res.data.code === 0) {
          ElMessage({
            message: '操作成功',
            type: 'success',
            duration: 1500,
            onClose: () => {
              visible.value = false
              emit('refreshDataList')
            }
          })
        } else {
          ElMessage.error(res.data.msg)
        }
      })
    }
  })
}

defineExpose({ init })
</script>
