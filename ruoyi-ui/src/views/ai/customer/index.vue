<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="User Token" prop="token">
        <el-input
          v-model="queryParams.token"
          placeholder="Please enter user token"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="User Account" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="Please enter user account"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="User Nickname" prop="nickName">
        <el-input
          v-model="queryParams.nickName"
          placeholder="Please enter user nickname"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="User Email" prop="email">
        <el-input
          v-model="queryParams.email"
          placeholder="Please enter user email"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="Phone Number" prop="phonenumber">
        <el-input
          v-model="queryParams.phonenumber"
          placeholder="Please enter phone number"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="Avatar URL" prop="avatar">
        <el-input
          v-model="queryParams.avatar"
          placeholder="Please enter avatar URL"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="Address" prop="address">
        <el-input
          v-model="queryParams.address"
          placeholder="Please enter address"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="User Points" prop="point">
        <el-input
          v-model="queryParams.point"
          placeholder="Please enter user points"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">Search</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">Reset</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['system:customer:add']"
        >Add</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['system:customer:edit']"
        >Edit</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['system:customer:remove']"
        >Delete</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['system:customer:export']"
        >Export</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="customerList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="id" />
      <el-table-column label="User Token" align="center" prop="token" />
      <el-table-column label="User Account" align="center" prop="name" />
      <el-table-column label="User Nickname" align="center" prop="nickName" />
      <el-table-column label="User Type" align="center" prop="userType" />
      <el-table-column label="User Email" align="center" prop="email" />
      <el-table-column label="Phone Number" align="center" prop="phonenumber" />
      <el-table-column label="Gender" align="center" prop="sex" />
      <el-table-column label="Avatar URL" align="center" prop="avatar" />
      <el-table-column label="Address" align="center" prop="address" />
      <el-table-column label="Account Status" align="center" prop="status" />
      <el-table-column label="User Points" align="center" prop="point" />
      <el-table-column label="Remark" align="center" prop="remark" />
      <el-table-column label="Actions" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['system:customer:edit']"
          >Edit</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['system:customer:remove']"
          >Delete</el-button>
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

    <!-- Add or Edit Customer Dialog -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="User Token" prop="token">
        <el-input v-model="form.token" placeholder="Please enter user token" />
      </el-form-item>
      <el-form-item label="User Account" prop="name">
        <el-input v-model="form.name" placeholder="Please enter user account" />
      </el-form-item>
      <el-form-item label="User Nickname" prop="nickName">
        <el-input v-model="form.nickName" placeholder="Please enter user nickname" />
      </el-form-item>
      <el-form-item label="User Email" prop="email">
        <el-input v-model="form.email" placeholder="Please enter user email" />
      </el-form-item>
      <el-form-item label="Phone Number" prop="phonenumber">
        <el-input v-model="form.phonenumber" placeholder="Please enter phone number" />
      </el-form-item>
      <el-form-item label="Avatar URL" prop="avatar">
        <el-input v-model="form.avatar" placeholder="Please enter avatar URL" />
      </el-form-item>
      <el-form-item label="Address" prop="address">
        <el-input v-model="form.address" placeholder="Please enter address" />
      </el-form-item>
      <el-form-item label="User Points" prop="point">
        <el-input v-model="form.point" placeholder="Please enter user points" />
      </el-form-item>
      <el-form-item label="Delete Flag" prop="delFlag">
        <el-input v-model="form.delFlag" placeholder="Please enter delete flag" />
      </el-form-item>
      <el-form-item label="Remark" prop="remark">
        <el-input v-model="form.remark" type="textarea" placeholder="Please enter content" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">Confirm</el-button>
        <el-button @click="cancel">Cancel</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listCustomer, getCustomer, delCustomer, addCustomer, updateCustomer } from "@/api/ai/customer"

export default {
  name: "Customer",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // Customer table data
      customerList: [],
      // Dialog title
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        token: null,
        name: null,
        nickName: null,
        userType: null,
        email: null,
        phonenumber: null,
        sex: null,
        avatar: null,
        address: null,
        status: null,
        point: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        token: [
          { required: true, message: "User token cannot be empty", trigger: "blur" }
        ],
        name: [
          { required: true, message: "User account cannot be empty", trigger: "blur" }
        ],
        nickName: [
          { required: true, message: "User nickname cannot be empty", trigger: "blur" }
        ],
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    /** Query customer list */
    getList() {
      this.loading = true
      listCustomer(this.queryParams).then(response => {
        this.customerList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    // Cancel button
    cancel() {
      this.open = false
      this.reset()
    },
    // Form reset
    reset() {
      this.form = {
        id: null,
        token: null,
        name: null,
        nickName: null,
        userType: null,
        email: null,
        phonenumber: null,
        sex: null,
        avatar: null,
        address: null,
        status: null,
        point: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null
      }
      this.resetForm("form")
    },
    /** Search button operation */
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    /** Reset button operation */
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    // Multiple selection data
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** Add button operation */
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "Add Customer"
    },
    /** Edit button operation */
    handleUpdate(row) {
      this.reset()
      const id = row.id || this.ids
      getCustomer(id).then(response => {
        this.form = response.data
        this.open = true
        this.title = "Edit Customer"
      })
    },
    /** Submit button */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateCustomer(this.form).then(response => {
              this.$modal.msgSuccess("Update successful")
              this.open = false
              this.getList()
            })
          } else {
            addCustomer(this.form).then(response => {
              this.$modal.msgSuccess("Add successful")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    /** Delete button operation */
    handleDelete(row) {
      const ids = row.id || this.ids
      this.$modal.confirm('Are you sure you want to delete the customer with ID "' + ids + '"?').then(function() {
        return delCustomer(ids)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("Delete successful")
      }).catch(() => {})
    },
    /** Export button operation */
    handleExport() {
      this.download('system/customer/export', {
        ...this.queryParams
      }, `customer_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
