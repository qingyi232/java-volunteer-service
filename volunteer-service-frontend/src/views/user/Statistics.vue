<template>
  <div class="page-container">
    <el-row :gutter="20">
      <el-col :span="12">
        <div class="card-container">
          <h2 style="margin-bottom: 20px">我的志愿统计</h2>
          
          <div class="stat-item">
            <div class="stat-icon" style="background: #ecf5ff; color: #409EFF;">
              <i class="el-icon-timer"></i>
            </div>
            <div class="stat-content">
              <div class="stat-label">累计志愿时长</div>
              <div class="stat-value">{{ statistics.totalHours || 0 }} <span class="unit">小时</span></div>
            </div>
          </div>

          <div class="stat-item">
            <div class="stat-icon" style="background: #fef0f0; color: #F56C6C;">
              <i class="el-icon-tickets"></i>
            </div>
            <div class="stat-content">
              <div class="stat-label">参与活动次数</div>
              <div class="stat-value">{{ statistics.activityCount || 0 }} <span class="unit">次</span></div>
            </div>
          </div>

          <el-button type="primary" style="width: 100%; margin-top: 20px" @click="handleDownloadCertificate">
            <i class="el-icon-download"></i> 下载志愿服务证书
          </el-button>
        </div>
      </el-col>

      <el-col :span="12">
        <div class="card-container">
          <h2 style="margin-bottom: 20px">志愿者排行榜</h2>
          
          <el-table :data="ranking" stripe max-height="500">
            <el-table-column prop="rank" label="排名" width="80">
              <template slot-scope="scope">
                <span v-if="scope.row.rank === 1" class="rank-badge gold">🥇</span>
                <span v-else-if="scope.row.rank === 2" class="rank-badge silver">🥈</span>
                <span v-else-if="scope.row.rank === 3" class="rank-badge bronze">🥉</span>
                <span v-else>{{ scope.row.rank }}</span>
              </template>
            </el-table-column>
            <el-table-column prop="name" label="志愿者" min-width="120"></el-table-column>
            <el-table-column prop="totalHours" label="志愿时长" width="120">
              <template slot-scope="scope">
                {{ scope.row.totalHours }}小时
              </template>
            </el-table-column>
            <el-table-column prop="activityCount" label="活动次数" width="100">
              <template slot-scope="scope">
                {{ scope.row.activityCount }}次
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-col>
    </el-row>

    <el-dialog title="志愿服务证书" :visible.sync="certificateVisible" width="600px">
      <div class="certificate" v-if="certificate">
        <div class="certificate-header">
          <h1>志愿服务证书</h1>
          <p>VOLUNTEER SERVICE CERTIFICATE</p>
        </div>
        <div class="certificate-content">
          <p class="certificate-text">
            兹证明 <strong>{{ certificate.name }}</strong> 同志在志愿服务活动中表现优秀，
            累计参与志愿活动 <strong>{{ certificate.activityCount }}</strong> 次，
            累计志愿服务时长 <strong>{{ certificate.totalHours }}</strong> 小时。
          </p>
          <p class="certificate-text">特此证明。</p>
        </div>
        <div class="certificate-footer">
          <p>颁发日期：{{ formatDate(certificate.issueDate) }}</p>
          <p>志愿服务管理平台</p>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { getVolunteerHours, getVolunteerRanking, getCertificate } from '@/api/statistics'

export default {
  name: 'Statistics',
  data() {
    return {
      statistics: {},
      ranking: [],
      certificate: null,
      certificateVisible: false
    }
  },
  created() {
    this.loadData()
  },
  methods: {
    loadData() {
      getVolunteerHours().then(res => {
        this.statistics = res.data
      })
      
      getVolunteerRanking().then(res => {
        this.ranking = res.data
      })
    },
    handleDownloadCertificate() {
      getCertificate().then(res => {
        this.certificate = res.data
        this.certificateVisible = true
      })
    },
    formatDate(date) {
      if (!date) return ''
      return new Date(date).toLocaleDateString('zh-CN')
    }
  }
}
</script>

<style scoped>
.stat-item {
  display: flex;
  align-items: center;
  padding: 30px;
  background: #f9f9f9;
  border-radius: 8px;
  margin-bottom: 20px;
}

.stat-icon {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 36px;
  margin-right: 30px;
}

.stat-content {
  flex: 1;
}

.stat-label {
  font-size: 16px;
  color: #666;
  margin-bottom: 10px;
}

.stat-value {
  font-size: 36px;
  font-weight: bold;
  color: #333;
}

.unit {
  font-size: 18px;
  color: #999;
  font-weight: normal;
}

.rank-badge {
  font-size: 20px;
}

.certificate {
  padding: 40px;
  border: 2px solid #409EFF;
  border-radius: 8px;
  background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);
}

.certificate-header {
  text-align: center;
  margin-bottom: 40px;
}

.certificate-header h1 {
  font-size: 32px;
  color: #333;
  margin-bottom: 10px;
}

.certificate-header p {
  font-size: 14px;
  color: #999;
}

.certificate-content {
  margin-bottom: 40px;
}

.certificate-text {
  font-size: 16px;
  line-height: 2;
  color: #333;
  text-align: justify;
  margin-bottom: 20px;
}

.certificate-text strong {
  color: #409EFF;
  font-size: 18px;
}

.certificate-footer {
  text-align: right;
  font-size: 14px;
  color: #666;
}

.certificate-footer p {
  margin-bottom: 10px;
}
</style>
