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

// 根据ID获取用户信息
export function getUserById(id) {
  return api.get(`/user/${id}`)
}

// 更新用户信息
export function updateUser(user) {
  return api.put('/user', user)
}
