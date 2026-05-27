import request from '@/utils/request'

/**
 * 上传文件
 */
export function uploadFile(file) {
  const formData = new FormData()
  formData.append('file', file)
  
  return request({
    url: '/file/upload',
    method: 'post',
    data: formData,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

/**
 * 保存图片URL
 */
export function saveImageUrl(url) {
  return request({
    url: '/file/save-url',
    method: 'post',
    data: { url }
  })
}
