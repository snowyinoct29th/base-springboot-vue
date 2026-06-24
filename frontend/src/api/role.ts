import request from '@/utils/request'

export function getRoleList(params: { page: number; size: number }) {
  return request.get('/api/role/list', { params })
}

export function getAllRoles() {
  return request.get('/api/role/all')
}

export function createRole(data: any) {
  return request.post('/api/role', data)
}

export function updateRole(id: number, data: any) {
  return request.put(`/api/role/${id}`, data)
}

export function deleteRole(id: number) {
  return request.delete(`/api/role/${id}`)
}

export function assignMenus(roleId: number, menuIds: number[]) {
  return request.post(`/api/role/${roleId}/menus`, menuIds)
}

export function assignRoles(userId: number, roleIds: number[]) {
  return request.post(`/api/role/assign/${userId}`, roleIds)
}
