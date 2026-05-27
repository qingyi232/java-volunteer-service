<template>
  <div class="page-container">
    <div class="card-container">
      <h2 style="margin-bottom: 20px">活动管理</h2>
      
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

      <div class="toolbar">
        <el-button type="primary" icon="el-icon-plus" @click="handleAdd">新增活动</el-button>
      </div>

      <el-table :data="activities" border stripe>
        <el-table-column prop="id" label="ID" width="60"></el-table-column>
        <el-table-column prop="title" label="活动名称" min-width="180"></el-table-column>
        <el-table-column prop="location" label="活动地点" width="150"></el-table-column>
        <el-table-column prop="startTime" label="开始时间" width="160">
          <template slot-scope="scope">
            {{ formatTime(scope.row.startTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="hours" label="志愿时长" width="100">
          <template slot-scope="scope">
            {{ scope.row.hours }}小时
          </template>
        </el-table-column>
        <el-table-column label="报名人数" width="100">
          <template slot-scope="scope">
            {{ scope.row.currentParticipants }}/{{ scope.row.maxParticipants }}
          </template>
        </el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template slot-scope="scope">
            <el-tag :type="getStatusType(scope.row.status)">
              {{ getStatusText(scope.row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template slot-scope="scope">
            <el-button type="text" size="small" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button type="text" size="small" style="color: #F56C6C" @click="handleDelete(scope.row)">删除</el-button>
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

    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="600px">
      <el-form :model="form" :rules="rules" ref="activityForm" label-width="100px">
        <el-form-item label="活动名称" prop="title">
          <el-input v-model="form.title"></el-input>
        </el-form-item>
        <el-form-item label="活动描述" prop="description">
          <el-input v-model="form.description" type="textarea" :rows="4"></el-input>
        </el-form-item>
        <el-form-item label="活动地点" prop="location">
          <el-input v-model="form.location"></el-input>
        </el-form-item>
        <el-form-item label="开始时间" prop="startTime">
          <el-date-picker v-model="form.startTime" type="datetime" placeholder="选择日期时间" value-format="yyyy-MM-dd HH:mm:ss" style="width: 100%"></el-date-picker>
        </el-form-item>
        <el-form-item label="结束时间" prop="endTime">
          <el-date-picker v-model="form.endTime" type="datetime" placeholder="选择日期时间" value-format="yyyy-MM-dd HH:mm:ss" style="width: 100%"></el-date-picker>
        </el-form-item>
        <el-form-item label="最大人数" prop="maxParticipants">
          <el-input-number v-model="form.maxParticipants" :min="1" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="志愿时长" prop="hours">
          <el-input-number v-model="form.hours" :min="0" :step="0.5" style="width: 100%"></el-input-number>
        </el-form-item>
        <el-form-item label="活动状态" prop="status">
          <el-select v-model="form.status" style="width: 100%">
            <el-option label="招募中" value="recruiting"></el-option>
            <el-option label="进行中" value="ongoing"></el-option>
            <el-option label="已完成" value="completed"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <span slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit" :loading="loading">确定</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import { getActivityPage, addActivity, updateActivity, deleteActivity } from '@/api/activity'

export default {
  name: 'AdminActivities',
  data() {
    return {
      searchForm: {
        title: '',
        status: ''
      },
      activities: [],
      pageNum: 1,
      pageSize: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '',
      isEdit: false,
      form: {
        title: '',
        description: '',
        location: '',
        startTime: '',
        endTime: '',
        maxParticipants: 30,
        hours: 2,
        status: 'recruiting'
      },
      rules: {
        title: [{ required: true, message: '请输入活动名称', trigger: 'blur' }],
        description: [{ required: true, message: '请输入活动描述', trigger: 'blur' }],
        location: [{ required: true, message: '请输入活动地点', trigger: 'blur' }],
        startTime: [{ required: true, message: '请选择开始时间', trigger: 'change' }],
        endTime: [{ required: true, message: '请选择结束时间', trigger: 'change' }],
        maxParticipants: [{ required: true, message: '请输入最大人数', trigger: 'blur' }],
        hours: [{ required: true, message: '请输入志愿时长', trigger: 'blur' }]
      },
      loading: false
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
    handleAdd() {
      this.dialogTitle = '新增活动'
      this.isEdit = false
      this.form = {
        title: '',
        description: '',
        location: '',
        startTime: '',
        endTime: '',
        maxParticipants: 30,
        hours: 2,
        status: 'recruiting'
      }
      this.dialogVisible = true
      this.$nextTick(() => {
        this.$refs.activityForm && this.$refs.activityForm.clearValidate()
      })
    },
    handleEdit(row) {
      this.dialogTitle = '编辑活动'
      this.isEdit = true
      this.form = { ...row }
      this.dialogVisible = true
      this.$nextTick(() => {
        this.$refs.activityForm && this.$refs.activityForm.clearValidate()
      })
    },
    handleSubmit() {
      this.$refs.activityForm.validate(valid => {
        if (valid) {
          this.loading = true
          const api = this.isEdit ? updateActivity : addActivity
          api(this.form).then(() => {
            this.$message.success(this.isEdit ? '修改成功' : '新增成功')
            this.dialogVisible = false
            this.loadData()
          }).finally(() => {
            this.loading = false
          })
        }
      })
    },
    handleDelete(row) {
      this.$confirm('确定要删除该活动吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        deleteActivity(row.id).then(() => {
          this.$message.success('删除成功')
          this.loadData()
        })
      })
    },
    formatTime(time) {
      if (!time) return ''
      return time.substring(0, 19).replace('T', ' ')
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
