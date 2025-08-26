import axios from 'axios'

// 创建 axios 实例
const api = axios.create({
  baseURL: 'http://localhost:9090', // 后端服务地址
  timeout: 5000
})

// 登录 API
export const login = (role, credentials) => {
  return api.post(`/api/auth/login`, {
    role,
    ...credentials
  })
}

export default api