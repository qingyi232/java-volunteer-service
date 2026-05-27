<template>
  <div class="home-container">
    <div class="banner">
      <div class="banner-content">
        <h1>欢迎来到志愿服务管理平台</h1>
        <p>让每一份爱心都能找到归属，让每一次付出都被记录</p>
        <el-button type="primary" size="large" @click="$router.push('/activities')">
          浏览志愿活动
          <i class="el-icon-arrow-right"></i>
        </el-button>
      </div>
    </div>

    <div class="content-section">
      <el-row :gutter="20">
        <el-col :span="8">
          <div class="stat-card">
            <div class="stat-icon" style="background: #ecf5ff; color: #409EFF;">
              <i class="el-icon-tickets"></i>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ activityCount }}</div>
              <div class="stat-label">志愿活动</div>
            </div>
          </div>
        </el-col>
        <el-col :span="8">
          <div class="stat-card">
            <div class="stat-icon" style="background: #fef0f0; color: #F56C6C;">
              <i class="el-icon-user"></i>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ myHours }}</div>
              <div class="stat-label">我的志愿时长（小时）</div>
            </div>
          </div>
        </el-col>
        <el-col :span="8">
          <div class="stat-card">
            <div class="stat-icon" style="background: #f4f4f5; color: #909399;">
              <i class="el-icon-circle-check"></i>
            </div>
            <div class="stat-info">
              <div class="stat-value">{{ myActivityCount }}</div>
              <div class="stat-label">参与活动次数</div>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>

    <div class="content-section">
      <div class="section-header">
        <h2>最新公告</h2>
        <el-button type="text" @click="viewAllAnnouncements">查看全部</el-button>
      </div>
      <el-card v-for="item in announcements" :key="item.id" class="announcement-card" shadow="hover">
        <div class="announcement-header">
          <el-tag v-if="item.type === 'important'" type="danger" size="small">重要</el-tag>
          <el-tag v-else type="info" size="small">普通</el-tag>
          <span class="announcement-title">{{ item.title }}</span>
        </div>
        <div class="announcement-content">{{ item.content }}</div>
        <div class="announcement-time">{{ item.createTime }}</div>
      </el-card>
    </div>

    <div class="content-section">
      <div class="section-header">
        <h2>热门活动</h2>
        <el-button type="text" @click="$router.push('/activities')">查看更多</el-button>
      </div>
      <el-row :gutter="20">
        <el-col :span="8" v-for="activity in activities" :key="activity.id">
          <el-card class="activity-card" shadow="hover" @click.native="viewActivity(activity.id)">
            <div class="activity-image">
              <img v-if="activity.image" :src="activity.image" alt="">
              <div v-else class="activity-placeholder">
                <i class="el-icon-picture-outline"></i>
              </div>
            </div>
            <div class="activity-info">
              <h3>{{ activity.title }}</h3>
              <p class="activity-desc">{{ activity.description }}</p>
              <div class="activity-meta">
                <span><i class="el-icon-location"></i> {{ activity.location }}</span>
                <span><i class="el-icon-time"></i> {{ formatTime(activity.startTime) }}</span>
              </div>
              <div class="activity-footer">
                <el-tag size="small" :type="getStatusType(activity.status)">{{ getStatusText(activity.status) }}</el-tag>
                <span class="activity-participants">{{ activity.currentParticipants }}/{{ activity.maxParticipants }}人</span>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script>
import { getActivityPage } from '@/api/activity'
import { getAnnouncementList } from '@/api/announcement'
import { getVolunteerHours } from '@/api/statistics'

export default {
  name: 'Home',
  data() {
    return {
      activities: [],
      announcements: [],
      activityCount: 0,
      myHours: 0,
      myActivityCount: 0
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
      })
      
      getAnnouncementList({ pageNum: 1, pageSize: 3 }).then(res => {
        this.announcements = res.data.records
      })
      
      getVolunteerHours().then(res => {
        this.myHours = res.data.totalHours
        this.myActivityCount = res.data.activityCount
      })
    },
    viewActivity(id) {
      this.$router.push(`/activity/${id}`)
    },
    viewAllAnnouncements() {
      this.$message.info('查看全部公告功能')
    },
    formatTime(time) {
      if (!time) return ''
      return time.substring(0, 16).replace('T', ' ')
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
    }
  }
}
</script>

<style scoped>
.home-container {
  max-width: 1200px;
  margin: 0 auto;
}

.banner {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 12px;
  padding: 60px 40px;
  margin-bottom: 30px;
  color: #fff;
}

.banner-content h1 {
  font-size: 36px;
  margin-bottom: 15px;
}

.banner-content p {
  font-size: 18px;
  margin-bottom: 30px;
  opacity: 0.9;
}

.content-section {
  margin-bottom: 30px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.section-header h2 {
  font-size: 24px;
  color: #333;
}

.stat-card {
  background: #fff;
  border-radius: 8px;
  padding: 24px;
  display: flex;
  align-items: center;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 28px;
  margin-right: 20px;
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #333;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 14px;
  color: #999;
}

.announcement-card {
  margin-bottom: 15px;
  cursor: pointer;
}

.announcement-header {
  display: flex;
  align-items: center;
  margin-bottom: 10px;
}

.announcement-title {
  font-size: 16px;
  font-weight: bold;
  margin-left: 10px;
  color: #333;
}

.announcement-content {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
  margin-bottom: 10px;
}

.announcement-time {
  font-size: 12px;
  color: #999;
}

.activity-card {
  margin-bottom: 20px;
  cursor: pointer;
  transition: transform 0.3s;
}

.activity-card:hover {
  transform: translateY(-5px);
}

.activity-image {
  width: 100%;
  height: 180px;
  border-radius: 8px;
  overflow: hidden;
  margin-bottom: 15px;
}

.activity-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.activity-placeholder {
  width: 100%;
  height: 100%;
  background: #f5f7fa;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 48px;
  color: #dcdfe6;
}

.activity-info h3 {
  font-size: 18px;
  color: #333;
  margin-bottom: 10px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

.activity-desc {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
  margin-bottom: 15px;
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
  margin-bottom: 15px;
}

.activity-meta span {
  font-size: 13px;
  color: #999;
}

.activity-meta i {
  margin-right: 5px;
}

.activity-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.activity-participants {
  font-size: 13px;
  color: #666;
}
</style>
