import axios from 'axios'
import { ElMessage } from 'element-plus'
import { getToken, removeToken } from '@/utils/cookies'

const service = axios.create({
  baseURL: 'http://localhost:8080/cold/',
  withCredentials: true,
  timeout: 5000
})

// Request interceptors
service.interceptors.request.use(
  (config) => {
    const token = getToken()
    if (token) {
      config.headers['token'] = token
    }
    return config
  },
  (error) => {
    Promise.reject(error)
  }
)

// Response interceptors
service.interceptors.response.use(
  (response) => {
    const res = response.data
    if (res.hasOwnProperty('code')) {
      if (res.code == 401) {
        ElMessage.error(res.msg)
        removeToken()
      }
    }
    return response
  },
  (error) => {
    ElMessage({
      message: error.message,
      type: 'error',
      duration: 5 * 1000
    })
    return Promise.reject(error)
  }
)

export default service
