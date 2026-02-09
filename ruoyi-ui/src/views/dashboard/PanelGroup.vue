<template>
  <div class="dashboard-overview">
    <!-- 概览标题 -->
    <div class="overview-header">
      <h2 class="header-title">Account Overview</h2>
      <el-button 
        type="text" 
        icon="el-icon-refresh"
        @click="refreshData"
        :loading="loading"
        class="refresh-btn"
      >
        刷新
      </el-button>
    </div>
    
    <!-- 数据卡片组 -->
    <el-row :gutter="24" class="panel-group">
      <el-col :xs="24" :sm="12" :lg="6" class="card-panel-col">
        <div class="card-panel card-people" @click="handleSetLineChartData('newVisitis')">
          <div class="card-header">
            <div class="card-panel-icon-wrapper">
              <svg-icon icon-class="peoples" class="card-panel-icon" />
            </div>
            <div class="card-trend">
              <el-tooltip content="vs Yesterday" placement="top">
                <div class="trend-value up">+12%</div>
              </el-tooltip>
            </div>
          </div>
          <div class="card-content">
            <div class="card-panel-text">Today's Task Creations</div>
            <count-to :start-val="0" :end-val="total" :duration="2600" class="card-panel-num" />
          </div>
         
        </div>
      </el-col>
      
      <el-col :xs="24" :sm="12" :lg="6" class="card-panel-col">
        <div class="card-panel card-message" @click="handleSetLineChartData('messages')">
          <div class="card-header">
            <div class="card-panel-icon-wrapper">
              <svg-icon icon-class="message" class="card-panel-icon" />
            </div>
            <div class="card-trend">
              <el-tooltip content="vs Last Week" placement="top">
                <div class="trend-value up">+8.5%</div>
              </el-tooltip>
            </div>
          </div>
          <div class="card-content">
            <div class="card-panel-text">Total Task Creations</div>
            <count-to :start-val="0" :end-val="taskTotal" :duration="3000" class="card-panel-num" />
          </div>
        </div>
      </el-col>
      
      <el-col :xs="24" :sm="12" :lg="6" class="card-panel-col">
        <div class="card-panel card-money" @click="handleSetLineChartData('purchases')">
          <div class="card-header">
            <div class="card-panel-icon-wrapper">
              <svg-icon icon-class="money" class="card-panel-icon" />
            </div>
            <div class="card-trend">
              <el-tooltip content="Available Balance" placement="top">
                <div class="trend-value normal">Sufficient</div>
              </el-tooltip>
            </div>
          </div>
          <div class="card-content">
            <div class="card-panel-text">Current Balance</div>
            <count-to :start-val="0" :end-val="point" :duration="3200" class="card-panel-num" />
          </div>
          <!-- 简单的充值按钮 -->
        </div>
      </el-col>
      
      <el-col :xs="24" :sm="12" :lg="6" class="card-panel-col">
        <div class="card-panel card-shopping" @click="handleSetLineChartData('shoppings')">
          <div class="card-header">
            <div class="card-panel-icon-wrapper">
              <svg-icon icon-class="shopping" class="card-panel-icon" />
            </div>
            <div class="card-trend">
              <el-tooltip content="This Month Total" placement="top">
                <div class="trend-value up">+5.2%</div>
              </el-tooltip>
            </div>
          </div>
          <div class="card-content">
            <div class="card-panel-text">Total Consumption</div>
            <count-to :start-val="0" :end-val="pointTotal" :duration="3600" class="card-panel-num" />
          </div>
         
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import CountTo from 'vue-count-to'
import { getPoint,getPanelGroupInfo } from "@/api/ai/point"
import { getUserProfile } from "@/api/system/user"
export default {
  components: {
    CountTo
  },
  data() {
    return {
      formData: {
        token: undefined,
      },
      point: 0,
      pointTotal: 0,
      total: 0,
      taskTotal: 0,
      loading: false
    }
  },
  mounted() {
    this.getPointInfo();
  },
  methods: {
    handleSetLineChartData(type) {
      this.$emit('handleSetLineChartData', type)
    },
    
    // 获取用户信息和面板数据
    getPointInfo() {
      this.loading = true;
      // 获取用户信息
      getUserProfile().then(response => {
        this.userId = response.data.userId;
        getPanelGroupInfo(this.userId).then(response => {
          this.point = response.data.point;
          this.pointTotal = response.data.pointTotal;
          this.total = response.data.total;
          this.taskTotal = response.data.taskTotal;
        })
      })
      .catch(error => {
        this.$message.error('接口调用异常');
        console.error(error);
      })
      .finally(() => {
        this.loading = false;
      });
    },
    
    // 刷新数据
    refreshData() {
      this.getPointInfo();
      this.$message.success('数据已刷新');
    }
  }
}
</script>

<style lang="scss" scoped>
.dashboard-overview {
  width: 100%;
  margin-top: 20px;
}

.overview-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
  padding: 0 10px;
}

.header-title {
  font-size: 20px;
  font-weight: 600;
  color: #303133;
  margin: 0;
}

.refresh-btn {
  color: #409eff;
  transition: all 0.3s;
  &:hover {
    color: #66b1ff;
    background-color: #ecf5ff;
  }
}

.panel-group {
  margin-bottom: 20px;

  .card-panel-col {
    margin-bottom: 24px;
  }

  .card-panel {
    height: 160px;
    cursor: pointer;
    position: relative;
    overflow: hidden;
    background: #fff;
    border-radius: 12px;
    box-shadow: 0 4px 20px rgba(0, 0, 0, 0.05);
    transition: all 0.3s ease;
    border: 1px solid #f0f0f0;
    padding: 20px;
    display: flex;
    flex-direction: column;
    justify-content: space-between;
    
    // 渐变色背景
    &::before {
      content: '';
      position: absolute;
      top: 0;
      left: 0;
      right: 0;
      height: 4px;
      border-radius: 12px 12px 0 0;
    }
    
    &.card-people::before {
      background: linear-gradient(90deg, #40c9c6, #4099ff);
    }
    
    &.card-message::before {
      background: linear-gradient(90deg, #36a3f7, #5b86e5);
    }
    
    &.card-money::before {
      background: linear-gradient(90deg, #f4516c, #ff6b35);
    }
    
    &.card-shopping::before {
      background: linear-gradient(90deg, #34bfa3, #26c6da);
    }
    
    &:hover {
      transform: translateY(-5px);
      box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
      
      .card-footer .card-extra {
        color: #409eff;
      }
      
      .card-footer .card-arrow {
        transform: translateX(5px);
        color: #409eff;
      }
    }
  }
  
  // 卡片头部
  .card-header {
    display: flex;
    justify-content: space-between;
    align-items: flex-start;
    margin-bottom: 15px;
  }
  
  .card-panel-icon-wrapper {
    width: 50px;
    height: 50px;
    display: flex;
    align-items: center;
    justify-content: center;
    border-radius: 12px;
    background-color: #f8f9fa;
  }
  
  .card-panel-icon {
    font-size: 24px;
  }
  
  // 根据卡片类型设置图标颜色和背景
  .card-panel.card-people .card-panel-icon-wrapper {
    background: linear-gradient(135deg, #40c9c615, #4099ff15);
  }
  
  .card-panel.card-people .card-panel-icon {
    color: #40c9c6;
  }
  
  .card-panel.card-message .card-panel-icon-wrapper {
    background: linear-gradient(135deg, #36a3f715, #5b86e515);
  }
  
  .card-panel.card-message .card-panel-icon {
    color: #36a3f7;
  }
  
  .card-panel.card-money .card-panel-icon-wrapper {
    background: linear-gradient(135deg, #f4516c15, #ff6b3515);
  }
  
  .card-panel.card-money .card-panel-icon {
    color: #f4516c;
  }
  
  .card-panel.card-shopping .card-panel-icon-wrapper {
    background: linear-gradient(135deg, #34bfa315, #26c6da15);
  }
  
  .card-panel.card-shopping .card-panel-icon {
    color: #34bfa3;
  }
  
  .card-trend {
    display: flex;
    align-items: center;
  }
  
  .trend-value {
    font-size: 12px;
    font-weight: 500;
    padding: 2px 8px;
    border-radius: 12px;
    
    &.up {
      background-color: #f0f9ff;
      color: #409eff;
    }
    
    &.down {
      background-color: #fef0f0;
      color: #f56c6c;
    }
    
    &.normal {
      background-color: #f0f9ff;
      color: #67c23a;
    }
  }
  
  // 卡片内容
  .card-content {
    flex: 1;
  }
  
  .card-panel-text {
    font-size: 14px;
    color: #606266;
    margin-bottom: 10px;
  }
  
  .card-panel-num {
    font-size: 28px;
    font-weight: 700;
    color: #303133;
    line-height: 1;
  }
  
  // 卡片底部
  .card-footer {
    position: relative;
    height: 40px;
    width: 100%;
    overflow: visible;
  }
  
  .card-extra {
    position: absolute;
    left: 20px;
    bottom: 15px;
    font-size: 14px;
    color: #4099ff;
    font-weight: 500;
    z-index: 999;
    padding: 4px 8px;
    background-color: rgba(255, 255, 255, 0.9);
    border-radius: 4px;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
    transition: all 0.3s;
  }
  
  .card-arrow {
    position: absolute;
    right: 30px;
    bottom: 15px;
    font-size: 14px;
    color: #4099ff;
    z-index: 999;
    transition: all 0.3s;
  }
  
  .card-panel:hover .card-extra {
    color: #66b1ff;
    transform: translateX(5px);
  }
  
  .card-panel:hover .card-arrow {
    color: #66b1ff;
    transform: translateX(5px);
  }
}

// 响应式设计
@media (max-width: 768px) {
  .overview-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 12px;
  }
  
  .panel-group {
    .card-panel-col {
      margin-bottom: 16px;
    }
    
    .card-panel {
      height: 140px;
      padding: 16px;
    }
    
    .card-panel-icon-wrapper {
      width: 40px;
      height: 40px;
    }
    
    .card-panel-icon {
      font-size: 20px;
    }
    
    .card-panel-num {
      font-size: 24px;
    }
  }
}

@media (max-width: 480px) {
  .dashboard-overview {
    padding: 0 10px;
  }
  
  .panel-group {
    .card-panel {
      height: 120px;
      padding: 12px;
    }
    
    .card-panel-text {
      font-size: 12px;
    }
    
    .card-panel-num {
      font-size: 20px;
    }
  }
}
</style>
