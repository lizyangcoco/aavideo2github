import request from '@/utils/request'

// 查询客户积分日志列表
export function listPointLog(query) {
  return request({
    url: '/ai/pointLog/list',
    method: 'get',
    params: query
  })
}

// 查询客户积分日志详细
export function getPointLog(id) {
  return request({
    url: '/ai/pointLog/' + id,
    method: 'get'
  })
}

// 新增客户积分日志
export function addPointLog(data) {
  return request({
    url: '/ai/pointLog',
    method: 'post',
    data: data
  })
}

// 修改客户积分日志
export function updatePointLog(data) {
  return request({
    url: '/ai/pointLog',
    method: 'put',
    data: data
  })
}

// 删除客户积分日志
export function delPointLog(id) {
  return request({
    url: '/ai/pointLog/' + id,
    method: 'delete'
  })
}
