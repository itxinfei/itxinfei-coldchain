import { ref } from 'vue'
import { defineStore } from 'pinia'
import { login as loginApi, logout as logoutApi, getUserInfo as getUserInfoApi } from '@/api/users'
import { getToken, setToken, removeToken } from '@/utils/cookies'

export const useUserStore = defineStore('user', () => {
  const token = ref(getToken() || '')
  const username = ref('')
  const phone = ref('')
  const fullname = ref('')
  const company = ref('')
  const avatar = ref('')
  const logintime = ref('')

  async function login(userInfo: { username: string; password: string }) {
    const u = userInfo.username.trim()
    const { data } = await loginApi({ username: u, password: userInfo.password })
    setToken(data.token)
    token.value = data.token
  }

  function resetToken() {
    removeToken()
    token.value = ''
  }

  async function getUserInfo() {
    if (token.value === '') {
      throw Error('GetUserInfo: token is undefined!')
    }
    const { data } = await getUserInfoApi({})
    if (!data) {
      throw Error('Verification failed, please Login again.')
    }
    company.value = data.company
    username.value = data.username
    avatar.value = data.avatar
    logintime.value = data.logintime
    phone.value = data.phone
    fullname.value = data.fullname
  }

  async function logout() {
    if (token.value === '') {
      throw Error('LogOut: token is undefined!')
    }
    await logoutApi()
    removeToken()
    token.value = ''
    username.value = ''
  }

  return { token, username, phone, fullname, company, avatar, logintime, login, resetToken, getUserInfo, logout }
})
