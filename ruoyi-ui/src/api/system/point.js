import request from '@/utils/request'

// 查询用户积分账号列表
export function listPoint(query) {
  return request({
    url: '/system/point/list',
    method: 'get',
    params: query
  })
}

// 查询用户积分账号详细
export function getPoint(id) {
  return request({
    url: '/system/point/' + id,
    method: 'get'
  })
}

// 新增用户积分账号
export function addPoint(data) {
  return request({
    url: '/system/point',
    method: 'post',
    data: data
  })
}

// 修改用户积分账号
export function updatePoint(data) {
  return request({
    url: '/system/point',
    method: 'put',
    data: data
  })
}

// 删除用户积分账号
export function delPoint(id) {
  return request({
    url: '/system/point/' + id,
    method: 'delete'
  })
}
