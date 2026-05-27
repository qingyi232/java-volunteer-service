import request from '@/utils/request'

export function registerActivity(data) {
  return request({
    url: '/registration/register',
    method: 'post',
    data
  })
}

export function cancelRegistration(activityId) {
  return request({
    url: `/registration/cancel/${activityId}`,
    method: 'delete'
  })
}

export function getRegistrationPage(params) {
  return request({
    url: '/registration/page',
    method: 'get',
    params
  })
}

export function getMyRegistrations(params) {
  return request({
    url: '/registration/my',
    method: 'get',
    params
  })
}

export function updateRegistration(data) {
  return request({
    url: '/registration',
    method: 'put',
    data
  })
}
