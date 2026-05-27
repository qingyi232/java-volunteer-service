import request from '@/utils/request'

export function getVolunteerHours() {
  return request({
    url: '/statistics/hours',
    method: 'get'
  })
}

export function getVolunteerRanking() {
  return request({
    url: '/statistics/ranking',
    method: 'get'
  })
}

export function getCertificate() {
  return request({
    url: '/statistics/certificate',
    method: 'get'
  })
}

export function getOverview() {
  return request({
    url: '/statistics/overview',
    method: 'get'
  })
}
