<template>
  <div class="page-container">
    <div class="card-container">
      <el-button icon="el-icon-back" @click="$router.back()" style="margin-bottom: 20px">返回</el-button>
      
      <div class="detail-header">
        <h1>{{ activity.title }}</h1>
        <el-tag :type="getStatusType(activity.status)">{{ getStatusText(activity.status) }}</el-tag>
      </div>

      <div class="detail-image" v-if="activity.image">
        <img :src="activity.image" alt="">
      </div>

      <el-descriptions :column="2" border>
        <el-descriptions-item label="活动地点">
          <i class="el-icon-location"></i> {{ activity.location }}
        </el-descriptions-item>
        <el-descriptions-item label="志愿时长">
          <i class="el-icon-timer"></i> {{ activity.hours }}小时
        </el-descriptions-item>
        <el-descriptions-item label="开始时间">
          <i class="el-icon-time"></i> {{ formatTime(activity.startTime) }}
        </el-descriptions-item>
        <el-descriptions-item label="结束时间">
          <i class="el-icon-time"></i> {{ formatTime(activity.endTime) }}
        </el-descriptions-item>
        <el-descriptions-item label="招募人数">
          {{ activity.currentParticipants }}/{{ activity.maxParticipants }}人
        </el-descriptions-item>
        <el-descriptions-item label="活动状态">
          <el-tag size="small" :type="getStatusType(activity.status)">
            {{ getStatusText(activity.status) }}
          </el-tag>
        </el-descriptions-item>
      </el-descriptions>

      <div class="detail-section">
        <h3>活动详情</h3>
        <p>{{ activity.description }}</p>
      </div>

      <div class="action-buttons" v-if="!isRegistered && activity.status === 'recruiting'">
        <el-button type="primary" size="large" @click="handleRegister" :loading="loading">
          立即报名
        </el-button>
      </div>

      <div class="action-buttons" v-if="isRegistered">
        <el-button type="success" size="large" @click="handleCheckIn" :loading="loading" v-if="!isCheckedIn">
          活动签到
        </el-button>
        <el-button type="info" size="large" disabled v-else>
          已签到
        </el-button>
        <el-button type="danger" size="large" @click="handleCancel" :loading="loading" v-if="activity.status === 'recruiting'">
          取消报名
        </el-button>
      </div>
    </div>
  </div>
</template>

<script>
import { getActivity } from '@/api/activity'
import { registerActivity, cancelRegistration, getMyRegistrations } from '@/api/registration'
import { checkIn, getMyCheckIns } from '@/api/checkin'

export default {
  name: 'ActivityDetail',
  data() {
    return {
      activity: {},
      isRegistered: false,
      isCheckedIn: false,
      loading: false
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
        this.checkRegistration()
        this.checkCheckIn()
      })
    },
    checkRegistration() {
      getMyRegistrations({ pageNum: 1, pageSize: 100 }).then(res => {
        const registration = res.data.records.find(r => r.activityId === this.activity.id)
        this.isRegistered = !!registration
      })
    },
    checkCheckIn() {
      getMyCheckIns({ pageNum: 1, pageSize: 100 }).then(res => {
        const checkIn = res.data.records.find(c => c.activityId === this.activity.id)
        this.isCheckedIn = !!checkIn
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
        }).finally(() => {
          this.loading = false
        })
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
        }).finally(() => {
          this.loading = false
        })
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
        }).finally(() => {
          this.loading = false
        })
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
    }
  }
}
</script>

<style scoped>
.detail-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
}

.detail-header h1 {
  font-size: 28px;
  color: #333;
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

.detail-section {
  margin-top: 30px;
}

.detail-section h3 {
  font-size: 20px;
  color: #333;
  margin-bottom: 15px;
}

.detail-section p {
  font-size: 15px;
  color: #666;
  line-height: 1.8;
}

.action-buttons {
  margin-top: 30px;
  text-align: center;
}

.action-buttons .el-button {
  margin: 0 10px;
}
</style>
