import request from '@/utils/request'

export function getMenuTree() {
  return request.get('/api/menu/tree')
}

export function createMenu(data: any) {
  return request.post('/api/menu', data)
}

export function updateMenu(id: number, data: any) {
  return request.put(`/api/menu/${id}`, data)
}

export function deleteMenu(id: number) {
  return request.delete(`/api/menu/${id}`)
}
