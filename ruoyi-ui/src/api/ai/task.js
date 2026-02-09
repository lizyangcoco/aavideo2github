import request from '@/utils/request'

// 查询任务请求列表
export function listTask(query) {
  return request({
    url: '/ai/task/list',
    method: 'get',
    params: query
  })
}

// 查询任务请求详细
export function getTask(id) {
  return request({
    url: '/ai/task/' + id,
    method: 'get'
  })
}

// 新增任务请求
export function addTask(data) {
  return request({
    url: '/ai/task',
    method: 'post',
    data: data
  })
}

// 修改任务请求
export function updateTask(data) {
  return request({
    url: '/ai/task',
    method: 'put',
    data: data
  })
}

// 删除任务请求
export function delTask(id) {
  return request({
    url: '/ai/task/' + id,
    method: 'delete'
  })
}
