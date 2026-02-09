import request from '@/utils/request'

// 查询客户用户列表
export function listCustomer(query) {
  return request({
    url: '/ai/customer/list',
    method: 'get',
    params: query
  })
}

// 查询客户用户详细
export function getCustomer(id) {
  return request({
    url: '/ai/customer/' + id,
    method: 'get'
  })
}

// 新增客户用户
export function addCustomer(data) {
  return request({
    url: '/ai/customer',
    method: 'post',
    data: data
  })
}

// 修改客户用户
export function updateCustomer(data) {
  return request({
    url: '/ai/customer',
    method: 'put',
    data: data
  })
}

// 删除客户用户
export function delCustomer(id) {
  return request({
    url: '/ai/customer/' + id,
    method: 'delete'
  })
}


// 删除客户用户
export function resetToken(data) {
  return request({
    url: '/ai/resetToken',
    method: 'post',
    data: data
  })
}

