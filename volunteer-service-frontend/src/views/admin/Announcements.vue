<template>
  <div class="page-container">
    <div class="card-container">
      <h2 style="margin-bottom: 20px">公告管理</h2>
      
      <div class="toolbar">
        <el-button type="primary" icon="el-icon-plus" @click="handleAdd">发布公告</el-button>
      </div>

      <el-table :data="announcements" border stripe>
        <el-table-column prop="id" label="ID" width="60"></el-table-column>
        <el-table-column prop="title" label="公告标题" min-width="200"></el-table-column>
        <el-table-column prop="content" label="公告内容" min-width="300" show-overflow-tooltip></el-table-column>
        <el-table-column prop="type" label="类型" width="100">
          <template slot-scope="scope">
            <el-tag v-if="scope.row.type === 'important'" type="danger">重要</el-tag>
            <el-tag v-else type="info">普通</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="发布时间" width="160">
          <template slot-scope="scope">
            {{ formatTime(scope.row.createTime) }}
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
      <el-form :model="form" :rules="rules" ref="announcementForm" label-width="100px">
        <el-form-item label="公告标题" prop="title">
          <el-input v-model="form.title"></el-input>
        </el-form-item>
        <el-form-item label="公告内容" prop="content">
          <el-input v-model="form.content" type="textarea" :rows="6"></el-input>
        </el-form-item>
        <el-form-item label="公告类型" prop="type">
          <el-select v-model="form.type" style="width: 100%">
            <el-option label="普通" value="normal"></el-option>
            <el-option label="重要" value="important"></el-option>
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
import { getAnnouncementPage, addAnnouncement, updateAnnouncement, deleteAnnouncement } from '@/api/announcement'

export default {
  name: 'AdminAnnouncements',
  data() {
    return {
      announcements: [],
      pageNum: 1,
      pageSize: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '',
      isEdit: false,
      form: {
        title: '',
        content: '',
        type: 'normal'
      },
      rules: {
        title: [{ required: true, message: '请输入公告标题', trigger: 'blur' }],
        content: [{ required: true, message: '请输入公告内容', trigger: 'blur' }]
      },
      loading: false
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    loadData() {
      getAnnouncementPage({
        pageNum: this.pageNum,
        pageSize: this.pageSize
      }).then(res => {
        this.announcements = res.data.records
        this.total = res.data.total
      })
    },
    handlePageChange(page) {
      this.pageNum = page
      this.loadData()
    },
    handleAdd() {
      this.dialogTitle = '发布公告'
      this.isEdit = false
      this.form = {
        title: '',
        content: '',
        type: 'normal'
      }
      this.dialogVisible = true
      this.$nextTick(() => {
        this.$refs.announcementForm && this.$refs.announcementForm.clearValidate()
      })
    },
    handleEdit(row) {
      this.dialogTitle = '编辑公告'
      this.isEdit = true
      this.form = { ...row }
      this.dialogVisible = true
      this.$nextTick(() => {
        this.$refs.announcementForm && this.$refs.announcementForm.clearValidate()
      })
    },
    handleSubmit() {
      this.$refs.announcementForm.validate(valid => {
        if (valid) {
          this.loading = true
          const api = this.isEdit ? updateAnnouncement : addAnnouncement
          api(this.form).then(() => {
            this.$message.success(this.isEdit ? '修改成功' : '发布成功')
            this.dialogVisible = false
            this.loadData()
          }).finally(() => {
            this.loading = false
          })
        }
      })
    },
    handleDelete(row) {
      this.$confirm('确定要删除该公告吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        deleteAnnouncement(row.id).then(() => {
          this.$message.success('删除成功')
          this.loadData()
        })
      })
    },
    formatTime(time) {
      if (!time) return ''
      return time.substring(0, 19).replace('T', ' ')
    }
  }
}
</script>
