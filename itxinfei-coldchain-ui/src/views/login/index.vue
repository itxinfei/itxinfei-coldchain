<template>
  <div class="login-container">
    <el-form
      ref="loginFormRef"
      :model="loginForm"
      :rules="loginRules"
      class="login-form"
      autocomplete="on"
      label-position="left"
    >
      <div class="title-container">
        <div class="title">
          <img class="log" src="./../../assets/logo.png" alt="">冷链监控系统
        </div>
      </div>
      <div class="logForm">
        <el-form-item prop="username">
          <span class="svg-container">
            <svg-icon name="user" />
          </span>
          <el-input
            ref="usernameRef"
            v-model="loginForm.username"
            name="username"
            type="text"
            placeholder="请输入用户名"
          />
        </el-form-item>

        <el-form-item prop="password">
          <span class="svg-container">
            <svg-icon name="password" />
          </span>
          <el-input
            :key="passwordType"
            ref="passwordRef"
            v-model="loginForm.password"
            :type="passwordType"
            placeholder="请输入密码"
            name="password"
            autocomplete="on"
            @keyup.enter="handleLogin"
          />
          <span
            class="show-pwd"
            @click="showPwd"
          >
            <svg-icon :name="passwordType === 'password' ? 'eye-off' : 'eye-on'" />
          </span>
        </el-form-item>

        <el-button
          :loading="loading"
          type="primary"
          style="width:100%; margin-bottom:30px;"
          @click.prevent="handleLogin"
        >
          登录
        </el-button>
      </div>
    </el-form>
  </div>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import type { FormInstance, InputInstance } from 'element-plus'
import { useUserStore } from '@/store/modules/user'
import { isValidUsername } from '@/utils/validate'

const userStore = useUserStore()
const route = useRoute()
const router = useRouter()

const loginFormRef = ref<FormInstance>()
const usernameRef = ref<InputInstance>()
const passwordRef = ref<InputInstance>()

const validateUsername = (rule: unknown, value: string, callback: (error?: Error) => void) => {
  if (!isValidUsername(value)) {
    callback(new Error('Please enter the correct user name'))
  } else {
    callback()
  }
}

const validatePassword = (rule: unknown, value: string, callback: (error?: Error) => void) => {
  if (value.length < 5) {
    callback(new Error('The password can not be less than 5 digits'))
  } else {
    callback()
  }
}

const loginForm = reactive({
  username: 'admin',
  password: 'admin123'
})

const loginRules = {
  username: [{ validator: validateUsername, trigger: 'blur' }],
  password: [{ validator: validatePassword, trigger: 'blur' }]
}

const passwordType = ref('password')
const loading = ref(false)
const redirect = ref<string>()
const otherQuery = ref<Record<string, string>>({})

watch(() => route, (route) => {
  const query = route.query as Record<string, string>
  if (query) {
    redirect.value = query.redirect
    otherQuery.value = getOtherQuery(query)
  }
}, { immediate: true })

onMounted(() => {
  if (loginForm.username === '') {
    usernameRef.value?.focus()
  } else if (loginForm.password === '') {
    passwordRef.value?.focus()
  }
})

function showPwd() {
  if (passwordType.value === 'password') {
    passwordType.value = ''
  } else {
    passwordType.value = 'password'
  }
  passwordRef.value?.focus()
}

async function handleLogin() {
  await loginFormRef.value?.validate(async (valid: boolean) => {
    if (valid) {
      loading.value = true
      await userStore.login(loginForm)
      router.push({
        path: redirect.value || '/',
        query: otherQuery.value
      })
    } else {
      return false
    }
  })
}

function getOtherQuery(query: Record<string, string>) {
  return Object.keys(query).reduce((acc, cur) => {
    if (cur !== 'redirect') {
      acc[cur] = query[cur]
    }
    return acc
  }, {} as Record<string, string>)
}
</script>

<style lang="scss">
@supports (-webkit-mask: none) and (not (cater-color: $loginCursorColor)) {
  .login-container .el-input {
    input { color: $loginCursorColor; }
    input::first-line { color: $lightGray; }
  }
}

.login-container {
  .el-input {
    display: inline-block;
    height: 47px;
    width: 85%;

    input {
      height: 47px;
      background: transparent;
      border: 0px;
      border-radius: 0px;
      padding: 12px 5px 12px 15px;
      color: $lightGray;
      &:-webkit-autofill {
        box-shadow: 0 0 0px 1000px #fff inset !important;
        -webkit-text-fill-color: #333 !important;
      }
    }
  }

  .el-form-item {
    border: 1px solid #d9d9d9;
    background: rgba(0, 0, 0, 0);
    border-radius: 5px;
    color: #999;
  }
}
</style>

<style lang="scss" scoped>
.login-container {
  height: 100%;
  width: 100%;
  overflow: hidden;
  background: #fff url('./../../assets/logBg.png') top center no-repeat;
  background-size: contain;
  .logForm{
    background: #fff;
    border-radius: 5px;
    padding:50px 20px;
    box-shadow: 0 0 5px #ccc;
  }
  .login-form {
    position: relative;
    width: 450px;
    max-width: 100%;
    padding: 20vh 35px 30px;
    margin: 0 auto;
    overflow: hidden;
  }

  .tips {
    font-size: 14px;
    color: #fff;
    margin-bottom: 10px;

    span {
      &:first-of-type {
        margin-right: 16px;
      }
    }
  }

  .svg-container {
    padding: 6px 5px 6px 15px;
    color: $darkGray;
    vertical-align: middle;
    width: 30px;
    display: inline-block;
  }

  .title-container {
    position: relative;
    .title {
      font-size: 26px;
      color: #fff;
      margin: 0px auto 40px auto;
      text-align: center;
      .log{
        position: relative;
        top: 6px;
        display: inline-block;
        margin-right: 15px;
      }
    }
  }
  .show-pwd {
    position: absolute;
    right: 10px;
    top: 7px;
    font-size: 16px;
    color: $darkGray;
    cursor: pointer;
    user-select: none;
  }
}
</style>
