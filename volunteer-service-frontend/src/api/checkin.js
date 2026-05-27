import request from '@/utils/request'

export function checkIn(data) {
  return request({
    url: '/checkin',
    method: 'post',
    data
  })
}

export function getCheckInPage(params) {
  return request({
    url: '/checkin/page',
    method: 'get',
    params
  })
}

export function getMyCheckIns(params) {
  return request({
    url: '/checkin/my',
    method: 'get',
    params
  })
}
