import request from '@/utils/request'

export function getLogList(params: { page: number; size: number; module?: string }) {
  return request.get('/api/log/list', { params })
}
