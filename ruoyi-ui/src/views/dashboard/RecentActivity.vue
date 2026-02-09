<template>
  <div class="recent-activity">
    <div class="activity-header">
      <h3 class="activity-title">Recent Activity</h3>
      <el-button type="text" size="small" @click="viewAll">View All</el-button>
    </div>
    
    <el-timeline class="activity-timeline">
      <el-timeline-item
        v-for="(activity, index) in activities"
        :key="index"
        :timestamp="activity.timestamp"
        :color="activity.color"
        placement="top"
      >
        <div class="activity-item">
          <div class="activity-icon" :style="{ backgroundColor: activity.iconBg }">
            <i :class="activity.icon" :style="{ color: activity.iconColor }"></i>
          </div>
          <div class="activity-content">
            <div class="activity-title-text">{{ activity.title }}</div>
            <div class="activity-desc">{{ activity.description }}</div>
          </div>
        </div>
      </el-timeline-item>
    </el-timeline>
    
    <div v-if="activities.length === 0" class="empty-state">
      <i class="el-icon-document"></i>
      <p>No recent activity</p>
    </div>
  </div>
</template>

<script>
export default {
  name: 'RecentActivity',
  data() {
    return {
      activities: [
        {
          title: 'Video Generated',
          description: 'Text-to-Video task completed successfully',
          timestamp: '2 hours ago',
          icon: 'el-icon-video-camera',
          iconBg: '#e3f2fd',
          iconColor: '#2196f3',
          color: '#2196f3'
        },
        {
          title: 'Credits Recharged',
          description: 'Added 2,000 credits to account',
          timestamp: '5 hours ago',
          icon: 'el-icon-wallet',
          iconBg: '#fff3e0',
          iconColor: '#ff9800',
          color: '#ff9800'
        },
        {
          title: 'API Call',
          description: 'Image-to-Video API called',
          timestamp: '1 day ago',
          icon: 'el-icon-connection',
          iconBg: '#f3e5f5',
          iconColor: '#9c27b0',
          color: '#9c27b0'
        },
        {
          title: 'Video Generated',
          description: 'Scene Template task completed',
          timestamp: '2 days ago',
          icon: 'el-icon-video-camera',
          iconBg: '#e8f5e9',
          iconColor: '#4caf50',
          color: '#4caf50'
        }
      ]
    }
  },
  methods: {
    viewAll() {
      this.$message.info('View all activity feature coming soon')
    }
  }
}
</script>

<style lang="scss" scoped>
.recent-activity {
  background: #fff;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.05);
  height: 100%;
}

.activity-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.activity-title {
  font-size: 18px;
  font-weight: 600;
  color: #303133;
  margin: 0;
}

.activity-timeline {
  padding-left: 10px;
  
  ::v-deep .el-timeline-item__timestamp {
    color: #909399;
    font-size: 12px;
  }
}

.activity-item {
  display: flex;
  align-items: flex-start;
  gap: 12px;
}

.activity-icon {
  width: 36px;
  height: 36px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
  
  i {
    font-size: 18px;
  }
}

.activity-content {
  flex: 1;
}

.activity-title-text {
  font-size: 14px;
  font-weight: 500;
  color: #303133;
  margin-bottom: 4px;
}

.activity-desc {
  font-size: 13px;
  color: #909399;
}

.empty-state {
  text-align: center;
  padding: 40px 20px;
  color: #909399;
  
  i {
    font-size: 48px;
    margin-bottom: 12px;
    opacity: 0.5;
  }
  
  p {
    margin: 0;
    font-size: 14px;
  }
}

@media (max-width: 768px) {
  .recent-activity {
    padding: 16px;
  }
  
  .activity-title {
    font-size: 16px;
  }
}
</style>
