<template>
  <div class="user-dashboard">
    <div class="welcome-card">
      <h2>欢迎回来，{{ user.name }}！</h2>
      <p>继续您的志愿服务之旅</p>
    </div>

    <el-row :gutter="20">
      <el-col :span="8">
        <div class="stat-card">
          <div class="stat-icon" style="background: #ecf5ff; color: #409EFF;">
            <i class="el-icon-tickets"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ myActivityCount }}</div>
            <div class="stat-label">参与活动</div>
          </div>
        </div>
      </el-col>
      <el-col :span="8">
        <div class="stat-card">
          <div class="stat-icon" style="background: #fef0f0; color: #F56C6C;">
            <i class="el-icon-timer"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ myHours }}</div>
            <div class="stat-label">志愿时长（小时）</div>
          </div>
        </div>
      </el-col>
      <el-col :span="8">
        <div class="stat-card">
          <div class="stat-icon" style="background: #f4f4f5; color: #909399;">
            <i class="el-icon-circle-check"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ checkInCount }}</div>
            <div class="stat-label">签到次数</div>
          </div>
        </div>
      </el-col>
    </el-row>

    <div class="quick-actions">
      <h3>快捷操作</h3>
      <div class="actions-grid">
        <div class="action-card" @click="$router.push('/activities')">
          <i class="el-icon-tickets"></i>
          <span>浏览活动</span>
        </div>
        <div class="action-card" @click="$router.push('/user/registrations')">
          <i class="el-icon-document"></i>
          <span>我的报名</span>
        </div>
        <div class="action-card" @click="$router.push('/user/statistics')">
          <i class="el-icon-data-line"></i>
          <span>志愿统计</span>
        </div>
        <div class="action-card" @click="$router.push('/user/profile')">
          <i class="el-icon-setting"></i>
          <span>个人设置</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { mapState } from 'vuex'
import { getVolunteerHours } from '@/api/statistics'

export default {
  name: 'UserDashboard',
  data() {
    return {
      myHours: 0,
      myActivityCount: 0,
      checkInCount: 0
    }
  },
  computed: {
    ...mapState(['user'])
  },
  created() {
    this.loadData()
  },
  methods: {
    loadData() {
      getVolunteerHours().then(res => {
        this.myHours = res.data.totalHours
        this.myActivityCount = res.data.activityCount
        this.checkInCount = res.data.activityCount
      })
    }
  }
}
</script>

<style scoped>
.user-dashboard {
  max-width: 1200px;
  margin: 0 auto;
}

.welcome-card {
  background: linear-gradient(135deg, rgba(99, 102, 241, 0.1) 0%, rgba(59, 130, 246, 0.1) 100%);
  border: 1px solid rgba(99, 102, 241, 0.2);
  backdrop-filter: blur(12px);
  padding: 48px;
  border-radius: 16px;
  margin-bottom: 32px;
  position: relative;
  overflow: hidden;
}

.welcome-card::before {
  content: '';
  position: absolute;
  top: -50%;
  right: -50%;
  width: 200%;
  height: 200%;
  background: radial-gradient(circle, rgba(99, 102, 241, 0.1) 0%, transparent 70%);
  animation: float 6s ease-in-out infinite;
}

.welcome-card h2 {
  font-size: 32px;
  font-weight: 700;
  color: #1e293b;
  margin-bottom: 12px;
  position: relative;
  z-index: 1;
}

.welcome-card p {
  font-size: 16px;
  color: #64748b;
  position: relative;
  z-index: 1;
}

.stat-card {
  background: rgba(255, 255, 255, 0.7);
  backdrop-filter: blur(12px);
  border: 1px solid rgba(255, 255, 255, 0.5);
  border-radius: 16px;
  padding: 28px;
  display: flex;
  align-items: center;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  margin-bottom: 24px;
  transition: all 0.3s ease;
}

.stat-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(99, 102, 241, 0.15);
}

.stat-icon {
  width: 64px;
  height: 64px;
  border-radius: 16px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 32px;
  margin-right: 20px;
  flex-shrink: 0;
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 32px;
  font-weight: 700;
  color: #1e293b;
  margin-bottom: 6px;
  font-family: 'Courier New', monospace;
}

.stat-label {
  font-size: 14px;
  color: #64748b;
  font-weight: 500;
}

.quick-actions {
  background: rgba(255, 255, 255, 0.7);
  backdrop-filter: blur(12px);
  border: 1px solid rgba(255, 255, 255, 0.5);
  border-radius: 16px;
  padding: 32px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.quick-actions h3 {
  font-size: 20px;
  color: #1e293b;
  margin-bottom: 24px;
  font-weight: 600;
}

.actions-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 16px;
}

.action-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 32px 20px;
  background: rgba(255, 255, 255, 0.5);
  border: 1px solid rgba(255, 255, 255, 0.3);
  border-radius: 12px;
  cursor: pointer;
  transition: all 0.3s ease;
  color: #64748b;
}

.action-card:hover {
  background: linear-gradient(135deg, #6366f1 0%, #3b82f6 100%);
  color: #fff;
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(99, 102, 241, 0.3);
  border-color: transparent;
}

.action-card i {
  font-size: 40px;
  margin-bottom: 12px;
}

.action-card span {
  font-size: 14px;
  font-weight: 500;
}

@media (max-width: 768px) {
  .actions-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .welcome-card {
    padding: 32px 24px;
  }
  
  .welcome-card h2 {
    font-size: 24px;
  }
}

.action-card span {
  font-size: 14px;
}
</style>
