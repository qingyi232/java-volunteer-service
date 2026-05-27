<template>
  <div class="user-layout">
    <Particles />
    
    <el-container>
      <el-aside width="240px" class="sidebar glass-card">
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
            <span class="logo-subtitle">个人中心</span>
          </div>
        </div>
        
        <div class="user-profile" @click="showAvatarUpload = true">
          <div class="avatar-wrapper">
            <img :src="user.avatar || defaultAvatar" class="user-avatar">
            <div class="avatar-overlay">
              <i class="el-icon-camera"></i>
            </div>
          </div>
          <div class="user-name">{{ user.name }}</div>
          <div class="user-role">志愿者</div>
        </div>
        
        <el-menu
          :default-active="$route.path"
          router
          class="sidebar-menu">
          <el-menu-item index="/user/dashboard">
            <i class="el-icon-s-home"></i>
            <span>个人主页</span>
          </el-menu-item>
          <el-menu-item index="/user/registrations">
            <i class="el-icon-document"></i>
            <span>我的报名</span>
          </el-menu-item>
          <el-menu-item index="/user/checkins">
            <i class="el-icon-circle-check"></i>
            <span>我的签到</span>
          </el-menu-item>
          <el-menu-item index="/user/statistics">
            <i class="el-icon-data-line"></i>
            <span>志愿统计</span>
          </el-menu-item>
          <el-menu-item index="/user/profile">
            <i class="el-icon-user"></i>
            <span>个人设置</span>
          </el-menu-item>
          <el-menu-item index="/" @click="$router.push('/')">
            <i class="el-icon-back"></i>
            <span>返回首页</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      
      <el-container>
        <el-header class="header glass-card">
          <div class="header-title">{{ getPageTitle() }}</div>
          <div class="header-right">
            <el-dropdown @command="handleCommand" trigger="click">
              <span class="user-info">
                <img :src="user.avatar || defaultAvatar" class="header-avatar">
                <span class="user-name-text">{{ user.name }}</span>
                <i class="el-icon-arrow-down"></i>
              </span>
              <el-dropdown-menu slot="dropdown" class="glass-dropdown">
                <el-dropdown-item command="profile">
                  <i class="el-icon-user"></i> 个人设置
                </el-dropdown-item>
                <el-dropdown-item command="logout" divided>
                  <i class="el-icon-switch-button"></i> 退出登录
                </el-dropdown-item>
              </el-dropdown-menu>
            </el-dropdown>
          </div>
        </el-header>
        <el-main class="main-content">
          <router-view/>
        </el-main>
      </el-container>
    </el-container>
    
    <!-- 头像上传组件 -->
    <avatar-upload
      :visible.sync="showAvatarUpload"
      :current-avatar="user.avatar"
      @confirm="handleAvatarUpdate">
    </avatar-upload>
  </div>
</template>

<script>
import { mapState } from 'vuex'
import Particles from '@/components/Particles.vue'
import AvatarUpload from '@/components/AvatarUpload.vue'
import { updateAvatar } from '@/api/user'
import { getRandomAvatar } from '@/constants/images'

export default {
  name: 'UserLayout',
  components: {
    Particles,
    AvatarUpload
  },
  data() {
    return {
      showAvatarUpload: false,
      defaultAvatar: getRandomAvatar()
    }
  },
  computed: {
    ...mapState(['user'])
  },
  methods: {
    getPageTitle() {
      const titles = {
        '/user/dashboard': '个人主页',
        '/user/registrations': '我的报名',
        '/user/checkins': '我的签到',
        '/user/statistics': '志愿统计',
        '/user/profile': '个人设置'
      }
      return titles[this.$route.path] || '个人中心'
    },
    handleAvatarUpdate(avatarUrl) {
      updateAvatar(avatarUrl).then(() => {
        this.$message.success('头像更新成功')
        // 更新本地用户信息
        const updatedUser = { ...this.user, avatar: avatarUrl }
        this.$store.commit('SET_USER', updatedUser)
      }).catch(() => {
        this.$message.error('头像更新失败')
      })
    },
    handleCommand(command) {
      if (command === 'logout') {
        this.$confirm('确定要退出登录吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        }).then(() => {
          this.$store.dispatch('logout')
          this.$message.success('已退出登录')
          setTimeout(() => {
            window.location.href = '/#/'
          }, 500)
        }).catch(() => {})
      } else if (command === 'profile') {
        if (this.$route.path !== '/user/profile') {
          this.$router.push('/user/profile')
        }
      }
    }
  }
}
</script>

<style scoped>
.user-layout {
  min-height: 100vh;
  height: 100vh;
  overflow: hidden;
  position: relative;
}

.el-container {
  height: 100%;
  position: relative;
  z-index: 10;
}

.sidebar {
  height: 100vh;
  overflow-y: auto;
  border-right: 1px solid rgba(255, 255, 255, 0.5);
  padding: 20px 0;
}

.logo {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 0 20px 20px;
  cursor: pointer;
  transition: all 0.3s;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
  margin-bottom: 20px;
}

.logo:hover {
  transform: scale(1.02);
}

.logo-icon {
  width: 36px;
  height: 36px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #06b6d4 0%, #6366f1 100%);
  border-radius: 10px;
  box-shadow: 0 4px 12px rgba(99, 102, 241, 0.3);
}

.heart-icon {
  width: 18px;
  height: 18px;
  color: #fff;
}

.logo-text {
  display: flex;
  flex-direction: column;
}

.logo-title {
  font-size: 18px;
  font-weight: bold;
  background: linear-gradient(135deg, #6366f1 0%, #3b82f6 50%, #06b6d4 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.logo-subtitle {
  font-size: 11px;
  color: #64748b;
  font-weight: 500;
}

.user-profile {
  text-align: center;
  padding: 20px;
  margin-bottom: 20px;
  cursor: pointer;
  transition: all 0.3s;
}

.user-profile:hover {
  background: rgba(99, 102, 241, 0.05);
}

.avatar-wrapper {
  position: relative;
  width: 80px;
  height: 80px;
  margin: 0 auto 12px;
}

.user-avatar {
  width: 100%;
  height: 100%;
  border-radius: 50%;
  object-fit: cover;
  border: 3px solid rgba(99, 102, 241, 0.2);
  transition: all 0.3s;
}

.avatar-overlay {
  position: absolute;
  inset: 0;
  border-radius: 50%;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  opacity: 0;
  transition: all 0.3s;
}

.avatar-wrapper:hover .avatar-overlay {
  opacity: 1;
}

.avatar-overlay i {
  color: #fff;
  font-size: 24px;
}

.user-name {
  font-size: 16px;
  font-weight: 600;
  color: #1e293b;
  margin-bottom: 4px;
}

.user-role {
  font-size: 12px;
  color: #64748b;
  background: rgba(99, 102, 241, 0.1);
  padding: 4px 12px;
  border-radius: 12px;
  display: inline-block;
}

.sidebar-menu {
  border-right: none;
  background: transparent;
}

.sidebar-menu >>> .el-menu-item {
  color: #64748b;
  margin: 4px 12px;
  border-radius: 8px;
  transition: all 0.3s;
}

.sidebar-menu >>> .el-menu-item:hover {
  background: rgba(99, 102, 241, 0.1);
  color: #6366f1;
}

.sidebar-menu >>> .el-menu-item.is-active {
  background: linear-gradient(135deg, rgba(99, 102, 241, 0.1) 0%, rgba(59, 130, 246, 0.1) 100%);
  color: #6366f1;
  font-weight: 600;
}

.sidebar-menu >>> .el-menu-item i {
  color: inherit;
}

.header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 24px;
  border-bottom: 1px solid rgba(255, 255, 255, 0.5);
}

.header-title {
  font-size: 20px;
  font-weight: 600;
  color: #1e293b;
}

.header-right {
  display: flex;
  align-items: center;
  gap: 16px;
}

.user-info {
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 6px 12px;
  border-radius: 20px;
  transition: all 0.3s;
}

.user-info:hover {
  background: rgba(99, 102, 241, 0.1);
}

.header-avatar {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  object-fit: cover;
  border: 2px solid rgba(99, 102, 241, 0.2);
}

.user-name-text {
  font-size: 14px;
  color: #334155;
  font-weight: 500;
}

.user-info i {
  color: #64748b;
  font-size: 12px;
}

.main-content {
  background: transparent;
  padding: 24px;
  overflow-y: auto;
}

/* 滚动条样式 */
.sidebar::-webkit-scrollbar {
  width: 6px;
}

.sidebar::-webkit-scrollbar-track {
  background: rgba(0, 0, 0, 0.05);
}

.sidebar::-webkit-scrollbar-thumb {
  background: rgba(99, 102, 241, 0.2);
  border-radius: 3px;
}

.sidebar::-webkit-scrollbar-thumb:hover {
  background: rgba(99, 102, 241, 0.4);
}
</style>
