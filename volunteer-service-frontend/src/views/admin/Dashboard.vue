<template>
  <div class="admin-dashboard">
    <h2 style="margin-bottom: 20px">数据概览</h2>
    
    <el-row :gutter="20">
      <el-col :span="6">
        <div class="stat-card">
          <div class="stat-icon" style="background: #ecf5ff; color: #409EFF;">
            <i class="el-icon-user"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ userCount }}</div>
            <div class="stat-label">注册用户</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card">
          <div class="stat-icon" style="background: #f0f9ff; color: #67C23A;">
            <i class="el-icon-tickets"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ activityCount }}</div>
            <div class="stat-label">志愿活动</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card">
          <div class="stat-icon" style="background: #fef0f0; color: #F56C6C;">
            <i class="el-icon-document"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ registrationCount }}</div>
            <div class="stat-label">活动报名</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card">
          <div class="stat-icon" style="background: #f4f4f5; color: #909399;">
            <i class="el-icon-circle-check"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ checkInCount }}</div>
            <div class="stat-label">签到记录</div>
          </div>
        </div>
      </el-col>
    </el-row>

    <div class="quick-nav">
      <h3>快捷导航</h3>
      <div class="nav-grid">
        <div class="nav-card" @click="$router.push('/admin/users')">
          <i class="el-icon-user"></i>
          <span>用户管理</span>
        </div>
        <div class="nav-card" @click="$router.push('/admin/activities')">
          <i class="el-icon-tickets"></i>
          <span>活动管理</span>
        </div>
        <div class="nav-card" @click="$router.push('/admin/registrations')">
          <i class="el-icon-document"></i>
          <span>报名管理</span>
        </div>
        <div class="nav-card" @click="$router.push('/admin/announcements')">
          <i class="el-icon-bell"></i>
          <span>公告管理</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { getOverview } from '@/api/statistics'

export default {
  name: 'AdminDashboard',
  data() {
    return {
      userCount: 0,
      activityCount: 0,
      registrationCount: 0,
      checkInCount: 0
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    loadData() {
      getOverview().then(res => {
        this.userCount = res.data.userCount || 0
        this.activityCount = res.data.activityCount || 0
        this.registrationCount = res.data.registrationCount || 0
        this.checkInCount = res.data.checkInCount || 0
      }).catch(err => {
        console.error('加载统计数据失败:', err)
      })
    }
  }
}
</script>

<style scoped>
.admin-dashboard {
  max-width: 1200px;
  margin: 0 auto;
}

.stat-card {
  background: #fff;
  border-radius: 8px;
  padding: 24px;
  display: flex;
  align-items: center;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
  margin-bottom: 20px;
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

.quick-nav {
  background: #fff;
  border-radius: 12px;
  padding: 30px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
}

.quick-nav h3 {
  font-size: 20px;
  color: #333;
  margin-bottom: 20px;
}

.nav-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.nav-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 30px;
  background: #f8f9fa;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.3s;
}

.nav-card:hover {
  background: #409EFF;
  color: #fff;
  transform: translateY(-5px);
}

.nav-card i {
  font-size: 36px;
  margin-bottom: 10px;
}

.nav-card span {
  font-size: 14px;
}
</style>
