// 导入axios库用于发送HTTP请求
import axios from 'axios'

// 创建axios实例并配置基本参数
const request = axios.create({
  // API请求的基础地址
  baseURL: 'http://localhost:8080/api',
  // 请求超时时间（毫秒）
  timeout: 5000
})

// 请求拦截器：在发送请求前进行处理
request.interceptors.request.use(
  config => {
    // 从本地存储中获取token
    const token = localStorage.getItem('token')
    // 如果token存在，将其添加到请求头中
    if (token) {
      config.headers.Authorization = `Bearer ${token}`
    }
    // 返回配置好的请求对象
    return config
  },
  // 请求错误处理
  error => {
    return Promise.reject(error)
  }
)

// 响应拦截器：在收到响应后进行处理
request.interceptors.response.use(
  response => {
    // 在控制台打印响应数据用于调试
    console.log('响应:', response.data)
    // 只返回响应数据中的data部分，简化数据访问
    return response.data
  },
  // 响应错误处理
  error => {
    // 在控制台打印错误信息
    console.error('请求错误:', error.response?.data || error.message)
    // 拒绝Promise，让调用者可以捕获错误
    return Promise.reject(error)
  }
)

// 导出配置好的axios实例供整个应用使用
export default request