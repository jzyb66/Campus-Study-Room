import axios from 'axios'
import { ElMessage } from 'element-plus'

const request = axios.create({
  baseURL: '/api', // 这里配合刚才的 Vite 代理
  timeout: 10000
})

// 请求拦截器：把 Token 和 Sub 塞进请求头里
request.interceptors.request.use(config => {
    const token = localStorage.getItem('token')
    const role = localStorage.getItem('role') || 'admin' // 把刚才存的身份取出来
  
    if (token) {
      config.headers['token'] = token 
      config.headers['sub'] = role // 👈 极其关键：满足后端拦截器的胃口！
    }
    return config
  })

// 响应拦截器：统一拦截后端的报错信息
request.interceptors.response.use(
  response => {
    let res = response.data
    // 假设你后端的成功状态码是 200 或者 0（根据实际情况看）
    if (res.code === 200 || res.code === 0) {
      return res
    } else {
      ElMessage.error(res.msg || '请求失败，账号或密码错误')
      return Promise.reject(res.msg)
    }
  },
  error => {
    ElMessage.error('网络连接异常，请检查后端是否跑在 8888 端口！')
    return Promise.reject(error)
  }
)

export default request