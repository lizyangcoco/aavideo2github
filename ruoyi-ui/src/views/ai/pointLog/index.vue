<template>
  <div class="pointlog-container">
    <!-- Search Section -->
    <el-card class="search-card" shadow="never">
      <el-form :model="queryParams" ref="queryForm" :inline="true" label-width="100px">
        <el-form-item label="Task ID" prop="avuTaskId">
          <el-input
            v-model="queryParams.avuTaskId"
            placeholder="Enter task ID"
            clearable
            size="small"
            style="width: 180px"
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>

        <el-form-item label="Request ID" prop="requestId">
          <el-input
            v-model="queryParams.requestId"
            placeholder="Enter request ID"
            clearable
            size="small"
            style="width: 180px"
            @keyup.enter.native="handleQuery"
          />
        </el-form-item>

        <el-form-item label="Status" prop="status">
          <el-select v-model="queryParams.status" placeholder="Select status" clearable size="small" style="width: 180px">
            <el-option
              v-for="dict in dict.type.change_status"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="Type" prop="type">
          <el-select v-model="queryParams.type" placeholder="Select type" clearable size="small" style="width: 180px">
            <el-option
              v-for="dict in dict.type.change_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>

        <el-form-item label-width="0">
          <el-button type="primary" icon="el-icon-search" size="small" @click="handleQuery">Search</el-button>
          <el-button icon="el-icon-refresh" size="small" @click="resetQuery">Reset</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- Action Bar -->
    <!-- <el-card class="action-card" shadow="never">
      <el-row :gutter="10" type="flex" justify="space-between" align="middle">
        <el-col :span="12">
          <div class="action-buttons">
            <el-button
              type="warning"
              icon="el-icon-download"
              size="small"
              @click="handleExport"
              v-hasPermi="['ai:pointLog:export']"
            >Export</el-button>
          </div>
        </el-col>
        <el-col :span="12" style="text-align: right">
          <el-tooltip content="Refresh" placement="top">
            <el-button icon="el-icon-refresh" size="small" circle @click="getList"></el-button>
          </el-tooltip>
        </el-col>
      </el-row>
    </el-card> -->

    <!-- Data Table -->
    <el-card class="table-card" shadow="never">
      <el-table
        v-loading="loading"
        :data="pointLogList"
        @selection-change="handleSelectionChange"
        stripe
        style="width: 100%"
        height="500"
      >
        <el-table-column type="selection" width="55" align="center" fixed />

        <el-table-column label="Points Change" align="center" prop="avuPoint" width="130">
          <template slot-scope="scope">
            <span :class="scope.row.avuPoint > 0 ? 'points-add' : 'points-deduct'">
              {{ scope.row.avuPoint > 0 ? '+' : '' }}{{ scope.row.avuPoint }}
            </span>
          </template>
        </el-table-column>

        <el-table-column label="Task ID" align="center" prop="avuTaskId" min-width="200" show-overflow-tooltip>
          <template slot-scope="scope">
            <el-tag v-if="scope.row.avuTaskId" size="small" type="info">{{ scope.row.avuTaskId }}</el-tag>
            <span v-else class="text-muted">-</span>
          </template>
        </el-table-column>

        <el-table-column label="Before" align="center" prop="avuPointBefore" width="100">
          <template slot-scope="scope">
            <span class="points-value">{{ scope.row.avuPointBefore || 0 }}</span>
          </template>
        </el-table-column>

        <el-table-column label="After" align="center" prop="avuPointAfter" width="100">
          <template slot-scope="scope">
            <span class="points-value">{{ scope.row.avuPointAfter || 0 }}</span>
          </template>
        </el-table-column>

        <el-table-column label="Status" align="center" prop="status" width="120">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.change_status" :value="scope.row.status"/>
          </template>
        </el-table-column>

        <el-table-column label="Type" align="center" prop="type" width="120">
          <template slot-scope="scope">
            <dict-tag :options="dict.type.change_type" :value="scope.row.type"/>
          </template>
        </el-table-column>

        <el-table-column label="Reason" align="center" prop="reason" min-width="150" show-overflow-tooltip>
          <template slot-scope="scope">
            <span>{{ scope.row.reason || '-' }}</span>
          </template>
        </el-table-column>

        <el-table-column label="Change Time" align="center" prop="createTime" width="160" show-overflow-tooltip>
          <template slot-scope="scope">
            <i class="el-icon-time"></i> {{ scope.row.createTime }}
          </template>
        </el-table-column>
      </el-table>

      <pagination
        v-show="total>0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
      />
    </el-card>

    <!-- Edit Dialog (Hidden by default) -->
    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="140px">
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="Customer ID" prop="customerId">
              <el-input v-model="form.customerId" placeholder="Enter customer ID" />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="Points Change" prop="avuPoint">
              <el-input v-model="form.avuPoint" placeholder="Positive for add, Negative for deduct" />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="Task ID" prop="avuTaskId">
              <el-input v-model="form.avuTaskId" placeholder="Enter task ID" />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="Request ID" prop="requestId">
              <el-input v-model="form.requestId" placeholder="Enter request ID" />
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="Status" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio
                  v-for="dict in dict.type.change_status"
                  :key="dict.value"
                  :label="parseInt(dict.value)"
                >{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="Type" prop="type">
              <el-select v-model="form.type" placeholder="Select type" style="width: 100%">
                <el-option
                  v-for="dict in dict.type.change_type"
                  :key="dict.value"
                  :label="dict.label"
                  :value="parseInt(dict.value)"
                />
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :span="24">
            <el-form-item label="Reason" prop="reason">
              <el-input v-model="form.reason" type="textarea" :rows="3" placeholder="Enter reason for change" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">Confirm</el-button>
        <el-button @click="cancel">Cancel</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listPointLog, getPointLog, delPointLog, addPointLog, updatePointLog } from "@/api/ai/pointLog"

export default {
  name: "PointLog",
  dicts: ['change_status', 'change_type'],
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      pointLogList: [],
      title: "",
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        customerId: null,
        avuPoint: null,
        svuPoint: null,
        avuTaskId: null,
        sviTaskId: null,
        avuTaskStatus: null,
        sviTaskStatus: null,
        avuPointBefore: null,
        avuPointAfter: null,
        requestId: null,
        status: null,
        type: null,
        reason: null
      },
      form: {},
      rules: {
        requestId: [
          { required: true, message: "Request ID is required", trigger: "blur" }
        ],
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listPointLog(this.queryParams).then(response => {
        this.pointLogList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        id: null,
        customerId: null,
        avuPoint: null,
        svuPoint: null,
        avuTaskId: null,
        sviTaskId: null,
        avuTaskStatus: null,
        sviTaskStatus: null,
        avuPointBefore: null,
        avuPointAfter: null,
        createBy: null,
        createTime: null,
        requestId: null,
        status: null,
        type: null,
        reason: null
      }
      this.resetForm("form")
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "Add Points Log"
    },
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getPointLog(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "Edit Points Log"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updatePointLog(this.form).then(response => {
              this.$modal.msgSuccess("Updated successfully")
              this.open = false
              this.getList()
            })
          } else {
            addPointLog(this.form).then(response => {
              this.$modal.msgSuccess("Added successfully")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('Are you sure you want to delete this record?').then(function() {
        return delPointLog(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("Deleted successfully")
      }).catch(() => {})
    },
    handleExport() {
      this.download('ai/pointLog/export', {
        ...this.queryParams
      }, `pointLog_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>

<style lang="scss" scoped>
.pointlog-container {
  padding: 20px;
  background: #070b19;
  min-height: calc(100vh - 84px);
}

.search-card,
.action-card,
.table-card {
  margin-bottom: 24px;
  border-radius: 12px;
  background: #1e293b;
  border: 1px solid #334155;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.05);

  ::v-deep .el-card__body {
    padding: 24px;
    background: #1e293b;
  }
}

.search-card {
  ::v-deep .el-form-item {
    margin-bottom: 0;
  }

  ::v-deep .el-form-item__label {
    font-weight: 500;
    color: #e2e8f0;
  }

  ::v-deep .el-input__inner,
  ::v-deep .el-select__input {
    background-color: #334155;
    border-color: #475569;
    color: #e2e8f0;
  }

  ::v-deep .el-input__inner:focus,
  ::v-deep .el-select__input.is-focus {
    border-color: #165dff;
    box-shadow: 0 0 0 1px #165dff;
  }
}

.action-card {
  ::v-deep .el-card__body {
    padding: 12px 20px;
  }
}

.action-buttons {
  display: flex;
  gap: 10px;
}

.table-card {
  ::v-deep .el-table {
    font-size: 14px;
    background: #1e293b;
    color: #e2e8f0;

    th {
      background: #334155;
      color: #e2e8f0;
      font-weight: 600;
      border-bottom: 1px solid #475569;
    }

    td {
      border-bottom: 1px solid #334155;
    }

    .el-table__row {
      background: #1e293b !important;
      color: #e2e8f0 !important;
    }

    .el-table__row:hover {
      background: #334155 !important;
    }

    .el-table__row--striped {
      background: rgba(51, 65, 85, 0.2) !important;
    }

    /* 确保表格单元格也使用正确的背景色 */
    .el-table__cell {
      background: #1e293b !important;
      color: #e2e8f0 !important;
      border-bottom-color: #334155 !important;
    }

    /* 选中状态样式 */
    .el-table__row--striped .el-table__cell {
      background: rgba(51, 65, 85, 0.2) !important;
    }

    .el-table__row:hover .el-table__cell {
      background: #334155 !important;
    }
  }
}

.points-value {
  color: #165dff;
  font-weight: 600;
}

.points-add {
  color: #22c55e;
  font-weight: 600;
  font-size: 15px;
}

.points-deduct {
  color: #ef4444;
  font-weight: 600;
  font-size: 15px;
}

.text-muted {
  color: #64748b;
}

@media (max-width: 768px) {
  .pointlog-container {
    padding: 12px;
  }

  .search-card,
  .action-card,
  .table-card {
    margin-bottom: 12px;

    ::v-deep .el-card__body {
      padding: 12px;
    }
  }
}

/* 按钮样式 */
::v-deep .el-button {
  border-radius: 8px;
  font-weight: 500;
}

::v-deep .el-button--primary {
  background-color: #165dff;
  border-color: #165dff;
  color: #ffffff;
}

::v-deep .el-button--primary:hover {
  background-color: #1354e5;
  border-color: #1354e5;
}

::v-deep .el-button--warning {
  background-color: #f59e0b;
  border-color: #f59e0b;
  color: #ffffff;
}

::v-deep .el-button--warning:hover {
  background-color: #d97706;
  border-color: #d97706;
}

::v-deep .el-button--default {
  background-color: #334155;
  border-color: #475569;
  color: #e2e8f0;
}

::v-deep .el-button--default:hover {
  background-color: #475569;
  border-color: #64748b;
}

/* 标签样式 */
::v-deep .el-tag {
  border-radius: 6px;
}

::v-deep .el-tag--info {
  background-color: rgba(22, 93, 255, 0.2);
  color: #165dff;
  border-color: rgba(22, 93, 255, 0.3);
}

::v-deep .el-tag--danger {
  background-color: rgba(239, 68, 68, 0.2);
  color: #ef4444;
  border-color: rgba(239, 68, 68, 0.3);
}

/* 对话框样式 */
::v-deep .el-dialog {
  background-color: #1e293b;
  border: 1px solid #334155;
  border-radius: 8px;
  box-shadow: 0 20px 25px -5px rgba(0, 0, 0, 0.1), 0 10px 10px -5px rgba(0, 0, 0, 0.04);
}

::v-deep .el-dialog__header {
  background-color: #1e293b;
  border-bottom: 1px solid #334155;
}

::v-deep .el-dialog__title {
  color: #e2e8f0;
  font-weight: 600;
}

::v-deep .el-dialog__body {
  background-color: #1e293b;
  color: #e2e8f0;
}

::v-deep .el-dialog__footer {
  background-color: #1e293b;
  border-top: 1px solid #334155;
}

/* 分页样式 */
::v-deep .el-pagination {
  color: #e2e8f0;
}

::v-deep .el-pager li {
  background-color: #334155 !important;
  color: #e2e8f0 !important;
  border-radius: 6px;
  margin: 0 2px;
}

::v-deep .el-pager li:hover {
  background-color: #475569 !important;
  color: #e2e8f0 !important;
}

::v-deep .el-pager li.active {
  background-color: #165dff !important;
  color: #ffffff !important;
}

/* 前后翻页按钮样式 */
::v-deep .el-pagination__prev,
::v-deep .el-pagination__next,
::v-deep .el-pagination__prev.is-disabled,
::v-deep .el-pagination__next.is-disabled {
  background-color: #334155 !important;
  color: #e2e8f0 !important;
  border-radius: 6px;
  border: 1px solid #475569 !important;
}

::v-deep .el-pagination__prev:hover,
::v-deep .el-pagination__next:hover {
  background-color: #475569 !important;
  color: #e2e8f0 !important;
  border-color: #64748b !important;
}

/* 禁用状态按钮样式 */
::v-deep .el-pagination button:disabled {
  background-color: #334155 !important;
  color: #64748b !important;
  border-color: #475569 !important;
}

::v-deep .el-pagination button:disabled:hover {
  background-color: #334155 !important;
  color: #64748b !important;
  border-color: #475569 !important;
}

/* 首尾页箭头按钮样式 */
::v-deep .el-pagination__prev::before,
::v-deep .el-pagination__next::after {
  color: #e2e8f0 !important;
}

/* 分页组件其他部分样式 */
::v-deep .el-pagination__sizes,
::v-deep .el-pagination__total,
::v-deep .el-pagination__jump {
  color: #e2e8f0 !important;
}

/* 分页输入框样式 */
::v-deep .el-pagination__editor {
  .el-input__inner {
    background-color: #334155 !important;
    border-color: #475569 !important;
    color: #e2e8f0 !important;
  }
}

/* 分页选择器样式 */
::v-deep .el-pagination__sizes {
  .el-select .el-input__inner {
    background-color: #334155 !important;
    border-color: #475569 !important;
    color: #e2e8f0 !important;
  }
}
</style>
