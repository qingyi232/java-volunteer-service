<template>
  <div class="about-page">
    <Particles />
    
    <div class="page-header">
      <div class="header-container">
        <h1 class="gradient-text">关于我们</h1>
        <p>了解志愿汇服务平台</p>
      </div>
    </div>

    <div class="page-content">
      <div class="content-container">
        <div class="about-section glass-card">
          <h2>平台简介</h2>
          <p>志愿汇是一个专注于志愿服务活动组织和管理的综合性平台。我们致力于为志愿者和志愿服务组织搭建便捷的沟通桥梁，让志愿服务更加高效、规范。</p>
        </div>

        <div class="about-section glass-card">
          <h2>我们的使命</h2>
          <p>通过信息化手段提升志愿服务的组织效率，让更多人参与到志愿服务中来，传递爱心，温暖社会。</p>
        </div>

        <div class="about-section glass-card">
          <h2>平台特色</h2>
          <div class="features-grid">
            <div class="feature-item">
              <div class="feature-icon">
                <i class="el-icon-s-check"></i>
              </div>
              <h3>便捷报名</h3>
              <p>在线浏览活动，一键报名参与</p>
            </div>
            <div class="feature-item">
              <div class="feature-icon">
                <i class="el-icon-s-data"></i>
              </div>
              <h3>时长统计</h3>
              <p>自动记录志愿时长，生成服务证书</p>
            </div>
            <div class="feature-item">
              <div class="feature-icon">
                <i class="el-icon-s-management"></i>
              </div>
              <h3>高效管理</h3>
              <p>完善的后台管理系统，轻松组织活动</p>
            </div>
            <div class="feature-item">
              <div class="feature-icon">
                <i class="el-icon-s-custom"></i>
              </div>
              <h3>社区互动</h3>
              <p>志愿者社区，分享经验，共同成长</p>
            </div>
          </div>
        </div>

        <div class="about-section glass-card">
          <h2>联系我们</h2>
          <div class="contact-info">
            <div class="contact-item">
              <div class="contact-icon">
                <i class="el-icon-message"></i>
              </div>
              <span>邮箱：volunteer@example.com</span>
            </div>
            <div class="contact-item">
              <div class="contact-icon">
                <i class="el-icon-phone"></i>
              </div>
              <span>电话：400-123-4567</span>
            </div>
            <div class="contact-item">
              <div class="contact-icon">
                <i class="el-icon-location"></i>
              </div>
              <span>地址：安徽省合肥市三联学院</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import Particles from '@/components/Particles.vue'

export default {
  name: 'About',
  components: {
    Particles
  }
}
</script>

<style scoped>
.about-page {
  min-height: calc(100vh - 70px);
  position: relative;
}

.page-header {
  position: relative;
  z-index: 10;
  color: #fff;
  padding: 80px 20px 60px;
  text-align: center;
}

.header-container h1 {
  font-size: 48px;
  margin-bottom: 15px;
  font-weight: bold;
}

.header-container p {
  font-size: 18px;
  color: #64748b;
}

.page-content {
  padding: 60px 20px;
  position: relative;
  z-index: 10;
}

.content-container {
  max-width: 900px;
  margin: 0 auto;
}

.about-section {
  padding: 40px;
  margin-bottom: 30px;
}

.about-section h2 {
  font-size: 28px;
  color: #1e293b;
  margin-bottom: 20px;
  font-weight: 600;
}

.about-section p {
  font-size: 16px;
  color: #475569;
  line-height: 1.8;
}

.features-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 24px;
  margin-top: 30px;
}

.feature-item {
  text-align: center;
  padding: 32px 24px;
  background: rgba(255, 255, 255, 0.6);
  border: 1px solid rgba(255, 255, 255, 0.5);
  border-radius: 12px;
  backdrop-filter: blur(12px);
  transition: all 0.3s ease;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.feature-item:hover {
  background: rgba(255, 255, 255, 0.8);
  border-color: rgba(99, 102, 241, 0.3);
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(99, 102, 241, 0.15);
}

.feature-icon {
  width: 64px;
  height: 64px;
  margin: 0 auto 20px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #6366f1 0%, #3b82f6 100%);
  border-radius: 16px;
  box-shadow: 0 8px 24px rgba(99, 102, 241, 0.3);
}

.feature-icon i {
  font-size: 32px;
  color: #fff;
}

.feature-item h3 {
  font-size: 18px;
  color: #1e293b;
  margin-bottom: 10px;
  font-weight: 600;
}

.feature-item p {
  font-size: 14px;
  color: #64748b;
}

.contact-info {
  display: flex;
  flex-direction: column;
  gap: 20px;
  margin-top: 20px;
}

.contact-item {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 20px;
  background: rgba(255, 255, 255, 0.6);
  border: 1px solid rgba(255, 255, 255, 0.5);
  border-radius: 12px;
  backdrop-filter: blur(12px);
  transition: all 0.3s ease;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.contact-item:hover {
  background: rgba(255, 255, 255, 0.8);
  border-color: rgba(99, 102, 241, 0.3);
  box-shadow: 0 4px 16px rgba(99, 102, 241, 0.12);
}

.contact-icon {
  width: 48px;
  height: 48px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #6366f1 0%, #3b82f6 100%);
  border-radius: 12px;
  flex-shrink: 0;
  box-shadow: 0 4px 12px rgba(99, 102, 241, 0.3);
}

.contact-icon i {
  font-size: 24px;
  color: #fff;
}

.contact-item span {
  font-size: 16px;
  color: #1e293b;
  font-weight: 500;
}

@media (max-width: 768px) {
  .features-grid {
    grid-template-columns: 1fr;
  }
}
</style>
