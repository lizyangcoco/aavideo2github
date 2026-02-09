<template>
  <div class="usage-insights">
    <h3 class="insights-title">Usage Insights</h3>
    
    <div class="insights-grid">
      <div class="insight-card">
        <div class="insight-header">
          <i class="el-icon-data-line"></i>
          <span>This Month</span>
        </div>
        <div class="insight-value">{{ monthlyTasks }}</div>
        <div class="insight-label">Tasks Created</div>
        <div class="insight-trend up">
          <i class="el-icon-top"></i>
          <span>+15% vs last month</span>
        </div>
      </div>
      
      <div class="insight-card">
        <div class="insight-header">
          <i class="el-icon-coin"></i>
          <span>Avg. Daily</span>
        </div>
        <div class="insight-value">{{ avgDailyConsumption }}</div>
        <div class="insight-label">Credits Used</div>
        <div class="insight-trend normal">
          <i class="el-icon-minus"></i>
          <span>Stable usage</span>
        </div>
      </div>
      
      <div class="insight-card recommendation">
        <div class="insight-header">
          <i class="el-icon-star-off"></i>
          <span>Recommendation</span>
        </div>
        <div class="recommendation-content">
          <p>Based on your usage pattern, we recommend recharging <strong>{{ recommendedAmount }} credits</strong> to cover the next 30 days.</p>
          <el-button type="primary" size="small" @click="handleRecharge">Recharge Now</el-button>
        </div>
      </div>
      
      <div class="insight-card tip">
        <div class="insight-header">
          <i class="el-icon-info"></i>
          <span>Efficiency Tip</span>
        </div>
        <div class="tip-content">
          <p>💡 Use batch processing to save up to 20% on credits for multiple video generations.</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'UsageInsights',
  props: {
    point: {
      type: Number,
      default: 0
    },
    taskTotal: {
      type: Number,
      default: 0
    }
  },
  computed: {
    monthlyTasks() {
      // 模拟本月任务数（实际应从API获取）
      return Math.floor(this.taskTotal * 0.3) || 45
    },
    avgDailyConsumption() {
      // 模拟平均每日消费（实际应从API获取）
      return Math.floor(this.point / 30) || 67
    },
    recommendedAmount() {
      // 基于平均消费推荐充值金额
      const monthly = this.avgDailyConsumption * 30
      return Math.ceil(monthly / 100) * 100
    }
  },
  methods: {
    handleRecharge() {
      this.$router.push('/pay/index')
    }
  }
}
</script>

<style lang="scss" scoped>
.usage-insights {
  background: #fff;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.05);
}

.insights-title {
  font-size: 18px;
  font-weight: 600;
  color: #303133;
  margin: 0 0 20px 0;
}

.insights-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 16px;
}

.insight-card {
  padding: 20px;
  border-radius: 10px;
  background: linear-gradient(135deg, #f8f9fa 0%, #e9ecef 100%);
  border: 1px solid #e9ecef;
  
  &.recommendation {
    background: linear-gradient(135deg, #fff3e0 0%, #ffe0b2 100%);
    border-color: #ffb74d;
  }
  
  &.tip {
    background: linear-gradient(135deg, #e3f2fd 0%, #bbdefb 100%);
    border-color: #64b5f6;
  }
}

.insight-header {
  display: flex;
  align-items: center;
  gap: 8px;
  margin-bottom: 12px;
  color: #606266;
  font-size: 13px;
  font-weight: 500;
  
  i {
    font-size: 16px;
  }
}

.insight-value {
  font-size: 32px;
  font-weight: 700;
  color: #303133;
  margin-bottom: 4px;
}

.insight-label {
  font-size: 13px;
  color: #909399;
  margin-bottom: 8px;
}

.insight-trend {
  display: flex;
  align-items: center;
  gap: 4px;
  font-size: 12px;
  font-weight: 500;
  
  &.up {
    color: #67c23a;
  }
  
  &.down {
    color: #f56c6c;
  }
  
  &.normal {
    color: #909399;
  }
  
  i {
    font-size: 14px;
  }
}

.recommendation-content {
  p {
    margin: 0 0 12px 0;
    font-size: 13px;
    color: #606266;
    line-height: 1.6;
    
    strong {
      color: #ff9800;
      font-weight: 600;
    }
  }
}

.tip-content {
  p {
    margin: 0;
    font-size: 13px;
    color: #606266;
    line-height: 1.6;
  }
}

@media (max-width: 768px) {
  .usage-insights {
    padding: 16px;
  }
  
  .insights-title {
    font-size: 16px;
  }
  
  .insights-grid {
    grid-template-columns: 1fr;
  }
  
  .insight-value {
    font-size: 28px;
  }
}
</style>
