import request from '@/utils/request'

export function getAnnouncementPage(params) {
  return request({
    url: '/announcement/page',
    method: 'get',
    params
  })
}

export function getAnnouncementList(params) {
  return request({
    url: '/announcement/list',
    method: 'get',
    params
  })
}

export function getAnnouncement(id) {
  return request({
    url: `/announcement/${id}`,
    method: 'get'
  })
}

export function addAnnouncement(data) {
  return request({
    url: '/announcement',
    method: 'post',
    data
  })
}

export function updateAnnouncement(data) {
  return request({
    url: '/announcement',
    method: 'put',
    data
  })
}

export function deleteAnnouncement(id) {
  return request({
    url: `/announcement/${id}`,
    method: 'delete'
  })
}
