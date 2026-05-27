<template>
  <div class="portal-home">
    <Particles />
    
    <!-- 英雄区域 -->
    <section class="hero-section">
      <div class="hero-content animate-float">
        <div class="hero-badge">
          <i class="el-icon-success"></i>
          <span>官方志愿服务平台</span>
        </div>
        <h1 class="hero-title gradient-text">
          爱心服务 · 科技互联
        </h1>
        <p class="hero-subtitle">
          面向未来的高校志愿服务管理系统。<br/>
          在这里，记录你的每一次奉献，连接每一份爱心。
        </p>
        <div class="hero-actions">
          <el-button type="primary" size="large" @click="$router.push('/activities')">
            探索活动
          </el-button>
          <el-button size="large" plain @click="$router.push('/register')" v-if="!isLoggedIn">
            立即加入
          </el-button>
        </div>
      </div>

      <!-- 浮动统计卡片 -->
      <div class="floating-stat left animate-float-delayed glass-card">
        <div class="stat-icon green">
          <i class="el-icon-time"></i>
        </div>
        <div class="stat-content">
          <p class="stat-label">累计服务时长</p>
          <p class="stat-value">{{ totalHours }}+</p>
        </div>
      </div>

      <div class="floating-stat right animate-float glass-card">
        <div class="stat-icon blue">
          <i class="el-icon-user"></i>
        </div>
        <div class="stat-content">
          <p class="stat-label">志愿者总数</p>
          <p class="stat-value">{{ volunteerCount }}+</p>
        </div>
      </div>
    </section>

    <!-- 最新活动 -->
    <section class="activities-section">
      <div class="section-container">
        <div class="section-header">
          <div>
            <h2>志愿活动机会</h2>
            <p>发现身边需要帮助的角落，贡献你的一份力量</p>
          </div>
        </div>

        <div class="activities-grid">
          <div 
            v-for="activity in activities" 
            :key="activity.id" 
            class="activity-card glass-card glass-card-hover"
            @click="viewActivity(activity.id)">
            <div class="activity-image-wrapper">
              <img 
                :src="getActivityImage(activity, activities.indexOf(activity))" 
                :alt="activity.title" 
                class="activity-image"
                @error="e => handleImageError(e, activities.indexOf(activity))">
              <div class="activity-status-badge">
                <el-tag :type="getStatusType(activity.status)" size="small">
                  {{ getStatusText(activity.status) }}
                </el-tag>
              </div>
            </div>
            
            <div class="activity-content">
              <h3>{{ activity.title }}</h3>
              <p class="activity-desc">{{ activity.description }}</p>
              
              <div class="activity-meta">
                <div class="meta-item">
                  <i class="el-icon-date"></i>
                  <span>{{ formatDate(activity.startTime) }}</span>
                </div>
                <div class="meta-item">
                  <i class="el-icon-location-outline"></i>
                  <span>{{ activity.location }}</span>
                </div>
                <div class="meta-item">
                  <i class="el-icon-time"></i>
                  <span>{{ activity.hours }} 小时</span>
                </div>
              </div>

              <div class="activity-footer">
                <div class="participants-info">
                  <span class="participants-count">{{ activity.currentParticipants }}</span>
                  <span class="participants-total">/ {{ activity.maxParticipants }} 已报名</span>
                </div>
                <el-button 
                  type="primary" 
                  size="small"
                  :disabled="activity.status !== 'recruiting'">
                  {{ activity.status === 'recruiting' ? '立即报名' : '已截止' }}
                </el-button>
              </div>
            </div>
          </div>
        </div>

        <div class="section-footer">
          <el-button type="primary" plain @click="$router.push('/activities')">
            查看更多活动
            <i class="el-icon-arrow-right"></i>
          </el-button>
        </div>
      </div>
    </section>

    <!-- 公告通知 -->
    <section class="announcements-section">
      <div class="section-container">
        <div class="section-header">
          <h2>
            <i class="el-icon-bell"></i>
            最新公告
          </h2>
        </div>

        <div class="announcements-grid">
          <div 
            v-for="item in announcements" 
            :key="item.id" 
            class="announcement-card glass-card glass-card-hover">
            <div class="announcement-header">
              <h3>{{ item.title }}</h3>
              <el-tag v-if="item.type === 'important'" type="danger" size="small">重要</el-tag>
              <el-tag v-else type="info" size="small">普通</el-tag>
            </div>
            <p class="announcement-content">{{ item.content }}</p>
            <div class="announcement-footer">
              <i class="el-icon-date"></i>
              <span>{{ formatDate(item.createTime) }}</span>
            </div>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<script>
import Particles from '@/components/Particles.vue'
import { getActivityPage } from '@/api/activity'
import { getAnnouncementList } from '@/api/announcement'
import { getActivityImageByIndex } from '@/constants/images'

export default {
  name: 'PortalHome',
  components: {
    Particles
  },
  data() {
    return {
      activities: [],
      announcements: [],
      activityCount: 0,
      volunteerCount: 1000,
      totalHours: 5000
    }
  },
  computed: {
    isLoggedIn() {
      return !!localStorage.getItem('token')
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    loadData() {
      getActivityPage({ pageNum: 1, pageSize: 6, status: 'recruiting' }).then(res => {
        this.activities = res.data.records
        this.activityCount = res.data.total
      }).catch(() => {})
      
      getAnnouncementList({ pageNum: 1, pageSize: 3 }).then(res => {
        this.announcements = res.data.records
      }).catch(() => {})
    },
    viewActivity(id) {
      this.$router.push(`/activity/${id}`)
    },
    formatDate(date) {
      if (!date) return ''
      return date.substring(0, 10)
    },
    getStatusType(status) {
      const map = {
        recruiting: 'success',
        ongoing: 'warning',
        completed: 'info'
      }
      return map[status] || 'info'
    },
    getStatusText(status) {
      const map = {
        recruiting: '招募中',
        ongoing: '进行中',
        completed: '已完成'
      }
      return map[status] || status
    },
    getActivityImage(activity, index) {
      return activity.image || getActivityImageByIndex(index)
    },
    handleImageError(e, index) {
      e.target.src = getActivityImageByIndex(index)
    }
  }
}
</script>

<style scoped>
.portal-home {
  width: 100%;
  position: relative;
  min-height: 100vh;
}

/* 英雄区域 */
.hero-section {
  position: relative;
  min-height: 60vh;
  display: flex;
  align-items: center;
  justify-content: center;
  text-align: center;
  padding: 120px 20px 80px;
  z-index: 1;
}

.hero-content {
  max-width: 900px;
  position: relative;
  z-index: 2;
}

.hero-badge {
  display: inline-flex;
  align-items: center;
  gap: 8px;
  padding: 8px 16px;
  border-radius: 9999px;
  background: rgba(99, 102, 241, 0.1);
  border: 1px solid rgba(99, 102, 241, 0.2);
  color: #6366f1;
  font-size: 12px;
  margin-bottom: 24px;
  backdrop-filter: blur(8px);
  font-weight: 500;
}

.hero-title {
  font-size: 56px;
  font-weight: bold;
  margin-bottom: 24px;
  line-height: 1.2;
}

.hero-subtitle {
  font-size: 18px;
  color: #64748b;
  margin-bottom: 40px;
  line-height: 1.8;
}

.hero-actions {
  display: flex;
  gap: 16px;
  justify-content: center;
  flex-wrap: wrap;
}

/* 浮动统计卡片 */
.floating-stat {
  position: absolute;
  padding: 20px;
  width: 200px;
  display: flex;
  align-items: center;
  gap: 16px;
  z-index: 1;
}

.floating-stat.left {
  top: 120px;
  left: 10%;
}

.floating-stat.right {
  bottom: 80px;
  right: 10%;
}

.stat-icon {
  width: 48px;
  height: 48px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24px;
  flex-shrink: 0;
}

.stat-icon.green {
  background: rgba(34, 197, 94, 0.2);
  color: #22c55e;
}

.stat-icon.blue {
  background: rgba(59, 130, 246, 0.2);
  color: #3b82f6;
}

.stat-content {
  flex: 1;
}

.stat-label {
  font-size: 12px;
  color: #64748b;
  margin-bottom: 4px;
  font-weight: 500;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: #1e293b;
  font-family: 'Courier New', monospace;
}

/* 通用区域样式 */
.section-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 80px 20px;
  position: relative;
  z-index: 1;
}

.section-header {
  margin-bottom: 48px;
}

.section-header h2 {
  font-size: 32px;
  color: #1e293b;
  margin-bottom: 12px;
  display: flex;
  align-items: center;
  gap: 12px;
  font-weight: 700;
}

.section-header p {
  font-size: 16px;
  color: #64748b;
}

.section-footer {
  text-align: center;
  margin-top: 40px;
}

/* 活动卡片 */
.activities-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
  gap: 24px;
  margin-bottom: 40px;
}

.activity-card {
  cursor: pointer;
  display: flex;
  flex-direction: column;
  overflow: hidden;
}

.activity-image-wrapper {
  position: relative;
  width: 100%;
  height: 200px;
  overflow: hidden;
}

.activity-image {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.7s ease;
}

.activity-card:hover .activity-image {
  transform: scale(1.1);
}

.activity-placeholder {
  width: 100%;
  height: 100%;
  background: linear-gradient(135deg, rgba(34, 211, 238, 0.3) 0%, rgba(59, 130, 246, 0.3) 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 60px;
  color: rgba(255, 255, 255, 0.3);
}

.activity-status-badge {
  position: absolute;
  top: 12px;
  right: 12px;
}

.activity-content {
  padding: 20px;
  flex: 1;
  display: flex;
  flex-direction: column;
}

.activity-content h3 {
  font-size: 18px;
  color: #1e293b;
  margin-bottom: 12px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  font-weight: 700;
}

.activity-desc {
  font-size: 14px;
  color: #64748b;
  line-height: 1.6;
  margin-bottom: 16px;
  height: 44px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}

.activity-meta {
  display: flex;
  flex-direction: column;
  gap: 8px;
  padding: 16px;
  background: #f8fafc;
  border-radius: 12px;
  border: 1px solid #e2e8f0;
  margin-bottom: 16px;
}

.meta-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 13px;
  color: #475569;
}

.meta-item i {
  color: #6366f1;
  font-size: 14px;
}

.activity-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 16px;
  border-top: 1px solid #e2e8f0;
  margin-top: auto;
}

.participants-info {
  font-size: 12px;
  color: #64748b;
  font-weight: 500;
}

.participants-count {
  color: #6366f1;
  font-weight: bold;
  font-size: 14px;
}

/* 公告卡片 */
.announcements-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 20px;
}

.announcement-card {
  padding: 24px;
  cursor: pointer;
}

.announcement-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 16px;
  gap: 12px;
}

.announcement-header h3 {
  font-size: 16px;
  color: #1e293b;
  font-weight: 700;
  flex: 1;
}

.announcement-content {
  font-size: 14px;
  color: #64748b;
  line-height: 1.6;
  margin-bottom: 16px;
}

.announcement-footer {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 12px;
  color: #94a3b8;
  background: #f8fafc;
  padding: 6px 12px;
  border-radius: 6px;
  width: fit-content;
}

@media (max-width: 768px) {
  .hero-title {
    font-size: 36px;
  }
  
  .floating-stat {
    display: none;
  }
  
  .activities-grid,
  .announcements-grid {
    grid-template-columns: 1fr;
  }
}
</style>
