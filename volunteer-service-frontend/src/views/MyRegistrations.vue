<template>
  <div class="page-container">
    <div class="card-container">
      <h2 style="margin-bottom: 20px">我的报名</h2>
      
      <el-table :data="registrations" border stripe>
        <el-table-column prop="id" label="报名ID" width="80"></el-table-column>
        <el-table-column prop="activityId" label="活动ID" width="80"></el-table-column>
        <el-table-column label="活动名称" min-width="200">
          <template slot-scope="scope">
            <el-button type="text" @click="viewActivity(scope.row.activityId)">
              {{ getActivityName(scope.row.activityId) }}
            </el-button>
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag v-if="scope.row.status === 'pending'" type="warning">待审核</el-tag>
            <el-tag v-else-if="scope.row.status === 'approved'" type="success">已通过</el-tag>
            <el-tag v-else type="danger">已拒绝</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="报名时间" width="180">
          <template slot-scope="scope">
            {{ formatTime(scope.row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150">
          <template slot-scope="scope">
            <el-button type="danger" size="small" @click="handleCancel(scope.row)">
              取消报名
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
import { getMyRegistrations, cancelRegistration } from '@/api/registration'
import { getActivity } from '@/api/activity'

export default {
  name: 'MyRegistrations',
  data() {
    return {
      registrations: [],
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
      getMyRegistrations({
        pageNum: this.pageNum,
        pageSize: this.pageSize
      }).then(res => {
        this.registrations = res.data.records
        this.total = res.data.total
        this.loadActivities()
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
    getActivityName(activityId) {
      return this.activities[activityId]?.title || '加载中...'
    },
    viewActivity(id) {
      this.$router.push(`/activity/${id}`)
    },
    handleCancel(row) {
      this.$confirm('确定要取消报名吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        cancelRegistration(row.activityId).then(() => {
          this.$message.success('已取消报名')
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
