<template>
  <div class="dashboard-container">
    <!-- 页面标题 -->
    <div class="page-header">
      <h2 class="page-title">Dashboard</h2>
      <p class="page-description">Welcome to Future Labs API, efficiently manage your API calls and points</p>
    </div>

    <!-- 数据概览卡片 -->
    <el-row :gutter="24" class="stats-cards">
      <!-- 剩余积分 -->
      <el-col :xs="24" :md="12" :lg="6" class="stat-card-col">
        <div class="stat-card">
          <div class="stat-header">
            <div>
              <p class="stat-label">Remaining Points</p>
              <h3 class="stat-value">{{ point }}</h3>
              <p class="stat-change positive">
                <i class="fa fa-arrow-up mr-1"></i> 12% from last month
              </p>
            </div>
            <div class="stat-icon points">
              <i class="fa fa-coins"></i>
            </div>
          </div>
        </div>
      </el-col>

      <!-- API调用次数 -->
      <el-col :xs="24" :md="12" :lg="6" class="stat-card-col">
        <div class="stat-card">
          <div class="stat-header">
            <div>
              <p class="stat-label">Monthly API Calls</p>
              <h3 class="stat-value">{{ taskTotal }}</h3>
              <p class="stat-change negative">
                <i class="fa fa-arrow-down mr-1"></i> 5% from last month
              </p>
            </div>
            <div class="stat-icon api">
              <i class="fa fa-exchange"></i>
            </div>
          </div>
        </div>
      </el-col>

      <!-- 活跃任务 -->
      <el-col :xs="24" :md="12" :lg="6" class="stat-card-col">
        <div class="stat-card">
          <div class="stat-header">
            <div>
              <p class="stat-label">Active Tasks</p>
              <h3 class="stat-value">12</h3>
              <p class="stat-change positive">
                <i class="fa fa-arrow-up mr-1"></i> 8% from yesterday
              </p>
            </div>
            <div class="stat-icon tasks">
              <i class="fa fa-play-circle"></i>
            </div>
          </div>
        </div>
      </el-col>

      <!-- API Token -->
      <el-col :xs="24" :md="12" :lg="6" class="stat-card-col">
        <div class="stat-card">
          <div class="stat-header">
            <div>
              <p class="stat-label">Valid Tokens</p>
              <h3 class="stat-value">3</h3>
              <p class="stat-status">
                <i class="fa fa-check-circle mr-1"></i> All Normal
              </p>
            </div>
            <div class="stat-icon token">
              <i class="fa fa-key"></i>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>

    <!-- 图表和最近活动 -->
    <el-row :gutter="24" class="main-content">
      <!-- 调用趋势图表 -->
      <el-col :xs="24" :lg="16" class="chart-section">
        <div class="content-card">
          <div class="card-header">
            <h3 class="card-title">API Call Trend</h3>
            <div class="chart-filters">
              <el-button size="small" class="filter-btn">Week</el-button>
              <el-button type="primary" size="small" class="filter-btn active">Month</el-button>
              <el-button size="small" class="filter-btn">Year</el-button>
            </div>
          </div>
          <div class="chart-container">
            <div id="apiCallChart" ref="chartRef" style="width: 100%; height: 100%;"></div>
          </div>
        </div>
      </el-col>

      <!-- 最近活动 -->
      <el-col :xs="24" :lg="8" class="activity-section">
        <div class="content-card">
          <div class="card-header">
            <h3 class="card-title">Recent Activities</h3>
          </div>
          <div class="activity-list">
            <div class="activity-item" v-for="(activity, index) in recentActivities" :key="index">
              <div class="activity-icon" :class="activity.type"></div>
              <div class="activity-content">
                <p class="activity-title">{{ activity.title }}</p>
                <p class="activity-desc">{{ activity.description }}</p>
                <p class="activity-time">{{ activity.time }}</p>
              </div>
            </div>
          </div>
          <el-button type="default" class="view-all-btn">
            View All Activities
          </el-button>
        </div>
      </el-col>
    </el-row>

    <!-- 快速操作 -->
    <div class="quick-actions-section">
      <div class="content-card">
        <div class="card-header">
          <h3 class="card-title">Quick Actions</h3>
        </div>
        <div class="quick-actions-grid">
          <el-button class="quick-action-btn" @click="navigateTo('/debug/index')">
            <i class="fa fa-cogs text-xl mb-2"></i>
            <span>Test API</span>
          </el-button>
          <el-button class="quick-action-btn" @click="navigateTo('/token')">
            <i class="fa fa-key text-xl mb-2"></i>
            <span>Generate Token</span>
          </el-button>
          <el-button class="quick-action-btn" @click="navigateTo('/pay')">
            <i class="fa fa-shopping-cart text-xl mb-2"></i>
            <span>Buy Points</span>
          </el-button>
          <el-button class="quick-action-btn" @click="navigateTo('/task')">
            <i class="fa fa-tasks text-xl mb-2"></i>
            <span>Query Tasks</span>
          </el-button>
          <el-button class="quick-action-btn" @click="navigateTo('/log')">
            <i class="fa fa-history text-xl mb-2"></i>
            <span>Point Log</span>
          </el-button>
          <el-button class="quick-action-btn" @click="navigateTo('/doc/index')">
            <i class="fa fa-file-text-o text-xl mb-2"></i>
            <span>API Documentation</span>
          </el-button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from 'echarts'
import { getPanelGroupInfo } from "@/api/ai/point"
import { getUserProfile } from "@/api/system/user"

export default {
  name: 'Index',
  data() {
    return {
      point: 0,
      taskTotal: 0,
      recentActivities: [
        {
          type: 'success',
          title: 'API Call Success',
          description: 'Video generation task #876 completed, cost 10 points',
          time: '10 minutes ago'
        },
        {
          type: 'info',
          title: 'Generate New Token',
          description: 'Created a new API access token',
          time: '2 hours ago'
        },
        {
          type: 'warning',
          title: 'Points Recharge',
          description: 'Successfully recharged 1000 points, order number: 202412038765',
          time: 'Yesterday 14:30'
        },
        {
          type: 'error',
          title: 'API Call Failed',
          description: 'Video generation task #875 failed, reason: parameter error',
          time: 'Yesterday 10:15'
        }
      ],
      chart: null
    }
  },
  mounted() {
    this.loadUserData()
    this.$nextTick(() => {
      this.initChart()
    })
  },
  beforeDestroy() {
    if (this.chart) {
      this.chart.dispose()
      this.chart = null
    }
  },
  methods: {
    loadUserData() {
      getUserProfile().then(response => {
        const userId = response.data.userId
        getPanelGroupInfo(userId).then(res => {
          this.point = res.data.point || 0
          this.taskTotal = res.data.taskTotal || 0
        })
      }).catch(error => {
        console.error('Failed to load user data:', error)
      })
    },

    initChart() {
      try {
        // 确保DOM元素存在
        if (!this.$refs.chartRef) {
          console.error('Chart DOM element not found');
          return;
        }

        // 初始化echarts实例
        this.chart = echarts.init(this.$refs.chartRef)

        // 设置图表配置
        const option = {
          tooltip: {
            trigger: 'axis',
            backgroundColor: 'rgba(15, 23, 42, 0.9)',
            borderColor: '#334155',
            textStyle: {
              color: '#E2E8F0'
            }
          },
          legend: {
            data: ['API调用次数', '成功次数'],
            textStyle: {
              color: '#E2E8F0'
            },
            top: 10,
            left: 'center',
            backgroundColor: 'rgba(15, 23, 42, 0.8)',
            borderColor: '#334155',
            borderWidth: 1,
            borderRadius: 6,
            padding: [8, 16],
            itemWidth: 10,
            itemHeight: 10,
            formatter: '{name}'
          },
          grid: {
            left: '3%',
            right: '4%',
            bottom: '3%',
            top: '15%',
            containLabel: true,
            backgroundColor: 'rgba(30, 41, 59, 0.7)'
          },
          xAxis: {
            type: 'category',
            boundaryGap: false,
            data: ['1日', '5日', '10日', '15日', '20日', '25日', '30日'],
            axisLine: {
              lineStyle: {
                color: '#334155'
              }
            },
            axisLabel: {
              color: '#94A3B8'
            }
          },
          yAxis: {
            type: 'value',
            axisLine: {
              lineStyle: {
                color: '#334155'
              }
            },
            axisLabel: {
              color: '#94A3B8'
            },
            splitLine: {
              lineStyle: {
                color: 'rgba(255, 255, 255, 0.05)'
              }
            }
          },
          series: [
            {
              name: 'API调用次数',
              type: 'line',
              data: [65, 78, 90, 120, 85, 105, 98],
              lineStyle: {
                color: '#165DFF',
                width: 3
              },
              itemStyle: {
                color: '#165DFF'
              },
              symbol: 'circle',
              symbolSize: 6,
              areaStyle: {
                color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                  { offset: 0, color: 'rgba(22, 93, 255, 0.3)' },
                  { offset: 1, color: 'rgba(22, 93, 255, 0.1)' }
                ])
              },
              smooth: true
            },
            {
              name: '成功次数',
              type: 'line',
              data: [58, 70, 82, 110, 78, 95, 90],
              lineStyle: {
                color: '#22C55E',
                width: 3
              },
              itemStyle: {
                color: '#22C55E'
              },
              symbol: 'circle',
              symbolSize: 6,
              areaStyle: {
                color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                  { offset: 0, color: 'rgba(34, 197, 94, 0.3)' },
                  { offset: 1, color: 'rgba(34, 197, 94, 0.1)' }
                ])
              },
              smooth: true
            }
          ]
        }

        // 设置图表选项
        this.chart.setOption(option)

        // 监听窗口大小变化，调整图表大小
        window.addEventListener('resize', this.handleResize)

        console.log('Chart initialized successfully')
      } catch (error) {
        console.error('Failed to initialize chart:', error)
      }
    },

    handleResize() {
      if (this.chart) {
        this.chart.resize()
      }
    },

    navigateTo(path) {
      this.$router.push(path)
    }
  }
}
</script>

<style lang="scss" scoped>
.dashboard-container {
  padding: 20px;
  background-color: #070B19;
  color: #E2E8F0;
}

.page-header {
  margin-bottom: 32px;
}

.page-title {
  font-size: 32px;
  font-weight: bold;
  margin: 0 0 8px 0;
  color: #FFFFFF;
}

.page-description {
  font-size: 16px;
  color: #94A3B8;
  margin: 0;
}

.stats-cards {
  margin-bottom: 24px;
}

.stat-card-col {
  margin-bottom: 24px;
}

.stat-card {
  background-color: #1E293B;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.05);
  transition: all 0.3s ease;
  border: 1px solid #334155;

  &:hover {
    transform: translateY(-1px);
    box-shadow: 0 15px 50px rgba(22, 93, 255, 0.1);
  }
}

.stat-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
}

.stat-label {
  font-size: 14px;
  color: #94A3B8;
  margin: 0 0 8px 0;
}

.stat-value {
  font-size: 32px;
  font-weight: bold;
  color: #FFFFFF;
  margin: 0 0 8px 0;
}

.stat-change {
  font-size: 12px;
  margin: 0;
  display: flex;
  align-items: center;
}

.stat-change.positive {
  color: #22C55E;
}

.stat-change.negative {
  color: #EF4444;
}

.stat-status {
  font-size: 12px;
  margin: 0;
  display: flex;
  align-items: center;
  color: #94A3B8;
}

.stat-icon {
  width: 48px;
  height: 48px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 20px;
}

.stat-icon.points {
  background-color: rgba(22, 93, 255, 0.2);
  color: #165DFF;
}

.stat-icon.api {
  background-color: rgba(168, 85, 247, 0.2);
  color: #A855F7;
}

.stat-icon.tasks {
  background-color: rgba(34, 197, 94, 0.2);
  color: #22C55E;
}

.stat-icon.token {
  background-color: rgba(234, 179, 8, 0.2);
  color: #EAB308;
}

.main-content {
  margin-bottom: 24px;
}

.content-card {
  background-color: #1E293B;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.05);
  border: 1px solid #334155;
  box-sizing: border-box; /* 确保padding包含在高度内 */
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.card-title {
  font-size: 18px;
  font-weight: bold;
  color: #FFFFFF;
  margin: 0;
}

.chart-filters {
  display: flex;
  gap: 8px;
}

.filter-btn {
  border-radius: 6px;
  padding: 6px 16px;
  font-size: 14px;
  font-weight: 500;
  transition: all 0.3s ease;
}

.filter-btn.active {
  background-color: #165DFF;
  color: #FFFFFF;
  border-color: #165DFF;
}

.filter-btn:not(.active) {
  background-color: #273449;
  color: #94A3B8;
  border-color: #334155;

  &:hover {
    background-color: #334155;
    border-color: #475569;
  }
}

.chart-container {
  width: 100%;
  height: 420px;
  background-color: #1E293B !important;
  border-radius: 12px;
  overflow: hidden;
  border: 1px solid #334155;
  position: relative;
}

.activity-section {
  margin-bottom: 24px;
}

/* 为图表容器和最近活动容器设置相同的固定高度 */
.chart-section .content-card,
.activity-section .content-card {
  height: 500px; /* 确保两个容器高度完全一致 */
}

/* 最近活动容器使用flex布局 */
.activity-section .content-card {
  display: flex;
  flex-direction: column;
}

.activity-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
  flex: 1;
  overflow-y: auto;
  padding-right: 8px;
  margin-bottom: 24px;
}

/* 自定义滚动条 */
.activity-list::-webkit-scrollbar {
  width: 6px;
}

.activity-list::-webkit-scrollbar-track {
  background: #1E293B;
  border-radius: 3px;
}

.activity-list::-webkit-scrollbar-thumb {
  background: #334155;
  border-radius: 3px;
}

.activity-list::-webkit-scrollbar-thumb:hover {
  background: #475569;
}

.activity-item {
  display: flex;
  flex-direction: column;
  padding-bottom: 20px;
  border-bottom: 1px solid #334155;

  &:last-child {
    padding-bottom: 0;
    border-bottom: none;
  }
}

/* 移除活动图标 */
.activity-icon {
  display: none;
}

/* 消息气泡样式 */
.activity-content {
  background-color: #334155;
  border-radius: 16px;
  padding: 12px 16px;
  margin-bottom: 8px;
  position: relative;
  max-width: 100%;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
}

.activity-content::after {
  content: '';
  position: absolute;
  bottom: -6px;
  left: 16px;
  width: 0;
  height: 0;
  border-left: 6px solid transparent;
  border-right: 6px solid transparent;
  border-top: 6px solid #334155;
}

.activity-title {
  font-size: 14px;
  font-weight: medium;
  color: #FFFFFF;
  margin: 0 0 4px 0;
}

.activity-desc {
  font-size: 12px;
  color: #94A3B8;
  margin: 0 0 4px 0;
}

.activity-time {
  font-size: 12px;
  color: #64748B;
  margin: 0;
  display: flex;
  align-items: center;
  gap: 6px;
  padding-left: 16px;
}

.activity-time::before {
  content: '\f017';
  font-family: 'Font Awesome 5 Free';
  font-weight: 900;
  font-size: 10px;
  color: #64748B;
}

.view-all-btn {
  width: 100%;
  margin-top: 24px;
  border-radius: 6px;
  padding: 10px;
  background-color: #273449;
  color: #94A3B8;
  border-color: #334155;
  transition: all 0.3s ease;

  &:hover {
    background-color: #334155;
    border-color: #475569;
    color: #CBD5E1;
  }
}

.quick-actions-section {
  margin-bottom: 24px;
}

.quick-actions-grid {
  display: grid;
  grid-template-columns: repeat(6, 1fr);
  gap: 16px;
}

.quick-action-btn {
  display: flex !important;
  flex-direction: column !important;
  align-items: center !important;
  justify-content: center !important;
  height: 100px;
  background-color: #1E293B !important;
  color: #E2E8F0 !important;
  border-color: #334155 !important;
  border-radius: 12px !important;
  transition: all 0.3s ease !important;
  font-size: 14px !important;
  font-weight: 500 !important;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1) !important;

  i {
    margin-bottom: 8px !important;
    font-size: 24px;
  }

  span {
    display: block;
    margin-top: 4px;
  }

  &:hover {
    background-color: #273449 !important;
    color: #FFFFFF !important;
    border-color: #475569 !important;
    box-shadow: 0 8px 16px rgba(0, 0, 0, 0.15) !important;
    transform: translateY(-2px);
  }
}

/* 响应式设计 */
@media (max-width: 1024px) {
  .dashboard-container {
    padding: 16px;
  }

  .quick-actions-grid {
    grid-template-columns: repeat(3, 1fr);
    gap: 12px;
  }

  .quick-action-btn {
    height: 80px;
    font-size: 12px;
  }
}

@media (max-width: 768px) {
  .page-title {
    font-size: 24px;
  }

  .page-description {
    font-size: 14px;
  }

  .stat-value {
    font-size: 24px;
  }

  .quick-actions-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}
</style>
