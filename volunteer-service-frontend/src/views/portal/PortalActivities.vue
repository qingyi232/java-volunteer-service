<template>
  <div class="portal-activities">
    <Particles />
    
    <div class="page-header">
      <div class="header-container">
        <h1 class="gradient-text">志愿活动</h1>
        <p>发现更多有意义的志愿服务机会</p>
      </div>
    </div>

    <div class="page-content">
      <div class="content-container">
        <!-- 搜索筛选 -->
        <div class="search-bar glass-card">
          <div class="input-wrapper">
            <i class="el-icon-search input-icon"></i>
            <el-input
              v-model="searchForm.title"
              placeholder="搜索活动名称"
              class="glass-input"
              clearable
              @keyup.enter.native="handleSearch">
            </el-input>
          </div>
          <el-select v-model="searchForm.status" placeholder="活动状态" class="glass-select" clearable>
            <el-option label="招募中" value="recruiting"></el-option>
            <el-option label="进行中" value="ongoing"></el-option>
            <el-option label="已完成" value="completed"></el-option>
          </el-select>
          <el-button type="primary" class="search-btn" @click="handleSearch">
            <i class="el-icon-search"></i>
            搜索
          </el-button>
        </div>

        <!-- 活动列表 -->
        <div class="activities-grid">
          <div class="activity-card glass-card" v-for="activity in activities" :key="activity.id" @click="viewDetail(activity.id)">
            <div class="activity-image">
              <img 
                :src="getActivityImage(activity, activities.indexOf(activity))" 
                :alt="activity.title"
                @error="e => handleImageError(e, activities.indexOf(activity))">
              <div class="activity-status" :class="getStatusClass(activity.status)">
                {{ getStatusText(activity.status) }}
              </div>
            </div>
            <div class="activity-content">
              <h3>{{ activity.title }}</h3>
              <p class="activity-desc">{{ activity.description }}</p>
              <div class="activity-meta">
                <div class="meta-item">
                  <i class="el-icon-location-outline"></i>
                  <span>{{ activity.location }}</span>
                </div>
                <div class="meta-item">
                  <i class="el-icon-time"></i>
                  <span>{{ formatTime(activity.startTime) }}</span>
                </div>
                <div class="meta-item">
                  <i class="el-icon-timer"></i>
                  <span>{{ activity.hours }}小时</span>
                </div>
              </div>
              <div class="activity-footer">
                <span class="participants">
                  <i class="el-icon-user"></i>
                  {{ activity.currentParticipants }}/{{ activity.maxParticipants }}人
                </span>
                <el-button type="primary" size="small" class="detail-btn">查看详情</el-button>
              </div>
            </div>
          </div>
        </div>

        <!-- 分页 -->
        <el-pagination
          v-if="total > 0"
          @current-change="handlePageChange"
          :current-page="pageNum"
          :page-size="pageSize"
          layout="total, prev, pager, next"
          :total="total"
          style="margin-top: 40px; text-align: center;">
        </el-pagination>
      </div>
    </div>
  </div>
</template>

<script>
import Particles from '@/components/Particles.vue'
import { getActivityPage } from '@/api/activity'
import { getActivityImageByIndex } from '@/constants/images'

export default {
  name: 'PortalActivities',
  components: {
    Particles
  },
  data() {
    return {
      searchForm: {
        title: '',
        status: ''
      },
      activities: [],
      pageNum: 1,
      pageSize: 9,
      total: 0
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    loadData() {
      getActivityPage({
        pageNum: this.pageNum,
        pageSize: this.pageSize,
        ...this.searchForm
      }).then(res => {
        this.activities = res.data.records
        this.total = res.data.total
      }).catch(() => {
        // 忽略错误
      })
    },
    handleSearch() {
      this.pageNum = 1
      this.loadData()
    },
    handlePageChange(page) {
      this.pageNum = page
      this.loadData()
      window.scrollTo({ top: 0, behavior: 'smooth' })
    },
    viewDetail(id) {
      this.$router.push(`/activity/${id}`)
    },
    formatTime(time) {
      if (!time) return ''
      return time.substring(0, 16).replace('T', ' ')
    },
    getStatusClass(status) {
      return {
        recruiting: 'status-recruiting',
        ongoing: 'status-ongoing',
        completed: 'status-completed'
      }[status] || ''
    },
    getStatusText(status) {
      return {
        recruiting: '招募中',
        ongoing: '进行中',
        completed: '已完成'
      }[status] || status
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
.portal-activities {
  min-height: calc(100vh - 70px);
  position: relative;
}

.page-header {
  position: relative;
  z-index: 10;
  color: #fff;
  padding: 80px 20px 60px;
  text-align: center;
}

.header-container h1 {
  font-size: 48px;
  margin-bottom: 15px;
  font-weight: bold;
}

.header-container p {
  font-size: 18px;
  color: #94a3b8;
}

.page-content {
  padding: 40px 20px;
  position: relative;
  z-index: 10;
}

.content-container {
  max-width: 1200px;
  margin: 0 auto;
}

.search-bar {
  padding: 24px;
  margin-bottom: 40px;
  display: flex;
  gap: 16px;
  align-items: center;
}

.input-wrapper {
  flex: 1;
  position: relative;
  display: flex;
  align-items: center;
}

.input-icon {
  position: absolute;
  left: 16px;
  z-index: 10;
  color: #22d3ee;
  font-size: 16px;
}

.glass-input {
  width: 100%;
}

.glass-input >>> .el-input__inner {
  background: rgba(255, 255, 255, 0.05) !important;
  border: 1px solid rgba(255, 255, 255, 0.1) !important;
  border-radius: 12px !important;
  color: #fff !important;
  padding-left: 48px !important;
  height: 44px !important;
  backdrop-filter: blur(8px);
  transition: all 0.3s ease;
}

.glass-input >>> .el-input__inner:focus {
  border-color: #22d3ee !important;
  background: rgba(255, 255, 255, 0.1) !important;
  box-shadow: 0 0 0 2px rgba(34, 211, 238, 0.2) !important;
}

.glass-input >>> .el-input__inner::placeholder {
  color: #94a3b8 !important;
}

.glass-select {
  width: 180px;
}

.glass-select >>> .el-input__inner {
  background: rgba(255, 255, 255, 0.05) !important;
  border: 1px solid rgba(255, 255, 255, 0.1) !important;
  border-radius: 12px !important;
  color: #fff !important;
  height: 44px !important;
  backdrop-filter: blur(8px);
}

.glass-select >>> .el-input__inner::placeholder {
  color: #94a3b8 !important;
}

.search-btn {
  height: 44px;
  padding: 0 32px;
  border-radius: 12px;
  background: linear-gradient(135deg, #22d3ee 0%, #3b82f6 100%) !important;
  border: none !important;
  font-size: 15px;
  font-weight: 600;
  box-shadow: 0 4px 16px rgba(34, 211, 238, 0.3);
  transition: all 0.3s ease;
}

.search-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 20px rgba(34, 211, 238, 0.4);
}

.search-btn i {
  margin-right: 6px;
}

.activities-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 30px;
}

.activity-card {
  border-radius: 16px;
  overflow: hidden;
  cursor: pointer;
  transition: all 0.3s ease;
}

.activity-card:hover {
  transform: translateY(-8px);
  box-shadow: 0 16px 48px rgba(34, 211, 238, 0.2) !important;
}

.activity-image {
  width: 100%;
  height: 200px;
  position: relative;
  overflow: hidden;
}

.activity-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s;
}

.activity-card:hover .activity-image img {
  transform: scale(1.1);
}

.activity-placeholder {
  width: 100%;
  height: 100%;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 60px;
  color: rgba(255, 255, 255, 0.5);
}

.activity-status {
  position: absolute;
  top: 15px;
  right: 15px;
  padding: 6px 16px;
  border-radius: 20px;
  font-size: 13px;
  font-weight: 500;
  backdrop-filter: blur(10px);
}

.status-recruiting {
  background: rgba(103, 194, 58, 0.9);
  color: #fff;
}

.status-ongoing {
  background: rgba(230, 162, 60, 0.9);
  color: #fff;
}

.status-completed {
  background: rgba(144, 147, 153, 0.9);
  color: #fff;
}

.activity-content {
  padding: 20px;
}

.activity-content h3 {
  font-size: 18px;
  color: #fff;
  margin-bottom: 12px;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  font-weight: 600;
}

.activity-desc {
  font-size: 14px;
  color: #94a3b8;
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
  margin-bottom: 16px;
}

.meta-item {
  display: flex;
  align-items: center;
  font-size: 13px;
  color: #64748b;
}

.meta-item i {
  margin-right: 6px;
  color: #22d3ee;
}

.activity-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 16px;
  border-top: 1px solid rgba(255, 255, 255, 0.1);
}

.participants {
  font-size: 14px;
  color: #94a3b8;
  display: flex;
  align-items: center;
  gap: 5px;
}

.participants i {
  color: #22d3ee;
}

.detail-btn {
  background: linear-gradient(135deg, #22d3ee 0%, #3b82f6 100%) !important;
  border: none !important;
  border-radius: 8px !important;
  padding: 8px 20px !important;
  font-weight: 500;
}

/* 分页样式 */
.el-pagination {
  margin-top: 40px;
  text-align: center;
}

.el-pagination >>> .el-pager li {
  background: rgba(255, 255, 255, 0.05) !important;
  border: 1px solid rgba(255, 255, 255, 0.1);
  color: #fff !important;
  border-radius: 8px;
  margin: 0 4px;
}

.el-pagination >>> .el-pager li.active {
  background: linear-gradient(135deg, #22d3ee 0%, #3b82f6 100%) !important;
  border-color: transparent;
}

.el-pagination >>> .btn-prev,
.el-pagination >>> .btn-next {
  background: rgba(255, 255, 255, 0.05) !important;
  border: 1px solid rgba(255, 255, 255, 0.1);
  color: #fff !important;
  border-radius: 8px;
}

.el-pagination >>> .el-pagination__total {
  color: #94a3b8 !important;
}

@media (max-width: 768px) {
  .activities-grid {
    grid-template-columns: 1fr;
  }
  
  .search-bar {
    flex-direction: column;
  }
  
  .glass-select {
    width: 100%;
  }
  
  .search-btn {
    width: 100%;
  }
}
</style>
