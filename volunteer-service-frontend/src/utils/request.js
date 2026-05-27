import axios from 'axios'
import { Message } from 'element-ui'
import router from '@/router'

const service = axios.create({
  baseURL: '/api',
  timeout: 10000
})

service.interceptors.request.use(
  config => {
    const token = localStorage.getItem('token')
    if (token) {
      config.headers['Authorization'] = 'Bearer ' + token
    }
    return config
  },
  error => {
    return Promise.reject(error)
  }
)

service.interceptors.response.use(
  response => {
    const res = response.data
    if (res.code !== 200) {
      Message.error(res.message || '请求失败')
      if (res.code === 401) {
        localStorage.removeItem('token')
        localStorage.removeItem('user')
        router.push('/login')
      }
      // 返回一个rejected promise，但不抛出错误到控制台
      return Promise.reject({ message: res.message, showError: false })
    }
    return res
  },
  error => {
    // 只在特定情况下显示错误消息
    if (error.response) {
      if (error.response.status === 401) {
        // 401错误：未登录或token过期
        const currentPath = router.currentRoute.path
        // 只有在需要登录的页面才提示
        if (currentPath.startsWith('/user') || currentPath.startsWith('/admin')) {
          Message.error('登录已过期，请重新登录')
          localStorage.removeItem('token')
          localStorage.removeItem('user')
          router.push('/login')
        }
      } else if (error.response.status === 500) {
        // 500错误：服务器错误
        Message.error('服务器错误，请稍后重试')
      }
    } else if (error.request) {
      // 请求已发出但没有收到响应
      Message.error('网络连接失败，请检查网络')
    }
    // 返回一个rejected promise，但不抛出错误到控制台
    return Promise.reject({ message: error.message, showError: false })
  }
)

export default service
