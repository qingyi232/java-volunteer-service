<template>
  <div class="page-container">
    <el-row :gutter="20">
      <el-col :span="12">
        <div class="card-container">
          <h2 style="margin-bottom: 20px">个人信息</h2>
          
          <el-form :model="form" :rules="rules" ref="profileForm" label-width="100px">
            <el-form-item label="用户名">
              <el-input v-model="form.username" disabled></el-input>
            </el-form-item>
            <el-form-item label="姓名" prop="name">
              <el-input v-model="form.name"></el-input>
            </el-form-item>
            <el-form-item label="性别">
              <el-radio-group v-model="form.gender">
                <el-radio label="男">男</el-radio>
                <el-radio label="女">女</el-radio>
              </el-radio-group>
            </el-form-item>
            <el-form-item label="手机号" prop="phone">
              <el-input v-model="form.phone"></el-input>
            </el-form-item>
            <el-form-item label="邮箱" prop="email">
              <el-input v-model="form.email"></el-input>
            </el-form-item>
            <el-form-item label="身份证号">
              <el-input v-model="form.idCard" disabled></el-input>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="handleUpdate" :loading="loading">保存修改</el-button>
            </el-form-item>
          </el-form>
        </div>
      </el-col>

      <el-col :span="12">
        <div class="card-container">
          <h2 style="margin-bottom: 20px">修改密码</h2>
          
          <el-form :model="passwordForm" :rules="passwordRules" ref="passwordForm" label-width="100px">
            <el-form-item label="原密码" prop="oldPassword">
              <el-input v-model="passwordForm.oldPassword" type="password"></el-input>
            </el-form-item>
            <el-form-item label="新密码" prop="newPassword">
              <el-input v-model="passwordForm.newPassword" type="password"></el-input>
            </el-form-item>
            <el-form-item label="确认密码" prop="confirmPassword">
              <el-input v-model="passwordForm.confirmPassword" type="password"></el-input>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="handleUpdatePassword" :loading="passwordLoading">修改密码</el-button>
            </el-form-item>
          </el-form>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import { getUserInfo, updateUser, updatePassword } from '@/api/user'

export default {
  name: 'Profile',
  data() {
    const validateConfirmPassword = (rule, value, callback) => {
      if (value !== this.passwordForm.newPassword) {
        callback(new Error('两次输入的密码不一致'))
      } else {
        callback()
      }
    }
    
    return {
      form: {
        username: '',
        name: '',
        gender: '',
        phone: '',
        email: '',
        idCard: ''
      },
      rules: {
        name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
        phone: [{ required: true, message: '请输入手机号', trigger: 'blur' }],
        email: [{ required: true, message: '请输入邮箱', trigger: 'blur' }]
      },
      passwordForm: {
        oldPassword: '',
        newPassword: '',
        confirmPassword: ''
      },
      passwordRules: {
        oldPassword: [{ required: true, message: '请输入原密码', trigger: 'blur' }],
        newPassword: [{ required: true, message: '请输入新密码', trigger: 'blur' }],
        confirmPassword: [
          { required: true, message: '请确认新密码', trigger: 'blur' },
          { validator: validateConfirmPassword, trigger: 'blur' }
        ]
      },
      loading: false,
      passwordLoading: false
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    loadData() {
      getUserInfo().then(res => {
        this.form = res.data
      })
    },
    handleUpdate() {
      this.$refs.profileForm.validate(valid => {
        if (valid) {
          this.loading = true
          updateUser(this.form).then(() => {
            this.$message.success('修改成功')
            this.loadData()
          }).finally(() => {
            this.loading = false
          })
        }
      })
    },
    handleUpdatePassword() {
      this.$refs.passwordForm.validate(valid => {
        if (valid) {
          this.passwordLoading = true
          updatePassword(this.passwordForm).then(() => {
            this.$message.success('密码修改成功，请重新登录')
            this.$refs.passwordForm.resetFields()
            setTimeout(() => {
              this.$store.dispatch('logout')
              this.$router.push('/login')
            }, 1500)
          }).finally(() => {
            this.passwordLoading = false
          })
        }
      })
    }
  }
}
</script>
