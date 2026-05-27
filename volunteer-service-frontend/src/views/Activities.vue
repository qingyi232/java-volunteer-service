<template>
  <div class="page-container">
    <div class="card-container">
      <el-form :inline="true" class="search-form">
        <el-form-item label="活动名称">
          <el-input v-model="searchForm.title" placeholder="请输入活动名称" clearable></el-input>
        </el-form-item>
        <el-form-item label="活动状态">
          <el-select v-model="searchForm.status" placeholder="请选择" clearable>
            <el-option label="招募中" value="recruiting"></el-option>
            <el-option label="进行中" value="ongoing"></el-option>
            <el-option label="已完成" value="completed"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" @click="handleSearch">搜索</el-button>
          <el-button icon="el-icon-refresh" @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>

      <el-row :gutter="20">
        <el-col :span="8" v-for="activity in activities" :key="activity.id">
          <el-card class="activity-card" shadow="hover" @click.native="viewDetail(activity.id)">
            <div class="activity-image">
              <img v-if="activity.image" :src="activity.image" alt="">
              <div v-else class="activity-placeholder">
                <i class="el-icon-picture-outline"></i>
              </div>
            </div>
            <div class="activity-content">
              <h3>{{ activity.title }}</h3>
              <p class="activity-desc">{{ activity.description }}</p>
              <div class="activity-info">
                <div class="info-item">
                  <i class="el-icon-location"></i>
                  <span>{{ activity.location }}</span>
                </div>
                <div class="info-item">
                  <i class="el-icon-time"></i>
                  <span>{{ formatTime(activity.startTime) }}</span>
                </div>
                <div class="info-item">
                  <i class="el-icon-timer"></i>
                  <span>{{ activity.hours }}小时</span>
                </div>
              </div>
              <div class="activity-footer">
                <el-tag size="small" :type="getStatusType(activity.status)">
                  {{ getStatusText(activity.status) }}
                </el-tag>
                <span class="participants">
                  {{ activity.currentParticipants }}/{{ activity.maxParticipants }}人
                </span>
              </div>
            </div>
          </el-card>
        </el-col>
      </el-row>

      <el-pagination
        v-if="total > 0"
        @current-change="handlePageChange"
        :current-page="pageNum"
        :page-size="pageSize"
        layout="total, prev, pager, next"
        :total="total"
        style="margin-top: 20px; text-align: center;">
      </el-pagination>
    </div>
  </div>
</template>

<script>
import { getActivityPage } from '@/api/activity'

export default {
  name: 'Activities',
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
      })
    },
    handleSearch() {
      this.pageNum = 1
      this.loadData()
    },
    handleReset() {
      this.searchForm = { title: '', status: '' }
      this.pageNum = 1
      this.loadData()
    },
    handlePageChange(page) {
      this.pageNum = page
      this.loadData()
    },
    viewDetail(id) {
      this.$router.push(`/activity/${id}`)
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
.activity-card {
  margin-bottom: 20px;
  cursor: pointer;
  transition: all 0.3s;
}

.activity-card:hover {
  transform: translateY(-5px);
}

.activity-image {
  width: 100%;
  height: 200px;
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
  font-size: 60px;
  color: #dcdfe6;
}

.activity-content h3 {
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
  height: 44px;
  overflow: hidden;
  text-overflow: ellipsis;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
}

.activity-info {
  margin-bottom: 15px;
}

.info-item {
  display: flex;
  align-items: center;
  font-size: 13px;
  color: #999;
  margin-bottom: 8px;
}

.info-item i {
  margin-right: 5px;
}

.activity-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 15px;
  border-top: 1px solid #f0f0f0;
}

.participants {
  font-size: 13px;
  color: #666;
}
</style>
