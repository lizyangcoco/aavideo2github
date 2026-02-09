<template>
  <div class="usage-trend">
    <div class="trend-header">
      <h3 class="trend-title">Usage Trend</h3>
      <el-radio-group v-model="period" size="small" @change="handlePeriodChange">
        <el-radio-button label="7days">7 Days</el-radio-button>
        <el-radio-button label="30days">30 Days</el-radio-button>
      </el-radio-group>
    </div>
    
    <div class="chart-container" ref="chartContainer">
      <div id="usageTrendChart" style="width: 100%; height: 300px;"></div>
    </div>
    
    <div class="trend-summary">
      <div class="summary-item">
        <span class="summary-label">Total Tasks:</span>
        <span class="summary-value">{{ totalTasks }}</span>
      </div>
      <div class="summary-item">
        <span class="summary-label">Total Credits Used:</span>
        <span class="summary-value">{{ totalCredits }}</span>
      </div>
      <div class="summary-item">
        <span class="summary-label">Avg. per Day:</span>
        <span class="summary-value">{{ avgPerDay }}</span>
      </div>
    </div>
  </div>
</template>

<script>
import * as echarts from 'echarts'

export default {
  name: 'UsageTrend',
  props: {
    taskTotal: {
      type: Number,
      default: 0
    }
  },
  data() {
    return {
      period: '7days',
      chart: null,
      chartData: {
        '7days': {
          dates: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'],
          tasks: [12, 15, 8, 20, 18, 10, 14],
          credits: [240, 300, 160, 400, 360, 200, 280]
        },
        '30days': {
          dates: Array.from({length: 30}, (_, i) => `Day ${i + 1}`),
          tasks: Array.from({length: 30}, () => Math.floor(Math.random() * 25) + 5),
          credits: Array.from({length: 30}, () => Math.floor(Math.random() * 500) + 100)
        }
      }
    }
  },
  computed: {
    currentData() {
      return this.chartData[this.period]
    },
    totalTasks() {
      return this.currentData.tasks.reduce((a, b) => a + b, 0)
    },
    totalCredits() {
      return this.currentData.credits.reduce((a, b) => a + b, 0)
    },
    avgPerDay() {
      return Math.round(this.totalTasks / this.currentData.dates.length)
    }
  },
  mounted() {
    this.$nextTick(() => {
      this.initChart()
    })
    
    window.addEventListener('resize', this.handleResize)
  },
  beforeDestroy() {
    if (this.chart) {
      this.chart.dispose()
    }
    window.removeEventListener('resize', this.handleResize)
  },
  methods: {
    initChart() {
      const chartDom = document.getElementById('usageTrendChart')
      if (!chartDom) return
      
      this.chart = echarts.init(chartDom)
      this.updateChart()
    },
    
    updateChart() {
      if (!this.chart) return
      
      const option = {
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'cross'
          }
        },
        legend: {
          data: ['Tasks', 'Credits Used'],
          bottom: 0
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '15%',
          top: '10%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          boundaryGap: false,
          data: this.currentData.dates,
          axisLine: {
            lineStyle: {
              color: '#e0e0e0'
            }
          },
          axisLabel: {
            color: '#606266'
          }
        },
        yAxis: [
          {
            type: 'value',
            name: 'Tasks',
            position: 'left',
            axisLine: {
              lineStyle: {
                color: '#4099ff'
              }
            },
            axisLabel: {
              color: '#606266'
            },
            splitLine: {
              lineStyle: {
                color: '#f0f0f0'
              }
            }
          },
          {
            type: 'value',
            name: 'Credits',
            position: 'right',
            axisLine: {
              lineStyle: {
                color: '#f4516c'
              }
            },
            axisLabel: {
              color: '#606266'
            },
            splitLine: {
              show: false
            }
          }
        ],
        series: [
          {
            name: 'Tasks',
            type: 'line',
            smooth: true,
            data: this.currentData.tasks,
            itemStyle: {
              color: '#4099ff'
            },
            areaStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: 'rgba(64, 153, 255, 0.3)' },
                { offset: 1, color: 'rgba(64, 153, 255, 0.05)' }
              ])
            }
          },
          {
            name: 'Credits Used',
            type: 'line',
            smooth: true,
            yAxisIndex: 1,
            data: this.currentData.credits,
            itemStyle: {
              color: '#f4516c'
            },
            areaStyle: {
              color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
                { offset: 0, color: 'rgba(244, 81, 108, 0.3)' },
                { offset: 1, color: 'rgba(244, 81, 108, 0.05)' }
              ])
            }
          }
        ]
      }
      
      this.chart.setOption(option)
    },
    
    handlePeriodChange() {
      this.updateChart()
    },
    
    handleResize() {
      if (this.chart) {
        this.chart.resize()
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.usage-trend {
  background: #fff;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.05);
}

.trend-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.trend-title {
  font-size: 18px;
  font-weight: 600;
  color: #303133;
  margin: 0;
}

.chart-container {
  margin-bottom: 20px;
}

.trend-summary {
  display: flex;
  justify-content: space-around;
  padding-top: 20px;
  border-top: 1px solid #f0f0f0;
}

.summary-item {
  text-align: center;
}

.summary-label {
  display: block;
  font-size: 13px;
  color: #909399;
  margin-bottom: 4px;
}

.summary-value {
  display: block;
  font-size: 20px;
  font-weight: 600;
  color: #303133;
}

@media (max-width: 768px) {
  .usage-trend {
    padding: 16px;
  }
  
  .trend-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 12px;
  }
  
  .trend-title {
    font-size: 16px;
  }
  
  .trend-summary {
    flex-direction: column;
    gap: 16px;
  }
  
  .summary-item {
    text-align: left;
  }
}
</style>
