<template>
  <div class="page-container">
    <div class="card-container">
      <h2 style="margin-bottom: 20px">签到管理</h2>
      
      <el-table :data="checkIns" border stripe>
        <el-table-column prop="id" label="ID" width="60"></el-table-column>
        <el-table-column prop="userId" label="用户ID" width="80"></el-table-column>
        <el-table-column label="用户姓名" width="120">
          <template slot-scope="scope">
            {{ getUserName(scope.row.userId) }}
          </template>
        </el-table-column>
        <el-table-column prop="activityId" label="活动ID" width="80"></el-table-column>
        <el-table-column label="活动名称" min-width="200">
          <template slot-scope="scope">
            {{ getActivityName(scope.row.activityId) }}
          </template>
        </el-table-column>
        <el-table-column label="志愿时长" width="100">
          <template slot-scope="scope">
            {{ getActivityHours(scope.row.activityId) }}小时
          </template>
        </el-table-column>
        <el-table-column prop="checkInTime" label="签到时间" width="180">
          <template slot-scope="scope">
            {{ formatTime(scope.row.checkInTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag type="success">已签到</el-tag>
          </template>
        </el-table-column>
      </el-table>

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
import { getCheckInPage } from '@/api/checkin'
import { getUser } from '@/api/user'
import { getActivity } from '@/api/activity'

export default {
  name: 'AdminCheckIns',
  data() {
    return {
      checkIns: [],
      users: {},
      activities: {},
      pageNum: 1,
      pageSize: 10,
      total: 0
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    loadData() {
      getCheckInPage({
        pageNum: this.pageNum,
        pageSize: this.pageSize
      }).then(res => {
        this.checkIns = res.data.records
        this.total = res.data.total
        this.loadUsers()
        this.loadActivities()
      })
    },
    loadUsers() {
      this.checkIns.forEach(checkIn => {
        if (!this.users[checkIn.userId]) {
          getUser(checkIn.userId).then(res => {
            this.$set(this.users, checkIn.userId, res.data)
          })
        }
      })
    },
    loadActivities() {
      this.checkIns.forEach(checkIn => {
        if (!this.activities[checkIn.activityId]) {
          getActivity(checkIn.activityId).then(res => {
            this.$set(this.activities, checkIn.activityId, res.data)
          })
        }
      })
    },
    getUserName(userId) {
      return this.users[userId]?.name || '加载中...'
    },
    getActivityName(activityId) {
      return this.activities[activityId]?.title || '加载中...'
    },
    getActivityHours(activityId) {
      return this.activities[activityId]?.hours || 0
    },
    handlePageChange(page) {
      this.pageNum = page
      this.loadData()
    },
    formatTime(time) {
      if (!time) return ''
      return time.substring(0, 19).replace('T', ' ')
    }
  }
}
</script>
