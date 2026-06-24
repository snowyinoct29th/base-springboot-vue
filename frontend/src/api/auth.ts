import request from '@/utils/request'

export function login(data: { username: string; password: string }) {
  return request.post('/api/auth/login', data)
}

export function register(data: { username: string; password: string; nickname?: string }) {
  return request.post('/api/auth/register', data)
}

export function logout() {
  return request.post('/api/auth/logout')
}

export function getUserInfo() {
  return request.get('/api/user/info')
}

export function getUserMenus() {
  return request.get('/api/menu/user')
}
