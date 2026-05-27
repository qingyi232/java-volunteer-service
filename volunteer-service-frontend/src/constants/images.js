/**
 * 志愿者相关图片URL常量
 * 使用Unsplash提供的免费高质量图片
 */

export const VOLUNTEER_IMAGES = {
  // 志愿活动图片
  activities: [
    'https://images.unsplash.com/photo-1559027615-cd4628902d4a?w=800&h=600&fit=crop', // 志愿者团队
    'https://images.unsplash.com/photo-1488521787991-ed7bbaae773c?w=800&h=600&fit=crop', // 社区服务
    'https://images.unsplash.com/photo-1593113598332-cd288d649433?w=800&h=600&fit=crop', // 环保活动
    'https://images.unsplash.com/photo-1469571486292-0ba58a3f068b?w=800&h=600&fit=crop', // 户外志愿
    'https://images.unsplash.com/photo-1532629345422-7515f3d16bb6?w=800&h=600&fit=crop', // 团队合作
    'https://images.unsplash.com/photo-1582213782179-e0d53f98f2ca?w=800&h=600&fit=crop', // 志愿者活动
    'https://images.unsplash.com/photo-1509099836639-18ba1795216d?w=800&h=600&fit=crop', // 社区帮助
    'https://images.unsplash.com/photo-1488521787991-ed7bbaae773c?w=800&h=600&fit=crop', // 志愿服务
    'https://images.unsplash.com/photo-1593113646773-028c64a8f1b8?w=800&h=600&fit=crop', // 环境保护
    'https://images.unsplash.com/photo-1517486808906-6ca8b3f04846?w=800&h=600&fit=crop', // 教育支持
  ],
  
  // 默认头像
  defaultAvatars: [
    'https://api.dicebear.com/7.x/avataaars/svg?seed=Felix',
    'https://api.dicebear.com/7.x/avataaars/svg?seed=Aneka',
    'https://api.dicebear.com/7.x/avataaars/svg?seed=Lucy',
    'https://api.dicebear.com/7.x/avataaars/svg?seed=Max',
  ],
  
  // 占位图
  placeholder: 'https://images.unsplash.com/photo-1559027615-cd4628902d4a?w=800&h=600&fit=crop'
}

/**
 * 获取随机志愿活动图片
 */
export function getRandomActivityImage() {
  const images = VOLUNTEER_IMAGES.activities
  return images[Math.floor(Math.random() * images.length)]
}

/**
 * 获取随机默认头像
 */
export function getRandomAvatar() {
  const avatars = VOLUNTEER_IMAGES.defaultAvatars
  return avatars[Math.floor(Math.random() * avatars.length)]
}

/**
 * 根据索引获取活动图片
 */
export function getActivityImageByIndex(index) {
  const images = VOLUNTEER_IMAGES.activities
  return images[index % images.length]
}
