<template>
  <div class="api-key-container">
    <div class="api-key-header">
      <h2>API密钥</h2>
      <p>Access Key 和 Secret Key 是访问 API 的密钥，注意 Secret Key 仅在创建时显示一次，请妥善保管。</p>
      <div class="header-actions">
        <el-button type="primary" plain>JWT验证</el-button>
        <el-button type="success" @click="createApiKey">生成API密钥</el-button>
      </div>
    </div>

    <el-card shadow="never" class="api-key-card">
      <el-table :data="apiKeys" stripe border style="width: 100%" class="api-key-table">
        <el-table-column prop="id" label="序号" width="80" align="center"></el-table-column>
        <el-table-column label="API密钥 (Access Key/Secret Key)" min-width="400">
          <template slot-scope="scope">
            <div class="key-info">
              <div>Access Key: {{ scope.row.accessKey }}</div>
              <div>Secret Key: {{ scope.row.secretKeyMasked }}</div>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180" align="center"></el-table-column>
        <el-table-column label="启用状态" width="120" align="center">
          <template slot-scope="scope">
            <el-switch v-model="scope.row.status" @change="toggleStatus(scope.row)" active-color="#13ce66" inactive-color="#ff4d4f"></el-switch>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" align="center">
          <template slot-scope="scope">
            <el-button type="primary" size="mini" @click="editApiKey(scope.row)">编辑</el-button>
            <el-button type="danger" size="mini" @click="deleteApiKey(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <!-- 创建/编辑对话框 -->
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="500px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="名称">
          <el-input v-model="form.name" placeholder="请输入API密钥名称"></el-input>
        </el-form-item>
        <el-form-item label="状态">
          <el-switch v-model="form.status" active-color="#13ce66" inactive-color="#ff4d4f"></el-switch>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveApiKey">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'ApiKeyManagement',
  data() {
    return {
      apiKeys: [
        {
          id: 1,
          name: 'API Key 1',
          accessKey: 'AmGYR1Dmt9PKnUDOh3QuB9hCFDrTK',
          secretKey: '1234567890abcdef',
          secretKeyMasked: '**********',
          createTime: '2025-12-16 15:02:55',
          status: true
        }
      ],
      dialogVisible: false,
      dialogTitle: '创建API密钥',
      form: {
        id: null,
        name: '',
        status: true
      }
    }
  },
  methods: {
    createApiKey() {
      this.form = {
        id: null,
        name: '',
        status: true
      }
      this.dialogTitle = '创建API密钥'
      this.dialogVisible = true
    },

    editApiKey(row) {
      this.form = { ...row }
      this.dialogTitle = '编辑API密钥'
      this.dialogVisible = true
    },

    saveApiKey() {
      if (this.form.id) {
        // 编辑现有API密钥
        const index = this.apiKeys.findIndex(item => item.id === this.form.id)
        if (index !== -1) {
          this.apiKeys[index] = { ...this.apiKeys[index], ...this.form }
        }
      } else {
        // 创建新API密钥
        const newKey = {
          id: this.apiKeys.length + 1,
          name: this.form.name,
          accessKey: this.generateRandomKey(32),
          secretKey: this.generateRandomKey(16),
          secretKeyMasked: '**********',
          createTime: new Date().toLocaleString('zh-CN'),
          status: this.form.status
        }
        this.apiKeys.push(newKey)
      }
      this.dialogVisible = false
      this.$message.success('操作成功')
    },

    deleteApiKey(row) {
      this.$confirm('确定要删除该API密钥吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        const index = this.apiKeys.findIndex(item => item.id === row.id)
        if (index !== -1) {
          this.apiKeys.splice(index, 1)
        }
        this.$message.success('删除成功')
      }).catch(() => {
        this.$message.info('已取消删除')
      })
    },

    toggleStatus(row) {
      this.$message.success('状态已更新')
    },

    generateRandomKey(length) {
      const chars = 'ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789'
      let result = ''
      for (let i = 0; i < length; i++) {
        result += chars.charAt(Math.floor(Math.random() * chars.length))
      }
      return result
    }
  }
}
</script>

<style scoped>
/* 容器样式 */
.api-key-container {
  padding: 24px;
  background-color: #070B19;
  color: #E2E8F0;
  min-height: calc(100vh - 60px);
}

/* 页面标题 */
.api-key-header {
  margin-bottom: 32px;
}

.api-key-header h2 {
  margin: 0 0 8px 0;
  font-size: clamp(1.5rem, 3vw, 2rem);
  font-weight: bold;
  color: #FFFFFF;
}

.api-key-header p {
  margin: 0 0 24px 0;
  color: #94A3B8;
  font-size: 16px;
}

/* 头部操作按钮 */
.header-actions {
  display: flex;
  gap: 12px;
  justify-content: flex-end;
  margin-bottom: 24px;
}

.header-actions .el-button {
  height: 38px;
  font-size: 14px;
  font-weight: 600;
  border-radius: 8px;
  padding: 0 20px;
  transition: all 0.3s ease;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.header-actions .el-button--primary.plain {
  background-color: #165DFF !important;
  border-color: #165DFF !important;
  color: #FFFFFF !important;
}

.header-actions .el-button--primary.plain:hover {
  background-color: #1354E5 !important;
  border-color: #1354E5 !important;
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(22, 93, 255, 0.4);
}

.header-actions .el-button--success {
  background-color: #22C55E !important;
  border-color: #22C55E !important;
  color: #FFFFFF !important;
}

.header-actions .el-button--success:hover {
  background-color: #16A34A !important;
  border-color: #16A34A !important;
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(34, 197, 94, 0.4);
}

/* 卡片样式 */
.api-key-card {
  background-color: #1E293B;
  border-radius: 12px;
  box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1), 0 2px 4px -1px rgba(0, 0, 0, 0.06);
  transition: all 0.3s ease;
  border: 1px solid #334155;
  overflow: hidden;
}

.api-key-card:hover {
  transform: translateY(-1px);
  box-shadow: 0 10px 15px -3px rgba(0, 0, 0, 0.1), 0 4px 6px -2px rgba(0, 0, 0, 0.05);
}

/* 表格样式 */
.api-key-table {
  color: #E2E8F0;
}

.api-key-table th {
  background-color: #334155;
  color: #CBD5E1;
  font-weight: 600;
  border-bottom: 1px solid #475569;
  font-size: 14px;
}

.api-key-table td {
  background-color: #1E293B;
  color: #E2E8F0;
  border-bottom: 1px solid #334155;
  font-size: 14px;
}

.api-key-table .el-table__row:hover td {
  background-color: #334155;
}

.api-key-table .el-table__body-wrapper {
  overflow-y: auto;
}

/* 密钥信息 */
.key-info {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.key-info div {
  font-family: 'Courier New', Courier, monospace;
  font-size: 13px;
}

/* 表格操作按钮 */
.el-table__body-wrapper .el-button {
  height: 32px;
  font-size: 12px;
  font-weight: 500;
  border-radius: 6px;
  padding: 0 12px;
  transition: all 0.3s ease;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.el-table__body-wrapper .el-button--primary {
  background-color: #165DFF !important;
  border-color: #165DFF !important;
  color: #FFFFFF !important;
}

.el-table__body-wrapper .el-button--primary:hover {
  background-color: #1354E5 !important;
  border-color: #1354E5 !important;
  transform: translateY(-1px);
  box-shadow: 0 3px 8px rgba(22, 93, 255, 0.3);
}

.el-table__body-wrapper .el-button--danger {
  background-color: #EF4444 !important;
  border-color: #EF4444 !important;
  color: #FFFFFF !important;
}

.el-table__body-wrapper .el-button--danger:hover {
  background-color: #DC2626 !important;
  border-color: #DC2626 !important;
  transform: translateY(-1px);
  box-shadow: 0 3px 8px rgba(239, 68, 68, 0.3);
}

/* 对话框样式 */
.el-dialog {
  background-color: #1E293B !important;
  border-radius: 12px !important;
  color: #E2E8F0 !important;
}

.el-dialog__header {
  background-color: #334155 !important;
  border-bottom: 1px solid #475569 !important;
  border-radius: 12px 12px 0 0 !important;
  padding: 20px 24px !important;
}

.el-dialog__title {
  color: #FFFFFF !important;
  font-size: 18px !important;
  font-weight: 600 !important;
}

.el-dialog__body {
  padding: 24px !important;
  background-color: #1E293B !important;
  color: #E2E8F0 !important;
}

.el-dialog__footer {
  background-color: #1E293B !important;
  border-top: 1px solid #475569 !important;
  border-radius: 0 0 12px 12px !important;
  padding: 16px 24px !important;
}

/* 表单样式 */
.el-form-item__label {
  color: #CBD5E1 !important;
  font-weight: 500 !important;
  font-size: 14px !important;
}

.el-input__inner {
  background-color: #334155 !important;
  border-color: #475569 !important;
  color: #E2E8F0 !important;
  border-radius: 8px !important;
  height: 38px !important;
  font-size: 14px !important;
}

.el-input__inner:focus {
  border-color: #165DFF !important;
  box-shadow: 0 0 0 3px rgba(22, 93, 255, 0.1) !important;
}

/* 开关样式 */
.el-switch {
  background-color: #475569 !important;
}

.el-switch.is-checked {
  background-color: #165DFF !important;
}

/* 对话框按钮 */
.dialog-footer .el-button {
  height: 38px;
  font-size: 14px;
  font-weight: 600;
  border-radius: 8px;
  padding: 0 20px;
  transition: all 0.3s ease;
}

.dialog-footer .el-button--default {
  background-color: #334155 !important;
  border-color: #475569 !important;
  color: #E2E8F0 !important;
}

.dialog-footer .el-button--default:hover {
  background-color: #475569 !important;
}

.dialog-footer .el-button--primary {
  background-color: #165DFF !important;
  border-color: #165DFF !important;
  color: #FFFFFF !important;
}

.dialog-footer .el-button--primary:hover {
  background-color: #1354E5 !important;
  border-color: #1354E5 !important;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .api-key-container {
    padding: 16px;
  }

  .api-key-header h2 {
    font-size: 24px;
  }

  .header-actions {
    flex-direction: column;
  }

  .header-actions .el-button {
    width: 100%;
  }
}
</style>