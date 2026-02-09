<template>
  <div class="token-container">
    <div class="token-card">
      <div class="card-header">
        <h2 class="card-title">User Token</h2>
        <p class="card-description">Your personal API token for accessing the AI services</p>
      </div>
      <div class="token-section">
        <div class="token-label">Token</div>
        <div class="token-input-group">
          <el-input
            v-model="formData.token"
            placeholder="Loading your token..."
            readonly
            :disabled="true"
            prefix-icon="el-icon-key"
            class="token-input"
          >
          </el-input>
          <div class="token-actions">
            <el-button type="primary" plain @click="copy" class="copy-btn">
              <i class="el-icon-document-copy"></i> Copy
            </el-button>
            <el-button type="danger" @click="submitForm" class="reset-btn">
              <i class="el-icon-refresh"></i> Reset Token
            </el-button>
          </div>
        </div>
      </div>
      <div class="token-tips">
        <el-alert
          title="Important Notice"
          type="warning"
          description="Resetting your token will invalidate the current one. Please update all applications using this token."
          show-icon
          :closable="false"
        >
        </el-alert>
      </div>
    </div>
  </div>
</template>
<script>
import { getPoint, resetToken } from "@/api/ai/point"
import { getUserProfile } from "@/api/system/user"

export default {
  components: {},
  data() {
    return {
      formData: {
        token: undefined,
      },
      userId: 0
    }
  },
  created() {
    // Get user Token
    this.getPointInfo();
  },
  methods: {
    getPointInfo() {
      // Get user information
      getUserProfile().then(response => {
        this.userId = response.data.userId;
        getPoint(this.userId).then(response => {
          this.formData = response.data;
        })
      })
      .catch(() => {
        this.$message.error('API call exception');
      });
    },

    submitForm() {
      this.$confirm('Are you sure you want to reset the Token?', 'Confirmation', {
        confirmButtonText: 'Confirm',
        cancelButtonText: 'Cancel',
        type: 'warning'
      }).then(() => {
        resetToken(this.formData).then(response => {
          this.formData.token = response.msg;
          this.$message.success('Token reset successful')
        }).catch(() => {
          this.$message.error('Token reset failed');
        })
      }).catch(() => {
        this.$message.info('Reset cancelled')
      })
    },
    copy() {
      if (!this.formData.token) {
        this.$message.warning('Token is empty, cannot copy');
        return;
      }

      // Use modern Clipboard API instead of deprecated execCommand
      navigator.clipboard.writeText(this.formData.token)
        .then(() => {
          this.$message.success('Token copied successfully');
        })
        .catch(() => {
          this.$message.error('Token copy failed');
        });
    }
  }
}
</script>
<style scoped>
/* 容器样式 */
.token-container {
  padding: 24px;
  background-color: #070B19;
  color: #E2E8F0;
  min-height: calc(100vh - 60px);
  display: flex;
  justify-content: center;
  align-items: center;
}

/* 卡片样式 */
.token-card {
  background-color: #1E293B;
  border-radius: 12px;
  box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1), 0 2px 4px -1px rgba(0, 0, 0, 0.06);
  transition: all 0.3s ease;
  border: 1px solid #334155;
  padding: 40px;
  width: 100%;
  max-width: 800px;
}

.token-card:hover {
  transform: translateY(-1px);
  box-shadow: 0 10px 15px -3px rgba(0, 0, 0, 0.1), 0 4px 6px -2px rgba(0, 0, 0, 0.05);
}

/* 卡片头部 */
.card-header {
  margin-bottom: 30px;
  text-align: center;
}

.card-title {
  font-size: 28px;
  font-weight: 700;
  color: #FFFFFF;
  margin: 0 0 10px 0;
}

.card-description {
  font-size: 16px;
  color: #94A3B8;
  margin: 0;
}

/* Token部分 */
.token-section {
  margin-bottom: 30px;
}

.token-label {
  font-size: 14px;
  font-weight: 600;
  color: #CBD5E1;
  margin-bottom: 12px;
  display: block;
  text-transform: uppercase;
  letter-spacing: 0.5px;
}

.token-input-group {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

/* 输入框样式 */
.token-input {
  width: 100% !important;
  height: 50px !important;
  font-size: 16px !important;
  font-family: 'Courier New', Courier, monospace !important;
  background: #334155 !important;
  border: 2px solid #475569 !important;
  border-radius: 8px !important;
  color: #E2E8F0 !important;
  transition: all 0.3s ease !important;
}

.token-input:hover {
  border-color: #165DFF !important;
}

.token-input:focus {
  border-color: #165DFF !important;
  box-shadow: 0 0 0 3px rgba(22, 93, 255, 0.1) !important;
}

/* 操作按钮 */
.token-actions {
  display: flex;
  gap: 12px;
  justify-content: flex-end;
  flex-wrap: wrap;
}

.copy-btn,
.reset-btn {
  height: 40px !important;
  font-size: 14px !important;
  font-weight: 600 !important;
  border-radius: 8px !important;
  transition: all 0.3s ease !important;
  padding: 0 20px !important;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

/* 复制按钮 - 使用主色调，明显区分 */
.copy-btn {
  background-color: #165DFF !important;
  border-color: #165DFF !important;
  color: #FFFFFF !important;
}

.copy-btn:hover {
  background-color: #1354E5 !important;
  border-color: #1354E5 !important;
  color: #FFFFFF !important;
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(22, 93, 255, 0.4);
}

/* 重置按钮 - 使用警示色，明显区分 */
.reset-btn {
  background-color: #EF4444 !important;
  border-color: #EF4444 !important;
  color: #FFFFFF !important;
}

.reset-btn:hover {
  background-color: #DC2626 !important;
  border-color: #DC2626 !important;
  color: #FFFFFF !important;
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(239, 68, 68, 0.4);
}

/* 提示信息 */
.token-tips {
  margin-top: 25px;
}

.token-tips .el-alert {
  border-radius: 8px;
  border: 1px solid #FBBF24 !important;
  background-color: #451A03 !important;
  color: #FDE68A !important;
}

.token-tips .el-alert__title {
  color: #FBBF24 !important;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .token-container {
    padding: 16px;
  }

  .token-card {
    padding: 25px;
  }

  .card-title {
    font-size: 24px;
  }

  .token-input {
    font-size: 14px !important;
  }

  .token-actions {
    flex-direction: column;
  }

  .copy-btn,
  .reset-btn {
    width: 100%;
  }
}
</style>
