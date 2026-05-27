<template>
  <div class="avatar-upload">
    <el-dialog
      title="上传头像"
      :visible.sync="dialogVisible"
      width="500px"
      @close="handleClose">
      
      <el-tabs v-model="activeTab">
        <!-- 本地上传 -->
        <el-tab-pane label="本地上传" name="local">
          <el-upload
            class="avatar-uploader"
            :action="uploadUrl"
            :show-file-list="false"
            :on-success="handleUploadSuccess"
            :on-error="handleUploadError"
            :before-upload="beforeUpload"
            :http-request="handleUpload"
            accept="image/*">
            <img v-if="previewUrl" :src="previewUrl" class="avatar-preview">
            <i v-else class="el-icon-plus avatar-uploader-icon"></i>
            <div class="upload-tip">点击上传图片（支持JPG、PNG，最大5MB）</div>
          </el-upload>
        </el-tab-pane>
        
        <!-- URL上传 -->
        <el-tab-pane label="图片链接" name="url">
          <el-input
            v-model="imageUrl"
            placeholder="请输入图片URL"
            @input="handleUrlChange">
          </el-input>
          <div v-if="imageUrl" class="url-preview">
            <img :src="imageUrl" @error="handleImageError" @load="handleImageLoad">
          </div>
        </el-tab-pane>
      </el-tabs>
      
      <span slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleConfirm" :loading="loading">确定</el-button>
      </span>
    </el-dialog>
  </div>
</template>

<script>
import { uploadFile, saveImageUrl } from '@/api/file'

export default {
  name: 'AvatarUpload',
  props: {
    visible: {
      type: Boolean,
      default: false
    },
    currentAvatar: {
      type: String,
      default: ''
    }
  },
  data() {
    return {
      dialogVisible: false,
      activeTab: 'local',
      previewUrl: '',
      imageUrl: '',
      uploadUrl: 'http://localhost:8080/api/file/upload',
      loading: false,
      imageValid: false
    }
  },
  watch: {
    visible(val) {
      this.dialogVisible = val
      if (val) {
        this.previewUrl = this.currentAvatar
        this.imageUrl = this.currentAvatar
      }
    }
  },
  methods: {
    beforeUpload(file) {
      const isImage = file.type.startsWith('image/')
      const isLt5M = file.size / 1024 / 1024 < 5

      if (!isImage) {
        this.$message.error('只能上传图片文件!')
        return false
      }
      if (!isLt5M) {
        this.$message.error('图片大小不能超过 5MB!')
        return false
      }
      return true
    },
    handleUpload(options) {
      const { file } = options
      
      // 使用我们的uploadFile API
      uploadFile(file).then(res => {
        console.log('上传响应:', res)
        if (res.data && res.data.success) {
          this.previewUrl = res.data.url
          this.$message.success('上传成功，请点击确定按钮保存')
        } else {
          this.$message.error('上传失败')
        }
      }).catch(err => {
        console.error('上传错误:', err)
        // 不显示错误消息，因为拦截器已经处理了
      })
    },
    handleUploadSuccess(response) {
      if (response.success) {
        this.previewUrl = response.url
        this.$message.success('上传成功')
      } else {
        this.$message.error(response.message || '上传失败')
      }
    },
    handleUploadError(err) {
      console.error('上传错误:', err)
      this.$message.error('上传失败，请重试')
    },
    handleUrlChange() {
      this.imageValid = false
    },
    handleImageError() {
      this.imageValid = false
      this.$message.error('图片加载失败，请检查URL是否正确')
    },
    handleImageLoad() {
      this.imageValid = true
    },
    handleConfirm() {
      if (this.activeTab === 'local') {
        if (!this.previewUrl) {
          this.$message.warning('请先上传图片')
          return
        }
        this.$emit('confirm', this.previewUrl)
        this.dialogVisible = false
      } else {
        if (!this.imageUrl) {
          this.$message.warning('请输入图片URL')
          return
        }
        if (!this.imageValid) {
          this.$message.warning('请等待图片加载完成')
          return
        }
        
        this.loading = true
        saveImageUrl(this.imageUrl).then(res => {
          console.log('URL保存响应:', res)
          if (res.data && res.data.success) {
            this.$emit('confirm', this.imageUrl)
            this.dialogVisible = false
            this.$message.success('保存成功')
          } else {
            this.$message.error('保存失败')
          }
        }).catch(() => {
          // 不显示错误消息，因为拦截器已经处理了
        }).finally(() => {
          this.loading = false
        })
      }
    },
    handleClose() {
      this.$emit('update:visible', false)
      this.previewUrl = ''
      this.imageUrl = ''
      this.activeTab = 'local'
    }
  }
}
</script>

<style scoped>
.avatar-uploader {
  text-align: center;
}

.avatar-uploader >>> .el-upload {
  border: 2px dashed #d9d9d9;
  border-radius: 12px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: all 0.3s;
}

.avatar-uploader >>> .el-upload:hover {
  border-color: #6366f1;
}

.avatar-uploader-icon {
  font-size: 48px;
  color: #8c939d;
  width: 200px;
  height: 200px;
  line-height: 200px;
  text-align: center;
  display: block;
}

.avatar-preview {
  width: 200px;
  height: 200px;
  display: block;
  object-fit: cover;
}

.upload-tip {
  margin-top: 10px;
  font-size: 14px;
  color: #606266;
}

.url-preview {
  margin-top: 20px;
  text-align: center;
}

.url-preview img {
  max-width: 100%;
  max-height: 300px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}
</style>
