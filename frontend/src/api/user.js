import axios from 'axios'

// 创建axios实例
const api = axios.create({
  baseURL: process.env.VUE_APP_API_URL || '/api',
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json'
  }
})

// 用户登录
export function login(username, password) {
  return api.post('/user/login', { username, password })
}

// 用户注册
export function register(username, password) {
  return api.post('/user/register', { username, password })
}

// 获取用户信息
export function getUserInfo(id) {
  return api.get(`/user/${id}`)
}

// 更新用户信息
export function updateUserInfo(id, data) {
  return api.put(`/user/${id}`, data)
}
