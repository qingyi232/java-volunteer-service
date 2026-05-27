<template>
  <div class="portal-activity-detail">
    <Particles />
    
    <div class="detail-container">
      <el-button icon="el-icon-back" @click="$router.back()" class="back-btn glass-btn">返回</el-button>
      
      <div class="detail-card glass-card">
        <div class="detail-header">
          <h1>{{ activity.title }}</h1>
          <el-tag :type="getStatusType(activity.status)" size="large">
            {{ getStatusText(activity.status) }}
          </el-tag>
        </div>

        <div class="detail-image">
          <img 
            :src="getActivityImage()" 
            :alt="activity.title"
            @error="handleImageError">
        </div>

        <div class="detail-info">
          <div class="info-grid">
            <div class="info-item">
              <i class="el-icon-location"></i>
              <div>
                <div class="info-label">活动地点</div>
                <div class="info-value">{{ activity.location }}</div>
              </div>
            </div>
            <div class="info-item">
              <i class="el-icon-time"></i>
              <div>
                <div class="info-label">开始时间</div>
                <div class="info-value">{{ formatTime(activity.startTime) }}</div>
              </div>
            </div>
            <div class="info-item">
              <i class="el-icon-timer"></i>
              <div>
                <div class="info-label">志愿时长</div>
                <div class="info-value">{{ activity.hours }}小时</div>
              </div>
            </div>
            <div class="info-item">
              <i class="el-icon-user"></i>
              <div>
                <div class="info-label">招募人数</div>
                <div class="info-value">{{ activity.currentParticipants }}/{{ activity.maxParticipants }}人</div>
              </div>
            </div>
          </div>
        </div>

        <div class="detail-content">
          <h3>活动详情</h3>
          <p>{{ activity.description }}</p>
        </div>

        <div class="detail-actions">
          <template v-if="!isLoggedIn">
            <el-button type="primary" size="large" @click="$router.push('/login')">
              登录后报名
            </el-button>
          </template>
          <template v-else>
            <el-button v-if="!isRegistered && activity.status === 'recruiting'" type="primary" size="large" @click="handleRegister" :loading="loading">
              立即报名
            </el-button>
            <el-button v-if="isRegistered && !isCheckedIn" type="success" size="large" @click="handleCheckIn" :loading="loading">
              活动签到
            </el-button>
            <el-button v-if="isCheckedIn" type="info" size="large" disabled>
              已签到
            </el-button>
            <el-button v-if="isRegistered && activity.status === 'recruiting'" type="danger" size="large" plain @click="handleCancel" :loading="loading">
              取消报名
            </el-button>
          </template>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import Particles from '@/components/Particles.vue'
import { getActivity } from '@/api/activity'
import { registerActivity, cancelRegistration, getMyRegistrations } from '@/api/registration'
import { checkIn, getMyCheckIns } from '@/api/checkin'

export default {
  name: 'PortalActivityDetail',
  components: {
    Particles
  },
  data() {
    return {
      activity: {
        title: '',
        status: '',
        location: '',
        startTime: '',
        hours: 0,
        currentParticipants: 0,
        maxParticipants: 0,
        description: '',
        image: ''
      },
      isRegistered: false,
      isCheckedIn: false,
      loading: false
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
      const id = this.$route.params.id
      getActivity(id).then(res => {
        this.activity = res.data
        if (this.isLoggedIn) {
          this.checkRegistration()
          this.checkCheckIn()
        }
      }).catch(() => {
        this.$message.error('加载活动详情失败')
      })
    },
    checkRegistration() {
      getMyRegistrations({ pageNum: 1, pageSize: 100 }).then(res => {
        const registration = res.data.records.find(r => r.activityId === this.activity.id)
        this.isRegistered = !!registration
      }).catch(() => {
        // 未登录或其他错误，忽略
        this.isRegistered = false
      })
    },
    checkCheckIn() {
      getMyCheckIns({ pageNum: 1, pageSize: 100 }).then(res => {
        const checkIn = res.data.records.find(c => c.activityId === this.activity.id)
        this.isCheckedIn = !!checkIn
      }).catch(() => {
        // 未登录或其他错误，忽略
        this.isCheckedIn = false
      })
    },
    handleRegister() {
      this.$confirm('确定要报名参加该活动吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'info'
      }).then(() => {
        this.loading = true
        registerActivity({ activityId: this.activity.id }).then(() => {
          this.$message.success('报名成功')
          this.isRegistered = true
          this.loadData()
        }).catch(err => {
          console.error('报名失败:', err)
          this.$message.error('报名失败，请重试')
        }).finally(() => {
          this.loading = false
        })
      }).catch(() => {
        // 用户取消
      })
    },
    handleCancel() {
      this.$confirm('确定要取消报名吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.loading = true
        cancelRegistration(this.activity.id).then(() => {
          this.$message.success('已取消报名')
          this.isRegistered = false
          this.loadData()
        }).catch(err => {
          console.error('取消报名失败:', err)
          this.$message.error('取消报名失败，请重试')
        }).finally(() => {
          this.loading = false
        })
      }).catch(() => {
        // 用户取消
      })
    },
    handleCheckIn() {
      this.$confirm('确定要签到吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'info'
      }).then(() => {
        this.loading = true
        checkIn({ activityId: this.activity.id }).then(() => {
          this.$message.success('签到成功')
          this.isCheckedIn = true
        }).catch(err => {
          console.error('签到失败:', err)
          this.$message.error('签到失败，请重试')
        }).finally(() => {
          this.loading = false
        })
      }).catch(() => {
        // 用户取消
      })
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
    },
    getActivityImage() {
      if (this.activity.image) {
        return this.activity.image
      }
      // 使用活动ID作为索引生成默认图片
      const index = this.activity.id ? (this.activity.id % 6) : 0
      return this.getActivityImageByIndex(index)
    },
    handleImageError(e) {
      // 图片加载失败时使用默认图片
      const index = this.activity.id ? (this.activity.id % 6) : 0
      e.target.src = this.getActivityImageByIndex(index)
    },
    getActivityImageByIndex(index) {
      const images = [
        'https://images.unsplash.com/photo-1559027615-cd4628902d4a?w=800',
        'https://images.unsplash.com/photo-1488521787991-ed7bbaae773c?w=800',
        'https://images.unsplash.com/photo-1593113598332-cd288d649433?w=800',
        'https://images.unsplash.com/photo-1469571486292-0ba58a3f068b?w=800',
        'https://images.unsplash.com/photo-1488521787991-ed7bbaae773c?w=800',
        'https://images.unsplash.com/photo-1532629345422-7515f3d16bb6?w=800'
      ]
      return images[index] || images[0]
    }
  }
}
</script>

<style scoped>
.portal-activity-detail {
  min-height: calc(100vh - 70px);
  padding: 40px 20px;
  position: relative;
}

.detail-container {
  max-width: 900px;
  margin: 0 auto;
  position: relative;
  z-index: 10;
}

.back-btn {
  margin-bottom: 20px;
}

.glass-btn {
  background: rgba(255, 255, 255, 0.7) !important;
  border: 1px solid rgba(255, 255, 255, 0.5) !important;
  color: #1e293b !important;
  backdrop-filter: blur(12px);
  border-radius: 10px;
  padding: 10px 24px;
  transition: all 0.3s ease;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.glass-btn:hover {
  background: rgba(255, 255, 255, 0.9) !important;
  border-color: #6366f1 !important;
  color: #6366f1 !important;
  transform: translateX(-4px);
  box-shadow: 0 4px 16px rgba(99, 102, 241, 0.15);
}

.detail-card {
  border-radius: 16px;
  padding: 40px;
}

.detail-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
  padding-bottom: 20px;
  border-bottom: 2px solid rgba(226, 232, 240, 0.8);
}

.detail-header h1 {
  font-size: 32px;
  color: #1e293b;
  font-weight: bold;
}

.detail-image {
  width: 100%;
  height: 400px;
  border-radius: 8px;
  overflow: hidden;
  margin-bottom: 30px;
}

.detail-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.detail-info {
  margin-bottom: 30px;
}

.info-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 24px;
}

.info-item {
  display: flex;
  align-items: center;
  gap: 15px;
  padding: 20px;
  background: rgba(255, 255, 255, 0.6);
  border: 1px solid rgba(255, 255, 255, 0.5);
  border-radius: 12px;
  backdrop-filter: blur(12px);
  transition: all 0.3s ease;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.info-item:hover {
  background: rgba(255, 255, 255, 0.8);
  border-color: rgba(99, 102, 241, 0.3);
  box-shadow: 0 4px 16px rgba(99, 102, 241, 0.12);
}

.info-item i {
  font-size: 32px;
  color: #6366f1;
}

.info-label {
  font-size: 13px;
  color: #64748b;
  margin-bottom: 5px;
}

.info-value {
  font-size: 16px;
  color: #1e293b;
  font-weight: 500;
}

.detail-content {
  margin-bottom: 30px;
}

.detail-content h3 {
  font-size: 20px;
  color: #1e293b;
  margin-bottom: 15px;
  font-weight: 600;
}

.detail-content p {
  font-size: 15px;
  color: #475569;
  line-height: 1.8;
}

.detail-actions {
  display: flex;
  gap: 15px;
  justify-content: center;
  padding-top: 30px;
  border-top: 2px solid rgba(226, 232, 240, 0.8);
}

.detail-actions .el-button {
  height: 48px;
  padding: 0 40px;
  border-radius: 12px;
  font-size: 16px;
  font-weight: 600;
  transition: all 0.3s ease;
}

.detail-actions .el-button--primary {
  background: linear-gradient(135deg, #6366f1 0%, #3b82f6 100%) !important;
  border: none !important;
  box-shadow: 0 8px 24px rgba(99, 102, 241, 0.3);
}

.detail-actions .el-button--primary:hover {
  transform: translateY(-2px);
  box-shadow: 0 12px 32px rgba(99, 102, 241, 0.4);
}

.detail-actions .el-button--success {
  background: linear-gradient(135deg, #10b981 0%, #059669 100%) !important;
  border: none !important;
  box-shadow: 0 8px 24px rgba(16, 185, 129, 0.3);
}

.detail-actions .el-button--danger {
  background: rgba(239, 68, 68, 0.1) !important;
  border: 1px solid rgba(239, 68, 68, 0.3) !important;
  color: #ef4444 !important;
}

.detail-actions .el-button--info {
  background: rgba(255, 255, 255, 0.05) !important;
  border: 1px solid rgba(255, 255, 255, 0.1) !important;
  color: #94a3b8 !important;
}

@media (max-width: 768px) {
  .info-grid {
    grid-template-columns: 1fr;
  }
  
  .detail-actions {
    flex-direction: column;
  }
  
  .detail-actions .el-button {
    width: 100%;
  }
}
</style>
