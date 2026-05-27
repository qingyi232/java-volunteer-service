<template>
  <div class="portal-layout">
    <!-- 顶部导航栏 -->
    <header class="portal-header">
      <div class="header-container">
        <div class="logo" @click="$router.push('/')">
          <div class="logo-icon">
            <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="heart-icon">
              <path d="M19 14c1.49-1.46 3-3.21 3-5.5A5.5 5.5 0 0 0 16.5 3c-1.76 0-3 .5-4.5 2-1.5-1.5-2.74-2-4.5-2A5.5 5.5 0 0 0 2 8.5c0 2.3 1.5 4.05 3 5.5l7 7Z"/>
              <path d="M12 5 9.04 7.96a2.17 2.17 0 0 0 0 3.08v0c.82.82 2.13.85 3 .07l2.07-1.9a2.82 2.82 0 0 1 3.79 0l2.96 2.66"/>
              <path d="M18 15l-2-2"/>
              <path d="m15 18-2-2"/>
            </svg>
          </div>
          <div class="logo-text">
            <span class="logo-title">志愿汇</span>
            <span class="logo-subtitle">VOLUNTEER NEXUS</span>
          </div>
        </div>
        
        <nav class="nav-menu">
          <router-link to="/" class="nav-item">首页</router-link>
          <router-link to="/activities" class="nav-item">志愿活动</router-link>
          <router-link to="/about" class="nav-item">关于我们</router-link>
        </nav>
        
        <div class="header-actions">
          <template v-if="!isLoggedIn">
            <el-button size="small" plain @click="$router.push('/login')">登录</el-button>
            <el-button type="primary" size="small" @click="$router.push('/register')">注册</el-button>
          </template>
          <template v-else>
            <div class="user-profile" v-if="user">
              <img :src="user.avatar || defaultAvatar" class="user-avatar-img">
              <el-dropdown @command="handleCommand" trigger="click">
                <span class="user-info">
                  <span class="user-name">{{ user.name }}</span>
                  <i class="el-icon-arrow-down"></i>
                </span>
                <el-dropdown-menu slot="dropdown" class="glass-dropdown">
                  <el-dropdown-item command="dashboard" v-if="isAdmin">
                    <i class="el-icon-s-tools"></i> 管理后台
                  </el-dropdown-item>
                  <el-dropdown-item command="dashboard" v-else>
                    <i class="el-icon-user"></i> 个人中心
                  </el-dropdown-item>
                  <el-dropdown-item command="logout" divided>
                    <i class="el-icon-switch-button"></i> 退出登录
                  </el-dropdown-item>
                </el-dropdown-menu>
              </el-dropdown>
            </div>
          </template>
        </div>
      </div>
    </header>

    <!-- 主要内容区 -->
    <main class="portal-main">
      <router-view/>
    </main>

    <!-- 底部 -->
    <footer class="portal-footer">
      <div class="footer-container">
        <div class="footer-content">
          <div class="footer-section">
            <h3>关于我们</h3>
            <p>志愿服务管理平台致力于为志愿者和志愿服务组织搭建便捷的沟通桥梁</p>
          </div>
          <div class="footer-section">
            <h3>快速链接</h3>
            <router-link to="/">首页</router-link>
            <router-link to="/activities">志愿活动</router-link>
            <router-link to="/about">关于我们</router-link>
          </div>
          <div class="footer-section">
            <h3>联系我们</h3>
            <p>邮箱：volunteer@example.com</p>
            <p>电话：400-123-4567</p>
          </div>
        </div>
        <div class="footer-bottom">
          <p>&copy; 2025 志愿服务管理平台. All rights reserved.</p>
        </div>
      </div>
    </footer>
  </div>
</template>

<script>
import { mapState, mapGetters } from 'vuex'
import { getRandomAvatar } from '@/constants/images'

export default {
  name: 'PortalLayout',
  data() {
    return {
      defaultAvatar: getRandomAvatar()
    }
  },
  computed: {
    ...mapState(['user']),
    ...mapGetters(['isAdmin']),
    isLoggedIn() {
      // 同时检查 token 和 user 状态，确保响应式更新
      return !!localStorage.getItem('token') && !!this.user
    }
  },
  methods: {
    handleCommand(command) {
      if (command === 'logout') {
        this.$confirm('确定要退出登录吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.$store.dispatch('logout')
          this.$message.success('已退出登录')
          // 如果不在首页，跳转到首页
          if (this.$route.path !== '/') {
            this.$router.push('/')
          } else {
            // 已经在首页，强制更新组件
            this.$forceUpdate()
          }
        }).catch(() => {
          // 用户取消退出
        })
      } else if (command === 'dashboard') {
        // 管理员跳转到管理后台，志愿者跳转到用户中心
        const targetPath = this.isAdmin ? '/admin/dashboard' : '/user/dashboard'
        if (this.$route.path !== targetPath) {
          this.$router.push(targetPath)
        }
      }
    }
  }
}
</script>

<style scoped>
.portal-layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  width: 100%;
  position: relative;
}

.portal-header {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 1000;
  backdrop-filter: blur(12px);
  background: rgba(255, 255, 255, 0.7);
  border-bottom: 1px solid rgba(255, 255, 255, 0.5);
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.05);
}

.header-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  height: 70px;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.logo {
  display: flex;
  align-items: center;
  gap: 12px;
  cursor: pointer;
  transition: all 0.3s;
}

.logo:hover {
  transform: scale(1.05);
}

.logo-icon {
  position: relative;
  width: 40px;
  height: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #06b6d4 0%, #6366f1 100%);
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(99, 102, 241, 0.3);
  transition: all 0.3s ease;
}

.logo-icon::before {
  content: '';
  position: absolute;
  inset: 0;
  background: linear-gradient(135deg, #06b6d4 0%, #6366f1 100%);
  border-radius: 12px;
  opacity: 0.2;
  filter: blur(4px);
  transition: all 0.3s ease;
}

.logo:hover .logo-icon::before {
  opacity: 0.4;
}

.heart-icon {
  width: 20px;
  height: 20px;
  color: #fff;
  animation: pulse 2s ease-in-out infinite;
  position: relative;
  z-index: 1;
}

@keyframes pulse {
  0%, 100% {
    opacity: 1;
    transform: scale(1);
  }
  50% {
    opacity: 0.8;
    transform: scale(0.95);
  }
}

.logo:hover .logo-icon {
  box-shadow: 0 6px 20px rgba(99, 102, 241, 0.5);
  transform: scale(1.05);
}

.logo-text {
  display: flex;
  flex-direction: column;
}

.logo-title {
  font-size: 20px;
  font-weight: bold;
  background: linear-gradient(135deg, #6366f1 0%, #3b82f6 50%, #06b6d4 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  letter-spacing: 0.5px;
}

.logo-subtitle {
  font-size: 10px;
  color: #64748b;
  text-transform: uppercase;
  letter-spacing: 1.5px;
  font-weight: 600;
}

.nav-menu {
  display: flex;
  gap: 40px;
}

.nav-item {
  color: #64748b;
  text-decoration: none;
  font-size: 14px;
  font-weight: 500;
  transition: all 0.3s;
  position: relative;
  padding: 8px 0;
}

.nav-item:hover {
  color: #6366f1;
}

.nav-item.router-link-active {
  color: #6366f1;
  font-weight: 700;
}

.header-actions {
  display: flex;
  align-items: center;
  gap: 10px;
}

.user-profile {
  display: flex;
  align-items: center;
  gap: 12px;
}

.user-avatar {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  background: linear-gradient(135deg, #06b6d4 30%, #3b82f6 60%, #6366f1 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  font-weight: bold;
  color: #fff;
  box-shadow: 0 4px 12px rgba(99, 102, 241, 0.3);
  border: 2px solid rgba(255, 255, 255, 0.2);
  padding: 1px;
}

.user-avatar-img {
  width: 36px;
  height: 36px;
  border-radius: 50%;
  object-fit: cover;
  box-shadow: 0 4px 12px rgba(99, 102, 241, 0.3);
  border: 2px solid rgba(255, 255, 255, 0.2);
  cursor: pointer;
  transition: all 0.3s;
}

.user-avatar-img:hover {
  transform: scale(1.05);
  box-shadow: 0 6px 16px rgba(99, 102, 241, 0.4);
}

.user-info {
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 8px;
  color: #334155;
  font-size: 14px;
  transition: all 0.3s;
}

.user-info:hover {
  color: #6366f1;
}

.user-name {
  font-weight: 500;
}

.portal-main {
  flex: 1;
  width: 100%;
  position: relative;
  padding-top: 70px;
}

.portal-footer {
  background: #fff;
  border-top: 1px solid #e2e8f0;
  color: #64748b;
  padding: 40px 0 20px;
  position: relative;
  z-index: 10;
}

.footer-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.footer-content {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 40px;
  margin-bottom: 30px;
}

.footer-section h3 {
  font-size: 16px;
  margin-bottom: 15px;
  color: #1e293b;
  font-weight: 600;
}

.footer-section p {
  font-size: 14px;
  color: #64748b;
  line-height: 1.8;
  margin: 5px 0;
}

.footer-section a {
  display: block;
  color: #64748b;
  text-decoration: none;
  font-size: 14px;
  margin: 8px 0;
  transition: color 0.3s;
}

.footer-section a:hover {
  color: #6366f1;
}

.footer-bottom {
  text-align: center;
  padding-top: 20px;
  border-top: 1px solid #e2e8f0;
}

.footer-bottom p {
  font-size: 14px;
  color: #94a3b8;
}
</style>
