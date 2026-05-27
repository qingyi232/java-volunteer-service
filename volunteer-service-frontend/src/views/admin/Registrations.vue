<template>
  <div class="page-container">
    <div class="card-container">
      <h2 style="margin-bottom: 20px">报名管理</h2>
      
      <el-table :data="registrations" border stripe>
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
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag v-if="scope.row.status === 'pending'" type="warning">待审核</el-tag>
            <el-tag v-else-if="scope.row.status === 'approved'" type="success">已通过</el-tag>
            <el-tag v-else type="danger">已拒绝</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="报名时间" width="160">
          <template slot-scope="scope">
            {{ formatTime(scope.row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="180" fixed="right">
          <template slot-scope="scope">
            <el-button type="text" size="small" @click="handleApprove(scope.row)" v-if="scope.row.status === 'pending'">
              通过
            </el-button>
            <el-button type="text" size="small" style="color: #F56C6C" @click="handleReject(scope.row)" v-if="scope.row.status === 'pending'">
              拒绝
            </el-button>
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
import { getRegistrationPage, updateRegistration } from '@/api/registration'
import { getUser } from '@/api/user'
import { getActivity } from '@/api/activity'

export default {
  name: 'AdminRegistrations',
  data() {
    return {
      registrations: [],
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
      getRegistrationPage({
        pageNum: this.pageNum,
        pageSize: this.pageSize
      }).then(res => {
        this.registrations = res.data.records
        this.total = res.data.total
        this.loadUsers()
        this.loadActivities()
      })
    },
    loadUsers() {
      this.registrations.forEach(reg => {
        if (!this.users[reg.userId]) {
          getUser(reg.userId).then(res => {
            this.$set(this.users, reg.userId, res.data)
          })
        }
      })
    },
    loadActivities() {
      this.registrations.forEach(reg => {
        if (!this.activities[reg.activityId]) {
          getActivity(reg.activityId).then(res => {
            this.$set(this.activities, reg.activityId, res.data)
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
    handleApprove(row) {
      this.$confirm('确定要通过该报名吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'info'
      }).then(() => {
        updateRegistration({ ...row, status: 'approved' }).then(() => {
          this.$message.success('已通过')
          this.loadData()
        })
      })
    },
    handleReject(row) {
      this.$confirm('确定要拒绝该报名吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        updateRegistration({ ...row, status: 'rejected' }).then(() => {
          this.$message.success('已拒绝')
          this.loadData()
        })
      })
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
