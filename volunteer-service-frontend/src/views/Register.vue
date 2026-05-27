<template>
  <div class="register-container">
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
          <h3>加入我们 · 传递温暖</h3>
          <p>成为志愿者，让每一份付出都被记录</p>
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
    
    <!-- 右侧注册表单 -->
    <div class="register-wrapper">
      <div class="register-box glass-card">
        <div class="register-header">
          <div class="logo-section">
            <div class="logo-icon">
              <i class="el-icon-star-on"></i>
            </div>
            <h2 class="gradient-text">志愿者注册</h2>
          </div>
          <p class="register-subtitle">加入我们，传递爱心，记录每一次奉献</p>
        </div>
        
        <el-form :model="form" :rules="rules" ref="registerForm" class="register-form">
          <div class="form-row">
            <el-form-item prop="username">
              <div class="input-wrapper">
                <i class="el-icon-user input-icon"></i>
                <el-input 
                  v-model="form.username" 
                  placeholder="用户名" 
                  class="glass-input">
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
                  class="glass-input">
                </el-input>
              </div>
            </el-form-item>
          </div>
          
          <div class="form-row">
            <el-form-item prop="name">
              <div class="input-wrapper">
                <i class="el-icon-user-solid input-icon"></i>
                <el-input 
                  v-model="form.name" 
                  placeholder="真实姓名" 
                  class="glass-input">
                </el-input>
              </div>
            </el-form-item>
            
            <el-form-item prop="phone">
              <div class="input-wrapper">
                <i class="el-icon-phone input-icon"></i>
                <el-input 
                  v-model="form.phone" 
                  placeholder="手机号" 
                  class="glass-input">
                </el-input>
              </div>
            </el-form-item>
          </div>
          
          <el-form-item prop="email">
            <div class="input-wrapper">
              <i class="el-icon-message input-icon"></i>
              <el-input 
                v-model="form.email" 
                placeholder="邮箱地址" 
                class="glass-input">
              </el-input>
            </div>
          </el-form-item>
          
          <el-form-item prop="idCard">
            <div class="input-wrapper">
              <i class="el-icon-postcard input-icon"></i>
              <el-input 
                v-model="form.idCard" 
                placeholder="身份证号" 
                class="glass-input">
              </el-input>
            </div>
          </el-form-item>
          
          <el-form-item prop="gender">
            <div class="gender-wrapper">
              <span class="gender-label">性别：</span>
              <el-radio-group v-model="form.gender" class="glass-radio-group">
                <el-radio label="男" class="glass-radio">男</el-radio>
                <el-radio label="女" class="glass-radio">女</el-radio>
              </el-radio-group>
            </div>
          </el-form-item>
          
          <el-form-item>
            <el-button 
              type="primary" 
              size="large"
              class="register-btn"
              @click="handleRegister" 
              :loading="loading">
              <span v-if="!loading">立即注册</span>
              <span v-else>注册中...</span>
            </el-button>
          </el-form-item>
        </el-form>
        
        <div class="register-footer">
          <span>已有账号？</span>
          <el-button type="text" @click="$router.push('/login')" class="login-link">
            立即登录
          </el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import Particles from '@/components/Particles.vue'
import { register } from '@/api/user'

export default {
  name: 'Register',
  components: {
    Particles
  },
  data() {
    return {
      form: {
        username: '',
        password: '',
        name: '',
        phone: '',
        email: '',
        idCard: '',
        gender: '男'
      },
      rules: {
        username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
        password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
        name: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
        phone: [{ required: true, message: '请输入手机号', trigger: 'blur' }],
        email: [{ required: true, message: '请输入邮箱', trigger: 'blur' }],
        idCard: [{ required: true, message: '请输入身份证号', trigger: 'blur' }]
      },
      loading: false
    }
  },
  methods: {
    handleRegister() {
      this.$refs.registerForm.validate(valid => {
        if (valid) {
          this.loading = true
          register(this.form).then(() => {
            this.$message.success('注册成功，请登录')
            this.$router.push('/login')
          }).catch(err => {
            // 错误已经在axios拦截器中处理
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
.register-container {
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

.register-wrapper {
  position: relative;
  z-index: 10;
  display: flex;
  justify-content: center;
}

.register-box {
  width: 560px;
  padding: 48px 40px;
  position: relative;
}

.register-header {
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
  width: 48px;
  height: 48px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #06b6d4 0%, #6366f1 100%);
  border-radius: 12px;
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

.logo-icon i {
  font-size: 24px;
  color: #fff;
}

.register-header h2 {
  font-size: 28px;
  font-weight: bold;
  margin: 0;
}

.register-subtitle {
  font-size: 14px;
  color: #64748b;
  margin: 0;
}

.register-form {
  margin-bottom: 24px;
}

.form-row {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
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
  height: 44px !important;
  line-height: 44px !important;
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

.gender-wrapper {
  display: flex;
  align-items: center;
  padding: 12px 16px;
  background: rgba(255, 255, 255, 0.6);
  border: 1px solid rgba(99, 102, 241, 0.1);
  border-radius: 12px;
  backdrop-filter: blur(8px);
}

.gender-label {
  color: #64748b;
  margin-right: 16px;
  font-size: 14px;
}

.glass-radio-group {
  display: flex;
  gap: 24px;
}

.glass-radio >>> .el-radio__label {
  color: #1e293b !important;
}

.glass-radio >>> .el-radio__input.is-checked .el-radio__inner {
  background: #6366f1 !important;
  border-color: #6366f1 !important;
}

.glass-radio >>> .el-radio__inner {
  background: rgba(255, 255, 255, 0.8) !important;
  border-color: rgba(99, 102, 241, 0.2) !important;
}

.register-btn {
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

.register-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 12px 32px rgba(99, 102, 241, 0.4);
}

.register-footer {
  text-align: center;
  font-size: 14px;
  color: #64748b;
}

.login-link {
  color: #6366f1 !important;
  font-weight: 500;
  padding: 0 !important;
  margin-left: 8px;
}

.login-link:hover {
  color: #4f46e5 !important;
}

@media (max-width: 1024px) {
  .register-container {
    grid-template-columns: 1fr;
    gap: 40px;
  }
  
  .illustration-section {
    display: none;
  }
  
  .register-wrapper {
    justify-content: center;
  }
}

@media (max-width: 768px) {
  .register-box {
    width: 100%;
    max-width: 420px;
    padding: 32px 24px;
  }
  
  .form-row {
    grid-template-columns: 1fr;
  }
}
</style>
