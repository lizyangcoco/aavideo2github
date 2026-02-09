import request from '@/utils/request'

// 获取当前用户积分信息
export function getUserPointInfo() {
  return request({
    url: '/pay/point/info',
    method: 'get'
  })
}

// 充值积分
export function rechargePoint(data) {
  return request({
    url: '/pay/alipay/qrcode',
    method: 'post',
    params: data
  })
}
export function hkdPayOverseas(data) {
  return request({
    url: '/pay/hkdPay/overseas',
    method: 'post',
    data: data
  })
}
// 获取充值套餐列表
export function getRechargePackages() {
  return request({
    url: '/pay/point/packages',
    method: 'get'
  })
}

// 获取用户充值记录
export function getUserRechargeLogs(query) {
  return request({
    url: '/pay/point/logs',
    method: 'get',
    params: query
  })
}
export function createCheckoutSession(data) {
  return request({
    url: '/pay/stripe/checkout/session',
    method: 'post',
    data: data
  })
}
