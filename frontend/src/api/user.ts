import request from '@/utils/request'

export function getUserList(params: { page: number; size: number; keyword?: string }) {
  return request.get('/api/user/list', { params })
}

export function createUser(data: any) {
  return request.post('/api/user', data)
}

export function updateUser(id: number, data: any) {
  return request.put(`/api/user/${id}`, data)
}

export function deleteUser(id: number) {
  return request.delete(`/api/user/${id}`)
}

export function changePassword(data: { oldPassword: string; newPassword: string }) {
  return request.put('/api/user/password', data)
}
