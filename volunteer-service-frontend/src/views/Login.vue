<template>
  <div class="login-container">
    <Particles />
    
    <!-- 左侧志愿者插画区域 -->
    <div class="illustration-section">
      <div class="illustration-content">
        <div class="volunteer-illustration">
          <!-- 志愿者图标组 -->
          <div class="volunteer-icons">
            <div class="icon-circle icon-1">
              <i class="el-icon-user"></i>
            </div>
            <div class="icon-circle icon-2">
              <i class="el-icon-star-on"></i>
            </div>
            <div class="icon-circle icon-3">
              <i class="el-icon-trophy"></i>
            </div>
          </div>
          
          <!-- 中心爱心图标 -->
          <div class="center-heart">
            <svg viewBox="0 0 24 24" fill="currentColor" class="heart-svg">
              <path d="M19 14c1.49-1.46 3-3.21 3-5.5A5.5 5.5 0 0 0 16.5 3c-1.76 0-3 .5-4.5 2-1.5-1.5-2.74-2-4.5-2A5.5 5.5 0 0 0 2 8.5c0 2.3 1.5 4.05 3 5.5l7 7Z"/>
            </svg>
          </div>
          
          <!-- 连接线 -->
          <svg class="connection-lines" viewBox="0 0 300 300">
            <line x1="150" y1="150" x2="80" y2="80" stroke="url(#gradient1)" stroke-width="2" opacity="0.3"/>
            <line x1="150" y1="150" x2="220" y2="80" stroke="url(#gradient1)" stroke-width="2" opacity="0.3"/>
            <line x1="150" y1="150" x2="150" y2="230" stroke="url(#gradient1)" stroke-width="2" opacity="0.3"/>
            <defs>
              <linearGradient id="gradient1" x1="0%" y1="0%" x2="100%" y2="100%">
                <stop offset="0%" style="stop-color:#6366f1;stop-opacity:1" />
                <stop offset="100%" style="stop-color:#3b82f6;stop-opacity:1" />
              </linearGradient>
            </defs>
          </svg>
        </div>
        
        <div class="illustration-text">
          <h3>传递爱心 · 服务社会</h3>
          <p>每一次志愿服务，都是一份温暖的传递</p>
          <div class="stats-row">
            <div class="stat-item">
              <span class="stat-number">5000+</span>
              <span class="stat-label">服务时长</span>
            </div>
            <div class="stat-item">
              <span class="stat-number">1000+</span>
              <span class="stat-label">志愿者</span>
            </div>
            <div class="stat-item">
              <span class="stat-number">200+</span>
              <span class="stat-label">活动</span>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 右侧登录表单 -->
    <div class="login-wrapper">
      <div class="login-box glass-card">
        <div class="login-header">
          <div class="logo-section">
            <div class="logo-icon">
              <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="heart-icon">
                <path d="M19 14c1.49-1.46 3-3.21 3-5.5A5.5 5.5 0 0 0 16.5 3c-1.76 0-3 .5-4.5 2-1.5-1.5-2.74-2-4.5-2A5.5 5.5 0 0 0 2 8.5c0 2.3 1.5 4.05 3 5.5l7 7Z"/>
              </svg>
            </div>
            <h2 class="gradient-text">志愿汇</h2>
          </div>
          <p class="login-subtitle">欢迎回来，让我们继续传递爱心</p>
        </div>
        
        <el-form :model="form" :rules="rules" ref="loginForm" class="login-form">
          <el-form-item prop="username">
            <div class="input-wrapper">
              <i class="el-icon-user input-icon"></i>
              <el-input 
                v-model="form.username" 
                placeholder="用户名" 
                class="glass-input"
                @keyup.enter.native="handleLogin">
              </el-input>
            </div>
          </el-form-item>
          
          <el-form-item prop="password">
            <div class="input-wrapper">
              <i class="el-icon-lock input-icon"></i>
              <el-input 
                v-model="form.password" 
                type="password" 
                placeholder="密码" 
                class="glass-input"
                @keyup.enter.native="handleLogin">
              </el-input>
            </div>
          </el-form-item>
          
          <el-form-item>
            <el-button 
              type="primary" 
              size="large"
              class="login-btn"
              @click="handleLogin" 
              :loading="loading">
              <span v-if="!loading">立即登录</span>
              <span v-else>登录中...</span>
            </el-button>
          </el-form-item>
        </el-form>
        
        <div class="login-footer">
          <span>还没有账号？</span>
          <el-button type="text" @click="$router.push('/register')" class="register-link">
            立即注册
          </el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import Particles from '@/components/Particles.vue'
import { login } from '@/api/user'

export default {
  name: 'Login',
  components: {
    Particles
  },
  data() {
    return {
      form: {
        username: '',
        password: ''
      },
      rules: {
        username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
        password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
      },
      loading: false
    }
  },
  methods: {
    handleLogin() {
      this.$refs.loginForm.validate(valid => {
        if (valid) {
          this.loading = true
          login(this.form).then(res => {
            this.$store.dispatch('login', res.data)
            this.$message.success('登录成功')
            // 管理员跳转到管理后台，志愿者返回首页
            if (res.data.user.role === 'admin') {
              this.$router.push('/admin/dashboard')
            } else {
              this.$router.push('/')
            }
          }).catch(err => {
            // 错误已经在axios拦截器中处理，这里不需要再处理
            // 只是为了防止未捕获的promise rejection
          }).finally(() => {
            this.loading = false
          })
        }
      })
    }
  }
}
</script>

<style scoped>
.login-container {
  min-height: 100vh;
  display: grid;
  grid-template-columns: 1fr 1fr;
  align-items: center;
  position: relative;
  padding: 20px;
  gap: 60px;
  max-width: 1400px;
  margin: 0 auto;
}

/* 左侧插画区域 */
.illustration-section {
  position: relative;
  z-index: 10;
  display: flex;
  align-items: center;
  justify-content: center;
}

.illustration-content {
  width: 100%;
  max-width: 500px;
}

.volunteer-illustration {
  position: relative;
  width: 300px;
  height: 300px;
  margin: 0 auto 40px;
}

.volunteer-icons {
  position: relative;
  width: 100%;
  height: 100%;
}

.icon-circle {
  position: absolute;
  width: 80px;
  height: 80px;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.6);
  backdrop-filter: blur(12px);
  border: 2px solid rgba(99, 102, 241, 0.2);
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 8px 32px rgba(99, 102, 241, 0.2);
  animation: floatIcon 4s ease-in-out infinite;
}

.icon-circle i {
  font-size: 36px;
  background: linear-gradient(135deg, #6366f1 0%, #3b82f6 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.icon-1 {
  top: 20px;
  left: 20px;
  animation-delay: 0s;
}

.icon-2 {
  top: 20px;
  right: 20px;
  animation-delay: 0.5s;
}

.icon-3 {
  bottom: 20px;
  left: 50%;
  transform: translateX(-50%);
  animation-delay: 1s;
}

.center-heart {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  width: 100px;
  height: 100px;
  background: linear-gradient(135deg, #6366f1 0%, #3b82f6 100%);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 12px 48px rgba(99, 102, 241, 0.4);
  animation: pulse 2s ease-in-out infinite;
}

.heart-svg {
  width: 50px;
  height: 50px;
  color: #fff;
}

.connection-lines {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  pointer-events: none;
}

@keyframes floatIcon {
  0%, 100% {
    transform: translateY(0);
  }
  50% {
    transform: translateY(-15px);
  }
}

@keyframes pulse {
  0%, 100% {
    transform: translate(-50%, -50%) scale(1);
    box-shadow: 0 12px 48px rgba(99, 102, 241, 0.4);
  }
  50% {
    transform: translate(-50%, -50%) scale(1.05);
    box-shadow: 0 16px 64px rgba(99, 102, 241, 0.5);
  }
}

.illustration-text {
  text-align: center;
}

.illustration-text h3 {
  font-size: 32px;
  font-weight: bold;
  background: linear-gradient(135deg, #6366f1 0%, #3b82f6 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  margin: 0 0 16px 0;
}

.illustration-text p {
  font-size: 16px;
  color: #64748b;
  margin: 0 0 32px 0;
}

.stats-row {
  display: flex;
  justify-content: center;
  gap: 40px;
}

.stat-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 8px;
}

.stat-number {
  font-size: 28px;
  font-weight: bold;
  background: linear-gradient(135deg, #6366f1 0%, #3b82f6 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.stat-label {
  font-size: 14px;
  color: #64748b;
}

.login-wrapper {
  position: relative;
  z-index: 10;
  display: flex;
  justify-content: center;
}

.login-box {
  width: 460px;
  padding: 48px 40px;
  position: relative;
}

.login-header {
  text-align: center;
  margin-bottom: 40px;
}

.logo-section {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 16px;
  margin-bottom: 16px;
}

.logo-icon {
  width: 56px;
  height: 56px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #06b6d4 0%, #6366f1 100%);
  border-radius: 16px;
  box-shadow: 0 8px 24px rgba(99, 102, 241, 0.3);
  animation: float 3s ease-in-out infinite;
}

@keyframes float {
  0%, 100% {
    transform: translateY(0);
  }
  50% {
    transform: translateY(-10px);
  }
}

.heart-icon {
  width: 28px;
  height: 28px;
  color: #fff;
}

.login-header h2 {
  font-size: 32px;
  font-weight: bold;
  margin: 0;
}

.login-subtitle {
  font-size: 14px;
  color: #64748b;
  margin: 0;
}

.login-form {
  margin-bottom: 24px;
}

.input-wrapper {
  position: relative;
  display: flex;
  align-items: center;
}

.input-icon {
  position: absolute;
  left: 16px;
  z-index: 10;
  color: #6366f1;
  font-size: 16px;
}

.glass-input {
  width: 100%;
}

.glass-input >>> .el-input__inner {
  background: rgba(255, 255, 255, 0.6) !important;
  border: 1px solid rgba(99, 102, 241, 0.1) !important;
  border-radius: 12px !important;
  color: #1e293b !important;
  padding-left: 48px !important;
  height: 48px !important;
  line-height: 48px !important;
  backdrop-filter: blur(8px);
  transition: all 0.3s ease;
  font-size: 14px;
}

.glass-input >>> .el-input__inner:focus {
  border-color: #6366f1 !important;
  background: rgba(255, 255, 255, 0.8) !important;
  box-shadow: 0 0 0 3px rgba(99, 102, 241, 0.1) !important;
}

.glass-input >>> .el-input__inner::placeholder {
  color: #94a3b8 !important;
}

.login-btn {
  width: 100%;
  height: 48px;
  border-radius: 12px;
  background: linear-gradient(135deg, #6366f1 0%, #3b82f6 100%) !important;
  border: none !important;
  font-size: 16px;
  font-weight: 600;
  box-shadow: 0 8px 24px rgba(99, 102, 241, 0.3);
  transition: all 0.3s ease;
  margin-top: 8px;
}

.login-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 12px 32px rgba(99, 102, 241, 0.4);
}

.login-footer {
  text-align: center;
  font-size: 14px;
  color: #64748b;
}

.register-link {
  color: #6366f1 !important;
  font-weight: 500;
  padding: 0 !important;
  margin-left: 8px;
}

.register-link:hover {
  color: #4f46e5 !important;
}

@media (max-width: 1024px) {
  .login-container {
    grid-template-columns: 1fr;
    gap: 40px;
  }
  
  .illustration-section {
    display: none;
  }
  
  .login-wrapper {
    justify-content: center;
  }
}

@media (max-width: 768px) {
  .login-box {
    width: 100%;
    max-width: 380px;
    padding: 32px 24px;
  }
}
</style>
