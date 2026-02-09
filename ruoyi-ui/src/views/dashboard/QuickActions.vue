<template>
  <div class="quick-actions">
    <h3 class="actions-title">Quick Actions</h3>
    
    <div class="actions-grid">
      <div class="action-card" @click="handleRecharge">
        <div class="action-icon recharge">
          <i class="el-icon-wallet"></i>
        </div>
        <div class="action-text">
          <div class="action-name">Recharge</div>
          <div class="action-desc">Add credits</div>
        </div>
      </div>
      
      <div class="action-card" @click="handleCreateTask">
        <div class="action-icon create">
          <i class="el-icon-video-camera"></i>
        </div>
        <div class="action-text">
          <div class="action-name">Create Task</div>
          <div class="action-desc">Generate video</div>
        </div>
      </div>
      
      <div class="action-card" @click="handleViewDocs">
        <div class="action-icon docs">
          <i class="el-icon-document"></i>
        </div>
        <div class="action-text">
          <div class="action-name">API Docs</div>
          <div class="action-desc">View documentation</div>
        </div>
      </div>
      
      <div class="action-card" @click="handleViewHistory">
        <div class="action-icon history">
          <i class="el-icon-time"></i>
        </div>
        <div class="action-text">
          <div class="action-name">History</div>
          <div class="action-desc">View records</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'QuickActions',
  methods: {
    handleRecharge() {
      this.$router.push('/pay/index')
    },
    handleCreateTask() {
      this.$router.push('/debug/index')
    },
    handleViewDocs() {
      window.open('https://ai.feishu.cn/docx/K2ZUdVCDRoWfZjxw077cDFdjnee', '_blank')
    },
    handleViewHistory() {
      this.$message.info('History feature coming soon')
    }
  }
}
</script>

<style lang="scss" scoped>
.quick-actions {
  background: #fff;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.05);
}

.actions-title {
  font-size: 18px;
  font-weight: 600;
  color: #303133;
  margin: 0 0 20px 0;
}

.actions-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 16px;
}

.action-card {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 16px;
  border-radius: 10px;
  background: #f8f9fa;
  cursor: pointer;
  transition: all 0.3s;
  
  &:hover {
    background: #e9ecef;
    transform: translateY(-2px);
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08);
  }
}

.action-icon {
  width: 44px;
  height: 44px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
  
  i {
    font-size: 20px;
    color: #fff;
  }
  
  &.recharge {
    background: linear-gradient(135deg, #f4516c, #ff6b35);
  }
  
  &.create {
    background: linear-gradient(135deg, #40c9c6, #4099ff);
  }
  
  &.docs {
    background: linear-gradient(135deg, #36a3f7, #5b86e5);
  }
  
  &.history {
    background: linear-gradient(135deg, #34bfa3, #26c6da);
  }
}

.action-text {
  flex: 1;
}

.action-name {
  font-size: 14px;
  font-weight: 500;
  color: #303133;
  margin-bottom: 2px;
}

.action-desc {
  font-size: 12px;
  color: #909399;
}

@media (max-width: 768px) {
  .quick-actions {
    padding: 16px;
  }
  
  .actions-title {
    font-size: 16px;
  }
  
  .actions-grid {
    grid-template-columns: 1fr;
  }
}
</style>
